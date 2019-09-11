package com.shirleypaden.android.handknitgarmentdesign.customclasses;

import android.graphics.Point;
import android.graphics.Rect;

public class SquareItem {
    private Point origin; // This is the top left point of the square
    private String[] widths;
    private String[] colors;
    private Rect rect;

    public SquareItem(Point origin, String[] widths, String[] colors, int sqSizeInPixels) {
        this.origin = origin;
        this.widths = widths;
        this.colors = colors;

        this.rect = new Rect(origin.x, origin.y, origin.x + sqSizeInPixels, origin.y + sqSizeInPixels);
    }

    public Point getOrigin() {
        return origin;
    }

    public String[] getWidths() {
        return widths;
    }

    public String[] getColors() {
        return colors;
    }

    public Rect getRect() {
        return rect;
    }
}
