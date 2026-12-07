package com.mohsin.portfolio.config;

import android.app.Activity;
import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.animation.ValueAnimator;
import android.provider.Settings;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatDelegate;
import com.mohsin.portfolio.R;

/** Native DayNight preference with a brief, motion-aware transition on explicit changes. */
public final class ThemePreferences {
    private static final String PREFERENCES = "appearance";
    private static final String MODE = "night_mode";
    private static Bitmap transitionImage;

    private ThemePreferences() { }

    public static void initialize(Context context) {
        int mode = context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
                .getInt(MODE, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
        applyMode(context, mode);
    }

    private static void applyMode(Context context, int mode) {
        // Android 12+ also remembers the choice for its system-rendered launch screen.
        if (Build.VERSION.SDK_INT >= 31 && mode != AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM) {
            UiModeManager manager = context.getSystemService(UiModeManager.class);
            if (manager != null) manager.setApplicationNightMode(mode);
        }
        AppCompatDelegate.setDefaultNightMode(mode);
    }

    public static boolean isDark(Context context) {
        return (context.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK)
                == Configuration.UI_MODE_NIGHT_YES;
    }

    public static int toggleLabel(Context context) {
        return isDark(context) ? R.string.theme_use_light : R.string.theme_use_dark;
    }

    public static int toggleIcon(Context context) {
        return isDark(context) ? R.drawable.ic_sun : R.drawable.ic_moon;
    }

    private static boolean motionEnabled(Context context) {
        if (Build.VERSION.SDK_INT >= 26) return ValueAnimator.areAnimatorsEnabled();
        return Settings.Global.getFloat(context.getContentResolver(),
                Settings.Global.ANIMATOR_DURATION_SCALE, 1f) != 0f;
    }

    @android.annotation.SuppressLint("ApplySharedPref")
    public static void toggle(Activity activity) {
        View decor = activity.getWindow().getDecorView();
        if (transitionImage != null) transitionImage.recycle();
        transitionImage = null;
        if (motionEnabled(activity) && decor.getWidth() > 0 && decor.getHeight() > 0) {
            transitionImage = Bitmap.createBitmap(decor.getWidth(), decor.getHeight(), Bitmap.Config.ARGB_8888);
            decor.draw(new Canvas(transitionImage));
        }
        int mode = isDark(activity) ? AppCompatDelegate.MODE_NIGHT_NO : AppCompatDelegate.MODE_NIGHT_YES;
        // Persist before the platform recreates the Activity or a cold restart interrupts the process.
        activity.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE).edit().putInt(MODE, mode).commit();
        applyMode(activity, mode);
    }

    /** Fade the previous palette over the newly themed Activity without changing existing animations. */
    public static void finishTransition(Activity activity) {
        if (transitionImage == null) return;
        Bitmap bitmap = transitionImage;
        transitionImage = null;
        View decor = activity.getWindow().getDecorView();
        BitmapDrawable overlay = new BitmapDrawable(activity.getResources(), bitmap);
        decor.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() {
            @Override public boolean onPreDraw() {
                decor.getViewTreeObserver().removeOnPreDrawListener(this);
                overlay.setBounds(0, 0, decor.getWidth(), decor.getHeight());
                decor.getOverlay().add(overlay);
                ValueAnimator fade = ValueAnimator.ofInt(255, 0);
                fade.setDuration(motionEnabled(activity) ? 200 : 0);
                fade.addUpdateListener(value -> overlay.setAlpha((int) value.getAnimatedValue()));
                fade.addListener(new android.animation.AnimatorListenerAdapter() {
                    @Override public void onAnimationEnd(android.animation.Animator animation) {
                        decor.getOverlay().remove(overlay);
                        bitmap.recycle();
                    }
                });
                fade.start();
                return true;
            }
        });
    }
}
