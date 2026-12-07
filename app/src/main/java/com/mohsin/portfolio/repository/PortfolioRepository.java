package com.mohsin.portfolio.repository;

import android.content.Context;

import com.mohsin.portfolio.data.ContentDao;
import com.mohsin.portfolio.data.PortfolioDatabase;
import com.mohsin.portfolio.data.ProjectDao;
import com.mohsin.portfolio.data.SkillDao;
import com.mohsin.portfolio.models.ContactChannel;
import com.mohsin.portfolio.models.EducationEntry;
import com.mohsin.portfolio.models.Profile;
import com.mohsin.portfolio.models.Project;
import com.mohsin.portfolio.models.SkillGroup;
import com.mohsin.portfolio.util.AppExecutors;

import java.util.List;
import java.util.concurrent.Callable;

/**
 * Central data-access facade for the portfolio.
 *
 * <p>Screens never talk to the DAOs directly; they ask the repository for
 * the content they need and receive it on the main thread.</p>
 */
public class PortfolioRepository {

    /** Delivers a loaded result, or the failure that prevented it. */
    public interface DataCallback<T> {
        void onSuccess(T data);

        void onError(Exception error);
    }

    private static volatile PortfolioRepository instance;

    private final ProjectDao projectDao;
    private final SkillDao skillDao;
    private final ContentDao contentDao;

    private PortfolioRepository(Context context) {
        PortfolioDatabase database = PortfolioDatabase.getInstance(context);
        this.projectDao = new ProjectDao(database);
        this.skillDao = new SkillDao(database);
        this.contentDao = new ContentDao(database);
    }

    public static PortfolioRepository getInstance(Context context) {
        if (instance == null) {
            synchronized (PortfolioRepository.class) {
                if (instance == null) {
                    instance = new PortfolioRepository(context.getApplicationContext());
                }
            }
        }
        return instance;
    }

    public void loadProfile(DataCallback<Profile> callback) {
        load(new Callable<Profile>() {
            @Override
            public Profile call() {
                return contentDao.findProfile();
            }
        }, callback);
    }

    public void loadEducation(DataCallback<List<EducationEntry>> callback) {
        load(new Callable<List<EducationEntry>>() {
            @Override
            public List<EducationEntry> call() {
                return contentDao.findEducation();
            }
        }, callback);
    }

    public void loadFeaturedProjects(DataCallback<List<Project>> callback) {
        load(new Callable<List<Project>>() {
            @Override
            public List<Project> call() {
                return projectDao.findFeaturedProjects();
            }
        }, callback);
    }

    public void loadProjects(DataCallback<List<Project>> callback) {
        load(() -> projectDao.findProjects(), callback);
    }

    public void loadProject(final long projectId, DataCallback<Project> callback) {
        load(new Callable<Project>() {
            @Override
            public Project call() {
                return projectDao.findProjectById(projectId);
            }
        }, callback);
    }

    public void loadSkillGroups(DataCallback<List<SkillGroup>> callback) {
        load(new Callable<List<SkillGroup>>() {
            @Override
            public List<SkillGroup> call() {
                return skillDao.findSkillGroups();
            }
        }, callback);
    }

    public void loadContactChannels(DataCallback<List<ContactChannel>> callback) {
        load(new Callable<List<ContactChannel>>() {
            @Override
            public List<ContactChannel> call() {
                return contentDao.findContactChannels();
            }
        }, callback);
    }

    private <T> void load(final Callable<T> loader, final DataCallback<T> callback) {
        AppExecutors.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    final T result = loader.call();
                    AppExecutors.runOnMainThread(new Runnable() {
                        @Override
                        public void run() {
                            callback.onSuccess(result);
                        }
                    });
                } catch (final Exception error) {
                    AppExecutors.runOnMainThread(new Runnable() {
                        @Override
                        public void run() {
                            callback.onError(error);
                        }
                    });
                }
            }
        });
    }
}
