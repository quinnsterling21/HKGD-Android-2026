package com.shirleypaden.android.handknitgarmentdesign.customclasses;

import android.graphics.Point;

public class SquareItem {
    private Point origin; // This is the top left point of the square
    private String[] widths;
    private String[] colors;

    public SquareItem(Point origin, String[] widths, String[] colors) {
        this.origin = origin;
        this.widths = widths;
        this.colors = colors;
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
}
