package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

import com.shirleypaden.android.handknitgarmentdesign.R;

public class Square extends View {
    private Paint[] paintArray = new Paint[4];
    private int edgeLength;

    public Square(Context context, int edgeLength, float displayDensity, String[] widths, String[] colors) {
        super(context);
        this.edgeLength = edgeLength;

        // Create the Paint and set its options
        // Thin gray line
        Paint paintGray = new Paint();
        paintGray.setColor(Color.LTGRAY);
        paintGray.setStyle(Paint.Style.STROKE);
        paintGray.setStrokeWidth(displayDensity * 2);
        // Normal black line
        Paint paintBlack = new Paint();
        paintBlack.setColor(Color.BLACK);
        paintBlack.setStyle(Paint.Style.STROKE);
        paintBlack.setStrokeWidth(displayDensity * 2);
        // Normal red line
        Paint paintRed = new Paint();
        paintRed.setColor(Color.RED);
        paintRed.setStyle(Paint.Style.STROKE);
        paintRed.setStrokeWidth(displayDensity * 2);
        // Thick black line
        Paint paintBlackThick = new Paint();
        paintBlackThick.setColor(Color.BLACK);
        paintBlackThick.setStyle(Paint.Style.STROKE);
        paintBlackThick.setStrokeWidth(displayDensity * 6);
        // Thick black line
        Paint paintNone = new Paint();
        paintNone.setColor(Color.TRANSPARENT);
        paintNone.setStyle(Paint.Style.STROKE);
        paintNone.setStrokeWidth(displayDensity * 1);

        for (int i = 0; i < 4; i++) {
            if (widths[i].equals("thick")) {
                paintArray[i] = paintBlackThick;
            } else if (colors[i].equals("black")) {
                paintArray[i] = paintBlack;
            } else if (colors[i].equals("red")) {
                paintArray[i] = paintRed;
            } else if (colors[i].equals("gray")) {
                paintArray[i] = paintGray;
            } else {
                paintArray[i] = paintNone;
            }
        }

        this.setBackgroundColor(getResources().getColor(R.color.sp_background));
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // LEFT
        if (paintArray[0] != null) {
            canvas.drawLine(0, 0, 0, edgeLength, paintArray[0]);
        }
        // TOP
        if (paintArray[1] != null) {
            canvas.drawLine(0, 0, edgeLength, 0, paintArray[1]);
        }
        // RIGHT
        if (paintArray[2] != null) {
            canvas.drawLine(edgeLength, 0, edgeLength, edgeLength, paintArray[2]);
        }
        // BOTTOM
        if (paintArray[3] != null) {
            canvas.drawLine(0, edgeLength, edgeLength, edgeLength, paintArray[3]);
        }
    }
}
