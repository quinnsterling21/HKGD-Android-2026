package com.shirleypaden.android.handknitgarmentdesign.customclasses;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

import java.util.ArrayList;

public class DrawSquare_not_used extends View {
    private ArrayList<Integer[]> lines;

    final float normal = 4.0f;
    final float thick = 8.0f;
    final int red = Color.RED;
    final int gray = Color.GRAY;
    final int black = Color.BLACK;

    public DrawSquare_not_used(Context context) {
        super(context);
    }

    public DrawSquare_not_used(Context context, ArrayList<Integer[]> lines) {
        super(context);
        this.lines = lines;

        this.setBackgroundColor(Color.TRANSPARENT);
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        for (int i = 0; i < lines.size(); i++) {
            Path path = new Path();
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);

            // ArrayList of arrays of type [startX, startY, endX, endY, color, thickness]
            path.moveTo(lines.get(i)[0], lines.get(i)[1]);
            path.lineTo(lines.get(i)[2], lines.get(i)[3]);

            if (lines.get(i)[4] == 0) {
                paint.setColor(black);
            } else if (lines.get(i)[4] == 1) {
                paint.setColor(red);
            } else if (lines.get(i)[4] == 2) {
                paint.setColor(gray);
            }

            if (lines.get(i)[5] == 0) {
                paint.setStrokeWidth(normal);
            } else if (lines.get(i)[5] == 1) {
                paint.setStrokeWidth(thick);
            }
            canvas.drawPath(path, paint);
        }
    }
}