package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class CustomSquare extends View {
    private Paint paintBlack;
    private Paint paintRed;
    private Paint paintBlackThick;

    //private int originX;
    //private int originY;
    private int edgeLength;

    public CustomSquare(Context context, int edgeLength, int lineThicknessFactor, int originX, int originY) {
        super(context);

        // Create the Paint and set its options
        paintBlack = new Paint();
        paintBlack.setColor(Color.BLACK);
        paintBlack.setStyle(Paint.Style.STROKE);
        paintBlack.setStrokeWidth(getResources().getDisplayMetrics().density * lineThicknessFactor);
        paintRed = new Paint();
        paintRed.setColor(Color.RED);
        paintRed.setStyle(Paint.Style.STROKE);
        paintRed.setStrokeWidth(getResources().getDisplayMetrics().density * lineThicknessFactor);
        paintBlackThick = new Paint();
        paintBlackThick.setColor(Color.BLACK);
        paintBlackThick.setStyle(Paint.Style.STROKE);
        paintBlackThick.setStrokeWidth(getResources().getDisplayMetrics().density * lineThicknessFactor * 2);

        //this.originX = originX;
        //this.originY = originY;
        this.edgeLength = edgeLength;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        //Rect rect = new Rect(edgeLength, edgeLength, 2 * edgeLength, 2 * edgeLength);
        //canvas.drawRect(rect, paintBlack);
        canvas.drawLine(0, 0, 0, edgeLength, paintRed); // LEFT
        canvas.drawLine(0, 0, edgeLength, 0, paintBlack); // TOP
        canvas.drawLine(edgeLength, 0, edgeLength, edgeLength, paintBlack); // RIGHT
        canvas.drawLine(0, edgeLength, edgeLength, edgeLength, paintBlackThick); // BOTTOM
    }
}
