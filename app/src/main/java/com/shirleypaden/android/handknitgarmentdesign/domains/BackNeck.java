package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.view.View;

import java.util.ArrayList;
import java.util.Collections;

public class BackNeck extends SweaterOutline {
    private boolean[][] backNeckAndShouldersGraphicArray;
    int bottomPadding = 4;

    public BackNeck(Project project, int sqSizeInPixels, Context context, View rootView) {
        backNeckAndShouldersGraphicArray = backNeckAndShouldersArray(project);
        createGraphic(backNeckAndShouldersGraphicArray, sqSizeInPixels, context, rootView);
    }

    @Override
    public void setRowStartOffset(int arrayRowCount) {
        // Initially set the start row offset to the bottomPadding
        this.rowStartOffset = bottomPadding;
        // If the row count is odd, offset this by one more so that the row numbers are placed next to the bind-offs
        if (arrayRowCount % 2 == 1) {
            this.rowStartOffset++;
        }
    }

    private boolean[][] backNeckAndShouldersArray(Project project) {
        // Use one-half initial bind off method (pg 78 of Knitwear Design Workshop)
        // [#1 Shoulder Width] * [swatch stitches per inch]
        int totalStsWide = (int) ((project.getBodyShoulderWidth() +
                project.getBodyShoulderWidthEase()) * project.getSwStsPerInch());

        // Add the selvedge stitches in
        totalStsWide += project.getSwSelvedgeSts();

        // DMC pg 25 states "use half for neck opening", so half of what is left for each shoulder
        int shoulderStsWide = totalStsWide / 4;

        /* Since we use integer arithmetic above, we need to figure out the remaining stitches by
           subtracting what we used in both shoulders, thus [shoulderStsWide * 2].
          */
        int neckStsWide = totalStsWide - (shoulderStsWide * 2);

        // ([#4 Raglan depth] - [#3 armhole depth]) * [swatch rows per inch]
        /*int shoulderRowsDropped = (int) (((project.getBodyRaglanDepth() +
                project.getBodyRaglanDepthEase()) -
                (project.getBodyArmholeDepth() + project.getBodyArmholeDepthEase())) *
                project.getSwRowsPerInch());*/
        // Changed 7/25/18 to be based on KDW pg. 79 which says shaping happens over 1"
        int shoulderRowsDropped = (int) project.getSwRowsPerInch();
        if (shoulderRowsDropped < 0) {
            shoulderRowsDropped = 0;
        }

        // [3/4 inch] * [swatch rows per inch]
        // From pg 80 of KDW, "shape the back neck over 3/4", using the one-half initial bind-off method"
        int neckRowsDropped = (int) (0.75 * project.getSwRowsPerInch());

        // helper to make graphic
        int totalGraphicRows;
        if (neckRowsDropped > shoulderRowsDropped) {
            totalGraphicRows = Math.max(0, neckRowsDropped) + bottomPadding + 1;
        } else {
            totalGraphicRows = Math.max(0, shoulderRowsDropped) + bottomPadding + 1;
        }

        // Create 2D array that contains the hidden and shown squares for the graphic
        backNeckAndShouldersGraphicArray = new boolean[(shoulderStsWide * 2) + neckStsWide][totalGraphicRows];

        // Create the combined array of the 3 parts
        leftShoulderArray(shoulderRowsDropped, shoulderStsWide, totalGraphicRows,
                backNeckAndShouldersGraphicArray);
        backNeckArray(neckStsWide, neckRowsDropped, totalGraphicRows, shoulderStsWide);
        rightShoulderArray(shoulderRowsDropped, shoulderStsWide, totalGraphicRows, neckStsWide,
                backNeckAndShouldersGraphicArray);

        StringBuilder testOutput = new StringBuilder();
        for (int i = 0; i < totalGraphicRows; i++) {
            for (int j = 0; j < ((shoulderStsWide * 2) + neckStsWide); j++) {
                //testOutput = testOutput + graphicArray[j][i] + " ";
                if (backNeckAndShouldersGraphicArray[j][i]) {
                    testOutput.append("1 ");
                } else {
                    testOutput.append("0 ");
                }
            }
            testOutput.append("\n");
        }

        //Log.i("BackNeckGraphicArray", testOutput.toString());

        return backNeckAndShouldersGraphicArray;
    }

    private void backNeckArray(int neckStsWide, int neckDepthRows, int totalRows, int shoulderStsWide) {
        int hiddenSquares;
        int leftRightQuarters = (int) Math.floor(neckStsWide / 4.0);
        int middleHalf = neckStsWide - (2 * leftRightQuarters);

        ArrayList<Integer> stitchDrops = figureOutLinearStitchDropOrder(leftRightQuarters, neckDepthRows);

        // Left quarter of neck section
        // Set initial hidden squares to show. Subtract bottomPadding value to allow for <bottomPadding> squares at bottom.
        hiddenSquares = totalRows - (stitchDrops.size() * 2) - bottomPadding;

        // we need a counter to count the neck section columns
        int neckColCounter = 0;
        for (int i = 0; i < stitchDrops.size(); i++) {
            for (int j = 0; j < stitchDrops.get(i); j++) {
                // Since this is the second section (after the left shoulder, we need to add shoulderStsWide to neckColCounter
                graphicArrayColumn(backNeckAndShouldersGraphicArray, (shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
                neckColCounter++;
            }
            hiddenSquares = hiddenSquares + 2;
        }

        // middle half of neck
        for (int k = 0; k < middleHalf; k++) {
            graphicArrayColumn(backNeckAndShouldersGraphicArray, (shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
            neckColCounter++;
        }

        // Subtract a hidden square for the first row addition (see graphic pg 21 of DMCH)
        hiddenSquares--;

        // right quarter of neck
        Collections.reverse(stitchDrops);
        for (int l = 0; l < stitchDrops.size(); l++) {
            int numStitches = stitchDrops.get(l);
            for (int m = 0; m < numStitches; m++) {
                graphicArrayColumn(backNeckAndShouldersGraphicArray, (shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
                neckColCounter++;
            }
            hiddenSquares = hiddenSquares - 2;
        }
    }
}
