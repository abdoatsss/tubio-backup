package com.liskovsoft.smartyoutubetv2.tv.ui.widgets.glass;

import android.os.Build.VERSION;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;

/**
 * TUBIO DESIGN SYSTEM: focus motion.<br/>
 * One consistent "lift" for every focusable surface: short, decelerating, hardware-layer scale.
 * Never animate layout params or blur on focus.
 */
public final class TubioFocus {
    public static final float SCALE_CARD = 1.08f;
    public static final float SCALE_BUTTON = 1.12f;
    public static final float SCALE_PILL = 1.04f;
    public static final long DURATION_MS = 160;
    private static final Interpolator INTERPOLATOR = new DecelerateInterpolator(1.6f);

    private TubioFocus() {
    }

    /**
     * Animate a focus change. Call from OnFocusChangeListener.
     */
    public static void animate(View view, boolean focused, float scale) {
        if (view == null) {
            return;
        }

        float target = focused ? scale : 1f;
        view.animate()
                .scaleX(target)
                .scaleY(target)
                .setDuration(DURATION_MS)
                .setInterpolator(INTERPOLATOR)
                .withLayer()
                .start();

        if (VERSION.SDK_INT >= 21) {
            view.setTranslationZ(focused ? view.getResources().getDisplayMetrics().density * 6 : 0);
        }
    }

    /**
     * Attach a scale-on-focus behaviour, preserving any existing listener passed in.
     */
    public static void attach(View view, float scale, View.OnFocusChangeListener chained) {
        if (view == null) {
            return;
        }

        view.setOnFocusChangeListener((v, hasFocus) -> {
            animate(v, hasFocus, scale);
            if (chained != null) {
                chained.onFocusChange(v, hasFocus);
            }
        });
    }

    public static void attach(View view, float scale) {
        attach(view, scale, null);
    }
}
