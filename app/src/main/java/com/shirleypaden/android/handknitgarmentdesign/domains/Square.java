package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

public class Square extends View {
    private Paint leftPaint;
    private Paint topPaint;
    private Paint rightPaint;
    private Paint bottomPaint;
    private int edgeLength;

    public Square(Context context, int edgeLength, Paint leftPaint,
                  Paint topPaint, Paint rightPaint, Paint bottomPaint) {
        super(context);
        this.leftPaint = leftPaint;
        this.topPaint = topPaint;
        this.rightPaint = rightPaint;
        this.bottomPaint = bottomPaint;
        this.edgeLength = edgeLength;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // LEFT
        if (this.leftPaint != null) {
            canvas.drawLine(0, 0, 0, edgeLength, leftPaint);
        }
        // TOP
        if (this.topPaint != null) {
            canvas.drawLine(0, 0, edgeLength, 0, topPaint);
        }
        // RIGHT
        if (this.rightPaint != null) {
            canvas.drawLine(edgeLength, 0, edgeLength, edgeLength, rightPaint);
        }
        // BOTTOM
        if (this.bottomPaint != null) {
            canvas.drawLine(0, edgeLength, edgeLength, edgeLength, bottomPaint);
        }
    }
}
