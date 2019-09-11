package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

import com.shirleypaden.android.handknitgarmentdesign.customclasses.SquareItem;

import java.util.ArrayList;

public class SquaresView extends View {
    private Paint[] paintArray = new Paint[4];
    private Paint paintGray;
    private Paint paintBlack;
    private Paint paintRed;
    private Paint paintBlackThick;
    private Paint paintNone;
    private Paint paintFill;
    private int edgeLength;
    private ArrayList<SquareItem> squares;

    public SquaresView(Context context, int edgeLength, float displayDensity, ArrayList<SquareItem> squareItems) {
        // String[] widths, String[] colors
        super(context);
        this.edgeLength = edgeLength;
        this.squares = squareItems;

        // Create the Paint and set its options
        // Thin gray line
        paintGray = new Paint();
        paintGray.setColor(Color.LTGRAY);
        paintGray.setStyle(Paint.Style.STROKE);
        paintGray.setStrokeWidth(displayDensity * 2);
        // Normal black line
        paintBlack = new Paint();
        paintBlack.setColor(Color.BLACK);
        paintBlack.setStyle(Paint.Style.STROKE);
        paintBlack.setStrokeWidth(displayDensity * 2);
        // Normal red line
        paintRed = new Paint();
        paintRed.setColor(Color.RED);
        paintRed.setStyle(Paint.Style.STROKE);
        paintRed.setStrokeWidth(displayDensity * 2);
        // Thick black line
        paintBlackThick = new Paint();
        paintBlackThick.setColor(Color.BLACK);
        paintBlackThick.setStyle(Paint.Style.STROKE);
        paintBlackThick.setStrokeWidth(displayDensity * 6);
        // Thick black line
        paintNone = new Paint();
        paintNone.setColor(Color.TRANSPARENT);
        paintNone.setStyle(Paint.Style.STROKE);
        paintNone.setStrokeWidth(displayDensity * 1);

        // Fill paint (WHITE)
        paintFill = new Paint();
        paintFill.setStyle(Paint.Style.FILL);
        paintFill.setColor(Color.WHITE);

        //this.setBackgroundColor(getResources().getColor(R.color.sp_background));
        //this.setBackgroundColor(getResources().getColor(R.color.green_semi_transparent));
        this.setBackgroundColor(Color.TRANSPARENT);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Point origin;
        Rect rect;

        for (SquareItem square : squares) {
            // Top left corner of the square
            origin = square.getOrigin();

            // Make a white square first, and then draw the borders
            rect = square.getRect();
            canvas.drawRect(rect, paintFill);

            // Figure out the paint to use
            for (int i = 0; i < 4; i++) {
                if (square.getWidths()[i].equals("thick")) {
                    paintArray[i] = paintBlackThick;
                } else if (square.getColors()[i].equals("black")) {
                    paintArray[i] = paintBlack;
                } else if (square.getColors()[i].equals("red")) {
                    paintArray[i] = paintRed;
                } else if (square.getColors()[i].equals("gray")) {
                    paintArray[i] = paintGray;
                } else {
                    paintArray[i] = paintNone;
                }
            }

            // LEFT
            if (paintArray[0] != null) {
                canvas.drawLine(origin.x, origin.y, origin.x, origin.y + edgeLength, paintArray[0]);
            }
            // TOP
            if (paintArray[1] != null) {
                canvas.drawLine(origin.x, origin.y, origin.x + edgeLength, origin.y, paintArray[1]);
            }
            // RIGHT
            if (paintArray[2] != null) {
                canvas.drawLine(origin.x + edgeLength, origin.y, origin.x + edgeLength, origin.y + edgeLength, paintArray[2]);
            }
            // BOTTOM
            if (paintArray[3] != null) {
                canvas.drawLine(origin.x, origin.y + edgeLength, origin.x + edgeLength, origin.y + edgeLength, paintArray[3]);
            }
        }
    }
}
