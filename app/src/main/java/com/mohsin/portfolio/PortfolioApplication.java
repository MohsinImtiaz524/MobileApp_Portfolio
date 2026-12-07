package com.mohsin.portfolio;

import android.app.Application;
import com.mohsin.portfolio.config.ThemePreferences;

/** Restore appearance before Android creates the first screen. */
public class PortfolioApplication extends Application {
    @Override public void onCreate() {
        super.onCreate();
        ThemePreferences.initialize(this);
    }
}
