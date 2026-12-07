package com.mohsin.portfolio.fragments;
import android.os.Bundle;
import android.view.*;
import androidx.annotation.*;
import androidx.recyclerview.widget.*;
import com.mohsin.portfolio.R;
import com.mohsin.portfolio.adapters.ProjectListAdapter;
import com.mohsin.portfolio.models.Project;
import com.mohsin.portfolio.repository.PortfolioRepository;
import java.util.List;

/** Displays the complete portfolio projects without filters. */
public class ProjectsFragment extends BaseFragment {
    private final ProjectListAdapter adapter = new ProjectListAdapter();
    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle state) {
        return inflater.inflate(R.layout.fragment_projects, container, false);
    }
    @Override public void onViewCreated(@NonNull View view, @Nullable Bundle state) {
        super.onViewCreated(view, state);
        if (state != null) adapter.restoreExpanded(state.getLongArray("expanded_cards"));
        RecyclerView list = view.findViewById(R.id.project_list);
        View empty = view.findViewById(R.id.project_empty_state);
        list.setLayoutManager(new LinearLayoutManager(requireContext()));
        list.setAdapter(adapter);
        list.setItemAnimator(null);
        ((android.widget.TextView) view.findViewById(R.id.state_title)).setText(R.string.projects_empty_title);
        ((android.widget.TextView) view.findViewById(R.id.state_body)).setText(R.string.projects_empty_body);
        repository().loadProjects(new PortfolioRepository.DataCallback<List<Project>>() {
            public void onSuccess(List<Project> entries) {
                if (!hasView()) return;
                adapter.submitList(entries);
                list.setVisibility(entries.isEmpty() ? View.GONE : View.VISIBLE);
                empty.setVisibility(entries.isEmpty() ? View.VISIBLE : View.GONE);
            }
            public void onError(Exception error) {
                if (!hasView()) return;
                list.setVisibility(View.GONE);
                empty.setVisibility(View.VISIBLE);
            }
        });
    }
    @Override public void onSaveInstanceState(@NonNull Bundle state) {
        super.onSaveInstanceState(state);
        state.putLongArray("expanded_cards", adapter.saveExpanded());
    }
}
