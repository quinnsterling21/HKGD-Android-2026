package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.view.View;

import java.util.ArrayList;
import java.util.Collections;

public class FrontNeckVneck extends FrontNeck {
    private boolean[][] frontNeckAndShouldersGraphicArray;
    int bottomPadding = 4;

    public FrontNeckVneck(Project project, int sqSizeInPixels, Context context, View rootView) {
        frontNeckAndShouldersGraphicArray = frontNeckAndShouldersArray(project);
        createGraphic(frontNeckAndShouldersGraphicArray, sqSizeInPixels, context, rootView);
    }

    @Override
    public void frontNeckArray(int neckStsWide, int neckDepthRows, int totalRows, int shoulderStsWide) {
        int hiddenSquares;
        int middleBindOff = 1;
        int leftRightSides;

        if (neckStsWide % 2 == 0) {
            // Even count, so add one more to make sure everything stays even
            middleBindOff++;
        }

        leftRightSides = neckStsWide - middleBindOff;

        // Leave 4 rows at the top before we start our slope
        int rowsToLeaveAtTop = 4;
        int usableNeckDepthRows = neckDepthRows - rowsToLeaveAtTop;

        ArrayList<Integer> stitchDrops = stitchDropOrderFrontNeck(usableNeckDepthRows, leftRightSides);

        // Left slope
        // Set initial hidden squares to show. Subtract bottomPadding value to allow for <bottomPadding> squares at bottom.
        hiddenSquares = rowsToLeaveAtTop;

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

    @Override
    public ArrayList<Integer> stitchDropOrderFrontNeck(int usableNeckDepthRows, int leftRightSides) {
        ArrayList<Integer> stitchDrops = new ArrayList<>();

        // We can only drop sts every two rows
        int totalDropsPerSide = usableNeckDepthRows / 2;

        // And we drop half of the sts per side
        int totalStsDroppedPerSide = leftRightSides / 2;

        // This is the linear sts per drop
        double slope = (double) totalStsDroppedPerSide / (double) totalDropsPerSide;

        double stsHolder = 0;
        for (int i = 0; i < totalDropsPerSide; i++) {
            stsHolder += slope;
            if (stsHolder >= 1.0) {
                stitchDrops.add((int) stsHolder);
                stsHolder -= (int) stsHolder;
            } else {
                stitchDrops.add(0);
            }
        }

        // TODO - do we need to reorder these to put the non-1 values to the ends?

        return stitchDrops;
    }
}
