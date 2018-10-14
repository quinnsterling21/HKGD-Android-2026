package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.view.View;

import java.util.ArrayList;
import java.util.Collections;

public class FrontNeck extends SweaterOutline {
    public boolean[][] frontNeckAndShouldersGraphicArray;
    public static int bottomPadding = 4;

    public FrontNeck() {

    }

    public FrontNeck(Project project, int sqSizeInPixels, Context context, View rootView) {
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

    public boolean[][] frontNeckAndShouldersArray(Project project) {
        // [#1 Shoulder Width] * [swatch stitches per inch]
        int totalStsWide = getTotalNeckAndShouldersStsWide(project);

        // DMC pg 25 states "use half for neck opening", so half of what is left for each shoulder
        int shoulderStsWide = getShoulderStsWide(project, totalStsWide);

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
        frontNeckArray(project, neckStsWide, neckRowsDropped, totalGraphicRows, shoulderStsWide);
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

    public void frontNeckArray(Project project, int neckStsWide, int neckDepthRows, int totalRows,
                               int shoulderStsWide) {
        int hiddenSquares;
        int leftRightThirds = (int) Math.floor(neckStsWide / 3.0);
        int middleThird = neckStsWide - (2 * leftRightThirds);

        ArrayList<Integer> stitchDrops = stitchDropOrderFrontNeck(leftRightThirds, neckDepthRows);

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
        for (int k = 0; k < middleThird; k++) {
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

    public ArrayList<Integer> stitchDropOrderFrontNeck(int stitchesToDrop, int rowsToDropOver) {
        // This figures out the order of stitch drops for the front neck round and armhole
        int stitchesLeft = stitchesToDrop;
        int currentHighestDrop = 0;
        ArrayList<Integer> stitchDrops = new ArrayList<>();
        int stitchDropItem;

        // Standard (generic) way (should be the way used most)
        // Subtract one row for the final bind off, one row for the center neck bind off, and 2 rows for padding above the final sts drop
        // We are not subtracting 2 rows for the final single stitch drop here
        int actualRowsToDropOver = rowsToDropOver - 4;
        int numberOfAdditionalStsDropItems = actualRowsToDropOver / 2;

        // Add the final single sts drop to the array
        /*if (numberOfAdditionalStsDropItems > 0) {
            stitchDrops.add(1);
            stitchesLeft -= 1;
        } else {
            // Handle the potential case where we need to drop all sts at once
            stitchDrops.add(stitchesToDrop);
            stitchesLeft -= stitchesToDrop;
        }*/

        while (stitchesLeft > 0) {
            // We're using (numberOfAdditionalStsDropItems + 1) - the +1 is for the final single sts drop which is added below
            if ((numberOfAdditionalStsDropItems - stitchDrops.size()) == 1) {
                stitchDrops.add(stitchesLeft);
                stitchesLeft -= stitchesLeft;
            } else {
                stitchDropItem = 1;
                while (stitchDropItem <= (currentHighestDrop + 1) &&
                        stitchesLeft > 0 &&
                        (numberOfAdditionalStsDropItems - stitchDrops.size()) > 1) {
                    if (stitchesLeft >= stitchDropItem) {
                        stitchDrops.add(stitchDropItem);
                        stitchesLeft = stitchesLeft - stitchDropItem;
                    } else {
                        stitchDropItem = 0;
                    }
                    stitchDropItem++;
                }
                currentHighestDrop++;
            }
        }

        double factorAvgStsToDropPerRow = avgStsToDropPerRowFrontNeck(stitchesToDrop, rowsToDropOver);
        int factorRowsPerStitchDropItem = rowsPerStitchDropItemFrontNeck(stitchDrops.size(), rowsToDropOver);

        if (factorRowsPerStitchDropItem == 0) {
            // here we need to redo stitchDrops from above to account for less rows than drops needed
            stitchDrops.clear();
            stitchesLeft = stitchesToDrop;
            int currentUpperStitchDrop = (int) (factorAvgStsToDropPerRow * 2);
            int currentMidStitchDrop = (int) factorAvgStsToDropPerRow;
            int currentLowerStitchDrop = (int) (factorAvgStsToDropPerRow * 0.5);
            if (currentUpperStitchDrop < 1) {
                currentUpperStitchDrop = 1;
            }
            if (currentMidStitchDrop < 1) {
                currentMidStitchDrop = 1;
            }
            if (currentLowerStitchDrop < 1) {
                currentLowerStitchDrop = 1;
            }

            while ((stitchesLeft > 0) && (stitchDrops.size() < rowsToDropOver)) {
                if ((stitchesLeft >= currentUpperStitchDrop) && (stitchDrops.size() < rowsToDropOver)) {
                    stitchDrops.add(currentUpperStitchDrop);
                    stitchesLeft = stitchesLeft - currentUpperStitchDrop;
                    if (currentUpperStitchDrop > 1) {
                        currentUpperStitchDrop--;
                    }
                }
                if ((stitchesLeft >= currentMidStitchDrop) && (stitchDrops.size() < rowsToDropOver)) {
                    stitchDrops.add(currentMidStitchDrop);
                    stitchesLeft = stitchesLeft - currentMidStitchDrop;
                    if (currentMidStitchDrop > 1) {
                        currentMidStitchDrop--;
                    }
                }
                if ((stitchesLeft >= currentLowerStitchDrop) && (stitchDrops.size() < rowsToDropOver)) {
                    stitchDrops.add(currentLowerStitchDrop);
                    stitchesLeft = stitchesLeft - currentLowerStitchDrop;
                    if (currentLowerStitchDrop > 1) {
                        currentLowerStitchDrop--;
                    }
                }
                if ((stitchesLeft < currentLowerStitchDrop) && (stitchesLeft > 0) && (stitchDrops.size() < rowsToDropOver)) {
                    stitchDrops.add(stitchesLeft);
                    stitchesLeft = 0;
                }
            }

            Collections.sort(stitchDrops);
            if (stitchesLeft > 0) {
                int currentItem;
                int factorAvgStitchesLeft = (int) Math.round((double) stitchesLeft / (double) rowsToDropOver);
                if (factorAvgStitchesLeft < 1) {
                    factorAvgStitchesLeft = 1;
                }

                for (int i = stitchDrops.size() - 1; i >= 0; i--) {
                    if (stitchesLeft > 0) {
                        currentItem = stitchDrops.get(i);
                        if (stitchesLeft > factorAvgStitchesLeft) {
                            stitchDrops.set(i, currentItem + factorAvgStitchesLeft);
                            stitchesLeft = stitchesLeft - factorAvgStitchesLeft;
                        } else {
                            stitchDrops.set(i, currentItem + stitchesLeft);
                            stitchesLeft = 0;
                        }
                    }
                }
            }
            return stitchDrops;
        } else {
            // factorRowsPerStitchDropItem is 1, which is the standard case above
            // Sort first
            Collections.sort(stitchDrops);
            return stitchDrops;
        }
    }

    private double avgStsToDropPerRowFrontNeck(int stitchesToDrop, int rowsToDropOver) {
        return ((double) stitchesToDrop) / ((double) rowsToDropOver);
    }

    private int rowsPerStitchDropItemFrontNeck(int stitchDropArrayLen, int rowsToDropOver) {
        return rowsToDropOver / stitchDropArrayLen;
    }
}
