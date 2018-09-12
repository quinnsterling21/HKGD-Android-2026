package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.view.View;

import java.util.ArrayList;
import java.util.Collections;

public class FrontNeckVneck extends SweaterOutline {
    private boolean[][] frontNeckAndShouldersGraphicArray;
    int bottomPadding = 4;

    public FrontNeckVneck(Project project, int sqSizeInPixels, Context context, View rootView) {
        frontNeckAndShouldersGraphicArray = frontNeckAndShouldersArray(project);
        createGraphic(frontNeckAndShouldersGraphicArray, sqSizeInPixels, context, rootView);
    }

    @Override
    public void setRowStartOffset(boolean[][] graphicArray) {
        // Find the bottom of the neck
        int maxDepth = 0;
        for (int i = 0; i < graphicArray.length; i++) {
            for (int j = 0; j < graphicArray[1].length; j++) {
                if (!graphicArray[i][j] && j > maxDepth) {
                    maxDepth = j;
                }
            }
        }
        this.rowStartOffset = graphicArray[0].length - maxDepth;
    }

    private boolean[][] frontNeckAndShouldersArray(Project project) {
        // [#1 Shoulder Width] * [swatch stitches per inch]
        int totalStsWide = getTotalNeckAndShouldersStsWide(project);

        // DMC pg 25 states "use half for neck opening", so half of what is left for each shoulder
        int shoulderStsWide = getShoulderStsWide(totalStsWide);

        /* Since we use integer arithmetic above, we need to figure out the remaining stitches by
           subtracting what we used in both shoulders, thus [shoulderStsWide * 2].
          */
        int neckStsWide = getNeckStsWide(totalStsWide, shoulderStsWide);

        // Changed 7/25/18 to be based on KDW pg. 79 which says shaping happens over 1"
        int shoulderRowsDropped = (int) roundToNearestEven(project.getSwRowsPerInch());
        if (shoulderRowsDropped < 0) {
            shoulderRowsDropped = 0;
        }

        // [#8 Neck depth] * [swatch rows per inch]
        int neckRowsDropped = (int) roundToNearestEven(project.getBodyNeckDepth() * project.getSwRowsPerInch());

        // helper to make graphic
        int totalGraphicRows;
        if (neckRowsDropped > shoulderRowsDropped) {
            totalGraphicRows = Math.max(0, neckRowsDropped) + bottomPadding + 1;
        } else {
            totalGraphicRows = Math.max(0, shoulderRowsDropped) + bottomPadding + 1;
        }

        // Create 2D array that contains the hidden and shown squares for the graphic
        frontNeckAndShouldersGraphicArray = new boolean[(shoulderStsWide * 2) + neckStsWide][totalGraphicRows];

        // Determine if we have a shaped shoulder
        String shoulderShaping = project.getBodyShoulderType();
        boolean shaped = shoulderShaping.equals("Shaped");

        // Create the combined array of the 3 parts
        leftShoulderArray(shaped, shoulderRowsDropped, shoulderStsWide, totalGraphicRows,
                frontNeckAndShouldersGraphicArray);
        frontVneckArray(neckStsWide, neckRowsDropped, totalGraphicRows, shoulderStsWide);
        rightShoulderArray(shaped, shoulderRowsDropped, shoulderStsWide, totalGraphicRows, neckStsWide,
                frontNeckAndShouldersGraphicArray);

        StringBuilder testOutput = new StringBuilder();
        for (int i = 0; i < totalGraphicRows; i++) {
            for (int j = 0; j < ((shoulderStsWide * 2) + neckStsWide); j++) {
                //testOutput = testOutput + graphicArray[j][i] + " ";
                if (frontNeckAndShouldersGraphicArray[j][i]) {
                    testOutput.append("1 ");
                } else {
                    testOutput.append("0 ");
                }
            }
            testOutput.append("\n");
        }

        //largeLog("FrontNeckGraphicArray", testOutput.toString());

        return frontNeckAndShouldersGraphicArray;
    }

    private void frontVneckArray(int neckStsWide, int neckDepthRows, int totalRows, int shoulderStsWide) {
        int hiddenSquares;
        int middleBindOff = 1;
        int leftRightSides;

        if (neckStsWide % 2 == 0) {
            // Even count, so add one more to make sure everything stays even
            middleBindOff++;
        }

        leftRightSides = neckStsWide - middleBindOff;

        ArrayList<Integer> stitchDrops = stitchDropOrderFrontVneck(neckDepthRows, leftRightSides);

        // Left third of neck section
        // Set initial hidden squares to show. Subtract bottomPadding value to allow for <bottomPadding> squares at bottom.
        hiddenSquares = totalRows - (stitchDrops.size() * 2) - bottomPadding;

        // we need a counter to count the neck section columns
        int neckColCounter = 0;
        for (int i = 0; i < stitchDrops.size(); i++) {
            for (int j = 0; j < stitchDrops.get(i); j++) {
                // Since this is the second section (after the left shoulder, we need to add shoulderStsWide to neckColCounter
                graphicArrayColumn(frontNeckAndShouldersGraphicArray, (shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
                neckColCounter++;
            }
            hiddenSquares = hiddenSquares + 2;
        }

        // middle third of neck
        for (int k = 0; k < middleBindOff; k++) {
            graphicArrayColumn(frontNeckAndShouldersGraphicArray, (shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
            neckColCounter++;
        }

        // Subtract a hidden square for the first row addition (see graphic pg 21 of DMCH)
        hiddenSquares--;

        // right third of neck
        Collections.reverse(stitchDrops);
        for (int l = 0; l < stitchDrops.size(); l++) {
            int numStitches = stitchDrops.get(l);
            for (int m = 0; m < numStitches; m++) {
                graphicArrayColumn(frontNeckAndShouldersGraphicArray, (shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
                neckColCounter++;
            }
            hiddenSquares = hiddenSquares - 2;
        }
    }

    private ArrayList<Integer> stitchDropOrderFrontVneck(int neckDepthRows, int leftRightSides) {
        ArrayList<Integer> stitchDrops = new ArrayList<>();

        int maxDropCount = neckDepthRows / 2;
        if (leftRightSides > maxDropCount) {
            // Slope is not steep
            // First add all the 1's
            for (int i = 0; i < maxDropCount; i++) {
                stitchDrops.add(1);
            }
            // Now add the remaining
            int remainingDrops = leftRightSides - maxDropCount;
            while (remainingDrops > 0) {
                int tempItem;
                for (int i = 0; i < stitchDrops.size(); i++) {
                    tempItem = stitchDrops.get(i);
                    stitchDrops.add(i, tempItem + 1);
                    remainingDrops--;
                }
            }
            // Split larger drops to each end
            // TODO
        } else {
            // Slope is steeper

        }

        return stitchDrops;
    }
}
