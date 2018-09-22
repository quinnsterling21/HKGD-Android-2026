package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.widget.TextView;

/**
 * Created by johnkennedy on 1/31/18.
 */

public class ViewAndPosition {
    private TextView textView;
    private int row;
    private int column;
    private boolean visible;

    public ViewAndPosition(TextView textView, int row, int column, boolean visible) {
        this.textView = textView;
        this.row = row;
        this.column = column;
        this.visible = visible;
    }

    public TextView getTextView() {
        return textView;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    @Override
    public String toString() {
        String viewAndPositionString = "Row: " + this.row + " | Col: " + this.column + " | Visible: " + this.visible;
        return viewAndPositionString;
    }
}
