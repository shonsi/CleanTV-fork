package com.gathin.tvhome;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class HomeWidgetPlacementTest {
    @Test
    public void keepsNaturalSizeWhenWidgetFits() {
        assertEquals(1f, HomeWidgetPlacement.scaleToFit(640, 640), 0f);
        assertEquals(1f, HomeWidgetPlacement.scaleToFit(640, 700), 0f);
    }

    @Test
    public void scalesWidgetToFitWhenShrinkIsLimited() {
        assertEquals(0.8f, HomeWidgetPlacement.scaleToFit(640, 512), 0.001f);
    }

    @Test
    public void rejectsHeaderSlotsThatWouldMakeWidgetTooSmall() {
        assertEquals(0f, HomeWidgetPlacement.scaleToFit(640, 479), 0f);
        assertEquals(0f, HomeWidgetPlacement.scaleToFit(640, 0), 0f);
    }
}
