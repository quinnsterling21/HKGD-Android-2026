package com.shirleypaden.android.handknitgarmentdesign.customclasses;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

import com.shirleypaden.android.handknitgarmentdesign.R;

public class DrawSquare extends View {
    private int sqSize = 20;
    private float[] widthArray = new float[4];
    private int[] colorArray = new int[4];

    public DrawSquare(Context context) {
        super(context);
    }

    public DrawSquare(Context context, String[] thickness, String[] color, int sqSize) {
        super(context);
        this.sqSize = sqSize;

        final float none = 0.0f;
        final float thin = 4.0f;
        final float normal = 6.0f;
        final float thick = 8.0f;
        final int clear = Color.TRANSPARENT;
        final int red = Color.RED;
        final int gray = Color.GRAY;
        final int black = Color.BLACK;

        for (int i = 0; i < 4; i++) {
            if (thickness[i].equals("none")) {
                widthArray[i] = none;
            } else if (thickness[i].equals("thin")) {
                widthArray[i] = thin;
            } else if (thickness[i].equals("thick")) {
                widthArray[i] = thick;
            } else {
                widthArray[i] = normal;
            }

            if (color[i].equals("clear")) {
                colorArray[i] = clear;
            } else if (color[i].equals("red")) {
                colorArray[i] = red;
            } else if (color[i].equals("gray")) {
                colorArray[i] = gray;
            } else {
                colorArray[i] = black;
            }
        }

        this.setBackgroundColor(getResources().getColor(R.color.sp_background));
    }

    // Example 1
    @Override
    public void onDraw(Canvas canvas) {
        for (int i = 0; i < 4; i++) {
            if (widthArray[i] > 0f) {
                Paint paint = new Paint();
                paint.setColor(colorArray[i]);
                paint.setStrokeWidth(widthArray[i]);
                if (i == 0) {
                    // Left side
                    canvas.drawLine(0, 0, 0, sqSize, paint);
                } else if (i == 1) {
                    // Top side
                    canvas.drawLine(0, 0, sqSize, 0, paint);
                } else if (i == 2) {
                    // Right side
                    canvas.drawLine(sqSize, 0, sqSize, sqSize, paint);
                } else if (i == 3) {
                    // Bottom side
                    canvas.drawLine(0, sqSize, sqSize, sqSize, paint);
                }
            }
        }
    }
}
