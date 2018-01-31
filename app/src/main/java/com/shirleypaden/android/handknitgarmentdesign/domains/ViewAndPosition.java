package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.widget.TextView;

/**
 * Created by johnkennedy on 1/31/18.
 */

public class ViewAndPosition {
    private TextView textView;
    private int row;
    private int column;

    public ViewAndPosition(TextView textView, int row, int column) {
        this.textView = textView;
        this.row = row;
        this.column = column;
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
}
