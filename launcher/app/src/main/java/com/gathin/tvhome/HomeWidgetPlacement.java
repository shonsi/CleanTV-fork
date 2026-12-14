package com.gathin.tvhome;

final class HomeWidgetPlacement {
    private static final float MIN_HEADER_SCALE = 0.75f;

    private HomeWidgetPlacement() {
    }

    static float scaleToFit(int widgetWidth, int availableWidth) {
        if (widgetWidth <= 0 || availableWidth <= 0) return 0f;
        float scale = Math.min(1f, (float) availableWidth / widgetWidth);
        return scale >= MIN_HEADER_SCALE ? scale : 0f;
    }
}
