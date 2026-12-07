package com.mohsin.portfolio.activities;

import android.os.Bundle;
import com.mohsin.portfolio.config.ThemePreferences;
import com.google.android.material.button.MaterialButton;
import android.view.View;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.mohsin.portfolio.R;
import com.mohsin.portfolio.fragments.AboutFragment;
import com.mohsin.portfolio.fragments.ContactFragment;
import com.mohsin.portfolio.fragments.HomeFragment;
import com.mohsin.portfolio.fragments.ProjectsFragment;
import com.mohsin.portfolio.fragments.SkillsFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private static final String STATE_SELECTED_TAB = "state_selected_tab";

    private FrameLayout fragmentContainer;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        fragmentContainer = findViewById(R.id.fragment_container);
        bottomNavigation = findViewById(R.id.bottom_navigation);

        MaterialButton themeToggle = findViewById(R.id.theme_toggle);
        themeToggle.setIconResource(ThemePreferences.toggleIcon(this));
        themeToggle.setContentDescription(getString(ThemePreferences.toggleLabel(this)));
        androidx.appcompat.widget.TooltipCompat.setTooltipText(themeToggle, getString(ThemePreferences.toggleLabel(this)));
        themeToggle.setOnClickListener(v -> ThemePreferences.toggle(this));
        ThemePreferences.finishTransition(this);
        applyWindowInsets();

        bottomNavigation.setOnItemSelectedListener(item -> {
            Destination destination = Destination.fromMenuId(item.getItemId());
            if (destination != null) {
                showPrimary(destination);
            }
            return true;
        });

        getSupportFragmentManager().addOnBackStackChangedListener(this::updateBottomNavigationVisibility);

        if (savedInstanceState == null) {
            bottomNavigation.setSelectedItemId(R.id.nav_home);
            showPrimary(Destination.HOME);
        } else {
            int selectedTab = savedInstanceState.getInt(STATE_SELECTED_TAB, R.id.nav_home);
            bottomNavigation.setSelectedItemId(selectedTab);
            showPrimary(Destination.fromMenuId(selectedTab) == null
                    ? Destination.HOME : Destination.fromMenuId(selectedTab));
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_SELECTED_TAB, bottomNavigation.getSelectedItemId());
    }

    /**
     * Routes to a destination, either by switching the bottom navigation or
     * by pushing a secondary screen.
     */
    public void navigateTo(Destination destination) {
        if (destination == null) {
            return;
        }
        if (destination.isPrimary()) {
            bottomNavigation.setSelectedItemId(destination.getMenuId());
            showPrimary(destination);
        } else {
            openSecondary(destination);
        }
    }

    private void showPrimary(Destination destination) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        if (fragmentManager.isStateSaved() || fragmentManager.getBackStackEntryCount() > 0) {
            return;
        }
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        for (Destination primary : Destination.values()) {
            if (!primary.isPrimary()) {
                continue;
            }
            Fragment existing = fragmentManager.findFragmentByTag(primary.getTag());
            if (existing != null && existing.isAdded()) {
                transaction.hide(existing);
            }
        }
        Fragment target = fragmentManager.findFragmentByTag(destination.getTag());
        if (target == null) {
            transaction.add(R.id.fragment_container, createFragment(destination), destination.getTag());
        } else {
            transaction.show(target);
        }
        transaction.commitNow();
    }

    private void openSecondary(Destination destination) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        if (fragmentManager.isStateSaved()) {
            return;
        }
        Fragment existing = fragmentManager.findFragmentByTag(destination.getTag());
        if (existing != null && existing.isAdded()) {
            return;
        }
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        for (Destination primary : Destination.values()) {
            if (!primary.isPrimary()) {
                continue;
            }
            Fragment fragment = fragmentManager.findFragmentByTag(primary.getTag());
            if (fragment != null && fragment.isAdded() && !fragment.isHidden()) {
                transaction.hide(fragment);
            }
        }
        transaction.add(R.id.fragment_container, createFragment(destination), destination.getTag());
        transaction.addToBackStack(destination.getTag());
        transaction.commit();
    }

    private Fragment createFragment(Destination destination) {
        switch (destination) {
            case ABOUT:
                return new AboutFragment();
            case PROJECTS:
                return new ProjectsFragment();
            case SKILLS:
                return new SkillsFragment();
            case CONTACT:
                return new ContactFragment();
            case HOME:
            default:
                return new HomeFragment();
        }
    }

    private void updateBottomNavigationVisibility() {
        boolean secondaryOpen = getSupportFragmentManager().getBackStackEntryCount() > 0;
        bottomNavigation.setVisibility(secondaryOpen ? View.GONE : View.VISIBLE);
    }

    private void applyWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_root),
                (view, insets) -> {
                    Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                            | WindowInsetsCompat.Type.displayCutout());
                    findViewById(R.id.theme_controls).setPadding(bars.left, bars.top,
                            bars.right + getResources().getDimensionPixelSize(R.dimen.screen_horizontal_padding), 0);
                    fragmentContainer.setPadding(bars.left, 0, bars.right, 0);
                    boolean light = !ThemePreferences.isDark(this);
                    androidx.core.view.WindowCompat.getInsetsController(getWindow(), view).setAppearanceLightStatusBars(light);
                    androidx.core.view.WindowCompat.getInsetsController(getWindow(), view).setAppearanceLightNavigationBars(light);
                    bottomNavigation.setPadding(bottomNavigation.getPaddingLeft(),
                            bottomNavigation.getPaddingTop(),
                            bottomNavigation.getPaddingRight(), bars.bottom);
                    return insets;
                });
    }
}
