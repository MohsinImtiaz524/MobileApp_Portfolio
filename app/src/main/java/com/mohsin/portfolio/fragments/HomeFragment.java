package com.mohsin.portfolio.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mohsin.portfolio.R;
import com.mohsin.portfolio.config.ExternalLinks;
import com.mohsin.portfolio.util.ExternalActions;
import com.mohsin.portfolio.activities.Destination;
import com.mohsin.portfolio.adapters.FeaturedProjectAdapter;
import com.mohsin.portfolio.adapters.OnProjectClickListener;
import com.mohsin.portfolio.models.Profile;
import com.mohsin.portfolio.models.Project;
import com.mohsin.portfolio.repository.PortfolioRepository;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

/**
 * The introduction screen: identity, featured work and the
 * shortcuts into the rest of the portfolio.
 */
public class HomeFragment extends BaseFragment {

    private ImageView avatar;
    private TextView name;
    private TextView headline;
    private TextView intro;
    private TextView location;

    private final FeaturedProjectAdapter featuredAdapter = new FeaturedProjectAdapter(
            new OnProjectClickListener() {
                @Override
                public void onProjectSelected(long projectId) {
                    openProject(projectId);
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        avatar = view.findViewById(R.id.home_avatar);
        name = view.findViewById(R.id.home_name);
        headline = view.findViewById(R.id.home_headline);
        intro = view.findViewById(R.id.home_intro);
        location = view.findViewById(R.id.home_location);

        RecyclerView featuredList = view.findViewById(R.id.home_featured_list);
        featuredList.setLayoutManager(new LinearLayoutManager(requireContext()));
        featuredList.setAdapter(featuredAdapter);
        featuredList.setItemAnimator(null);

        bindActions(view);
        buildExploreChips(view.findViewById(R.id.home_explore_chips));

        loadContent();
    }

    private void bindActions(View view) {
        view.findViewById(R.id.home_action_projects).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(Destination.PROJECTS);
            }
        });
        view.findViewById(R.id.home_action_contact).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(Destination.CONTACT);
            }
        });
        view.findViewById(R.id.home_featured_all).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(Destination.PROJECTS);
            }
        });
    }

    private void buildExploreChips(ChipGroup group) {
        addExploreChip(group, R.string.home_link_projects, Destination.PROJECTS);
        addExploreChip(group, R.string.home_link_skills, Destination.SKILLS);

        addExploreChip(group, R.string.home_link_contact, Destination.CONTACT);
    }

    private void addExploreChip(ChipGroup group, int labelRes, final Destination destination) {
        Chip chip = (Chip) LayoutInflater.from(requireContext())
                .inflate(R.layout.item_navigation_chip, group, false);
        chip.setText(labelRes);
        chip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(destination);
            }
        });
        group.addView(chip);
    }

    private void loadContent() {
        repository().loadProfile(new PortfolioRepository.DataCallback<Profile>() {
            @Override
            public void onSuccess(Profile profile) {
                if (!hasView()) {
                    return;
                }
                avatar.setImageResource(R.drawable.ic_person);
                name.setText(profile.getName());
                headline.setText(profile.getHeadline());
                intro.setText(profile.getIntro());
                location.setText(profile.getLocation());
                ChipGroup socials = requireView().findViewById(R.id.home_social_chips);
                socials.removeAllViews();
                addSocialChip(socials, R.string.contact_channel_email, () -> ExternalActions.openEmail(requireContext(), profile.getEmail()));
                addSocialChip(socials, R.string.contact_channel_phone, () -> ExternalActions.openUrl(requireContext(), ExternalLinks.resolve(requireContext(), "link_whatsapp")));
                addSocialChip(socials, R.string.contact_channel_github, () -> ExternalActions.openUrl(requireContext(), ExternalLinks.resolve(requireContext(), "link_github_profile")));
                if (ExternalLinks.isAvailable(requireContext(), "link_linkedin_profile")) {
                    addSocialChip(socials, R.string.contact_channel_linkedin, () -> ExternalActions.openUrl(requireContext(), ExternalLinks.resolve(requireContext(), "link_linkedin_profile")));
                }
            }

            @Override
            public void onError(Exception error) {
                showMessage(R.string.state_error_body);
            }
        });

        repository().loadFeaturedProjects(
                new PortfolioRepository.DataCallback<List<Project>>() {
                    @Override
                    public void onSuccess(List<Project> projects) {
                        if (!hasView()) {
                            return;
                        }
                        featuredAdapter.submitList(projects);
                    }

                    @Override
                    public void onError(Exception error) {
                        showMessage(R.string.state_error_body);
                    }
                });

    }

    private void addSocialChip(ChipGroup parent, int label, java.util.concurrent.Callable<Boolean> action) {
        Chip chip = (Chip) LayoutInflater.from(requireContext()).inflate(R.layout.item_navigation_chip, parent, false);
        chip.setText(label);
        int icon = label == R.string.contact_channel_email ? R.drawable.ic_mail
                : label == R.string.contact_channel_phone ? R.drawable.ic_phone
                : label == R.string.contact_channel_github ? R.drawable.ic_code : R.drawable.ic_work;
        chip.setChipIconResource(icon);
        chip.setChipIconVisible(true);
        chip.setChipIconTint(android.content.res.ColorStateList.valueOf(requireContext().getColor(R.color.color_primary)));
        chip.setOnClickListener(v -> {
            try { if (!action.call()) showMessage(R.string.contact_error_no_app); }
            catch (Exception error) { showMessage(R.string.contact_error_no_app); }
        });
        parent.addView(chip);
    }

    private void showMessage(int messageRes) {
        View view = getView();
        if (view == null) {
            return;
        }
        Snackbar.make(view, messageRes, Snackbar.LENGTH_SHORT).show();
    }
}
