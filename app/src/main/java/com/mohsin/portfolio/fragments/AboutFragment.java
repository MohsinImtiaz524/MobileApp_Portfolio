package com.mohsin.portfolio.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

import com.mohsin.portfolio.R;
import com.mohsin.portfolio.models.Profile;
import com.mohsin.portfolio.repository.PortfolioRepository;
import com.mohsin.portfolio.ui.widget.TagChipGroup;

import java.util.Arrays;

/** About-only timelines and text cards; shared portfolio content is unchanged. */
public class AboutFragment extends BaseFragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_about, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        bindExperience(view);
        bindEducation(view);
        TagChipGroup interests = view.findViewById(R.id.about_interests);
        interests.setTags(Arrays.asList(getResources().getStringArray(R.array.about_interests)));
        bindLanguages(view);
        markHeadings(view);

        repository().loadProfile(new PortfolioRepository.DataCallback<Profile>() {
            @Override
            public void onSuccess(Profile profile) {
                if (hasView() && profile != null) {
                    ((TextView) requireView().findViewById(R.id.about_bio)).setText(profile.getIntro());
                }
            }

            @Override
            public void onError(Exception error) {
                // The same introduction is already present as the offline resource fallback.
            }
        });
    }

    private void bindExperience(View root) {
        LinearLayout timeline = root.findViewById(R.id.about_experience_timeline);
        View orbit = addTimelineEntry(timeline, R.drawable.ic_work, false,
                R.string.about_orbit_title, R.string.about_orbit_role, 0,
                R.string.about_orbit_summary);
        TagChipGroup highlights = orbit.findViewById(R.id.about_entry_highlights);
        highlights.setTags(Arrays.asList(getString(R.string.about_orbit_operation),
                getString(R.string.about_orbit_clients)));
        highlights.setVisibility(View.VISIBLE);
        // Amber is reserved for these supplied operational highlights.
        for (int i = 0; i < highlights.getChildCount(); i++) {
            View child = highlights.getChildAt(i);
            if (child instanceof TextView) {
                ((TextView) child).setTextColor(requireContext().getColor(R.color.color_amber_text));
            }
        }
        bindResponsibilities(orbit, R.string.about_responsibilities_heading,
                R.array.about_orbit_responsibilities);

        View devforge = addTimelineEntry(timeline, R.drawable.ic_code, true,
                R.string.about_devforge_title, 0, R.string.about_devforge_duration,
                R.string.about_devforge_summary);
        bindResponsibilities(devforge, R.string.about_internship_responsibilities_heading,
                R.array.about_devforge_responsibilities);
    }

    private void bindEducation(View root) {
        LinearLayout timeline = root.findViewById(R.id.about_education_container);
        addTimelineEntry(timeline, R.drawable.ic_school, false, R.string.about_university_title,
                R.string.about_university_degree, R.string.about_university_period, 0);
        addTimelineEntry(timeline, R.drawable.ic_school, false, R.string.about_college_title,
                0, 0, 0);
        addTimelineEntry(timeline, R.drawable.ic_school, true, R.string.about_school_title,
                0, 0, 0);
    }

    private View addTimelineEntry(LinearLayout parent, int icon, boolean last,
                                  int title, int subtitle, int period, int summary) {
        View entry = getLayoutInflater().inflate(R.layout.item_about_timeline, parent, false);
        ((ImageView) entry.findViewById(R.id.about_entry_icon)).setImageResource(icon);
        entry.findViewById(R.id.about_timeline_rail).setVisibility(last ? View.GONE : View.VISIBLE);
        setOptionalText(entry, R.id.about_entry_title, title);
        setOptionalText(entry, R.id.about_entry_subtitle, subtitle);
        setOptionalText(entry, R.id.about_entry_period, period);
        setOptionalText(entry, R.id.about_entry_summary, summary);
        ViewCompat.setAccessibilityHeading(entry.findViewById(R.id.about_entry_title), true);
        parent.addView(entry);
        return entry;
    }

    private void setOptionalText(View entry, int id, int textResource) {
        TextView text = entry.findViewById(id);
        text.setVisibility(textResource == 0 ? View.GONE : View.VISIBLE);
        if (textResource != 0) text.setText(textResource);
    }

    private void bindResponsibilities(View entry, int heading, int items) {
        setOptionalText(entry, R.id.about_entry_responsibilities_heading, heading);
        LinearLayout list = entry.findViewById(R.id.about_entry_responsibilities);
        list.setVisibility(View.VISIBLE);
        int spacing = getResources().getDimensionPixelSize(R.dimen.spacing_xs);
        for (String responsibility : getResources().getStringArray(items)) {
            TextView text = new TextView(requireContext());
            text.setTextAppearance(R.style.TextAppearance_Portfolio_Body);
            text.setText(getString(R.string.about_responsibility_item, responsibility));
            text.setPadding(0, spacing, 0, 0);
            list.addView(text);
        }
    }

    private void bindLanguages(View root) {
        LinearLayout languages = root.findViewById(R.id.about_languages);
        for (String language : getResources().getStringArray(R.array.about_languages)) {
            View card = getLayoutInflater().inflate(R.layout.item_about_text_card, languages, false);
            ((TextView) card.findViewById(R.id.about_text_card_label)).setText(language);
            languages.addView(card);
        }
    }

    private void markHeadings(View view) {
        if (view instanceof TextView) {
            CharSequence text = ((TextView) view).getText();
            for (int heading : new int[]{R.string.about_introduction_heading,
                    R.string.about_experience_heading, R.string.about_education_title,
                    R.string.about_interests_heading, R.string.about_languages_heading}) {
                if (getString(heading).contentEquals(text)) ViewCompat.setAccessibilityHeading(view, true);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) markHeadings(group.getChildAt(i));
        }
    }
}
