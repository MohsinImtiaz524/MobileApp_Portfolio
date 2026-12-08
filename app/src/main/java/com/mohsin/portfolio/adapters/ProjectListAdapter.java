package com.mohsin.portfolio.adapters;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.mohsin.portfolio.R;
import com.mohsin.portfolio.models.Project;
import com.mohsin.portfolio.ui.view.ExpandableSectionView;
import java.util.*;

/** Complete project cards with independent, initially collapsed descriptions. */
public class ProjectListAdapter extends RecyclerView.Adapter<ProjectListAdapter.Holder> {
    private final List<Project> projects = new ArrayList<>();
    private final Set<Long> expanded = new HashSet<>();
    public ProjectListAdapter() {
        setStateRestorationPolicy(StateRestorationPolicy.PREVENT_WHEN_EMPTY);
    }

    public long[] saveExpanded() {
        long[] ids = new long[expanded.size()];
        int index = 0;
        for (long id : expanded) ids[index++] = id;
        return ids;
    }

    public void restoreExpanded(long[] ids) {
        expanded.clear();
        if (ids != null) for (long id : ids) expanded.add(id);
    }

    public void submitList(List<Project> entries) {
        projects.clear();
        projects.addAll(entries);
        notifyDataSetChanged();
    }
    @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup parent, int type) {
        return new Holder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_project_card, parent, false));
    }
    @Override public int getItemCount() { return projects.size(); }
    @Override public void onBindViewHolder(@NonNull Holder holder, int position) { holder.bind(projects.get(position)); }
    class Holder extends RecyclerView.ViewHolder {
        Holder(View view) { super(view); }
        void bind(Project project) {
            ((TextView) itemView.findViewById(R.id.project_name)).setText(project.getName());
            BadgeBinder.bind(itemView.findViewById(R.id.project_badges), project);
            ExpandableSectionView section = itemView.findViewById(R.id.project_description);
            section.setTitle(itemView.getContext().getString(R.string.project_description_title));
            TextView content = new TextView(itemView.getContext());
            content.setTextAppearance(R.style.TextAppearance_Portfolio_Body);
            StringBuilder text = new StringBuilder(project.getOverview());
            text.append("\n\n").append(itemView.getContext().getString(R.string.project_features_title));
            for (String feature : project.getHighlights()) text.append("\n\u2022 ").append(feature);
            text.append("\n\n").append(itemView.getContext().getString(R.string.detail_section_stack)).append("\n");
            text.append(project.getTags().isEmpty() ? itemView.getContext().getString(R.string.project_stack_unconfirmed) : android.text.TextUtils.join(" Â· ", project.getTags()));
            content.setText(text);
            section.setContent(content);
            section.setExpanded(expanded.contains(project.getId()), false);
            section.setOnExpansionChanged(value -> { if (value) expanded.add(project.getId()); else expanded.remove(project.getId()); });
        }
    }
}
