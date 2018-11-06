package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class DoubleTaperLowerBody extends SweaterOutline {
    private boolean[][] dtLowerBodyGraphicArray;
    private int dt_top_cols;
    private boolean stsEven;
    private boolean cropped;
    private final int numBlankCols = 4;
    private int leftSideFinalColumn; // This is the left inside edge of middle of the double taper graphic

    public DoubleTaperLowerBody(Project project, int sqSizeInPixels, Context context, View rootView) {
        stsEven = isStitchCountEvenBody(project);
        dtLowerBodyGraphicArray = dtLowerBodyArray(project);

        if (dtLowerBodyGraphicArray.length % 2 == 0) {
            leftSideFinalColumn = (dtLowerBodyGraphicArray.length / 2) - (numBlankCols / 2);
        } else {
            leftSideFinalColumn = (dtLowerBodyGraphicArray.length / 2) - ((numBlankCols / 2) - 1);
        }

        createGraphic(dtLowerBodyGraphicArray, sqSizeInPixels, context, rootView);
        //outputGraphicToLogcat(dtLowerBodyGraphicArray[0].length, dtLowerBodyGraphicArray.length, dtLowerBodyGraphicArray);
    }

    private boolean[][] dtLowerBodyArray(Project project) {
        // This will help us with the graphic for the Double Taper lower body (the "hourglass" shape)
        // Swatch
        double rpi = project.getSwRowsPerInch();
        double spi = project.getSwStsPerInch();
        int selvSts = project.getSwSelvedgeSts();

        // Horizontal measurements
        double measBustTotal = project.getBodyChestBust() + project.getBodyChestBustEase();
        double measWaistTotal = project.getBodyWaist() + project.getBodyWaistEase();
        double measHipsTotal = project.getBodyHips() + project.getBodyHipsEase();

        // Vertical measurements
        // Per Shirley's email on 2/12/18, use 2.5 inches for this measurement
        double measUpperWorkEven = 2.5;
        // Per Shirley's email on 2/12/18, use 1.5 inches for this measurement
        double measWaistHeight = 1.5;
        // Per Craftsy class, work even for 3 inches from the bottom, then start decreasing
        // On 10/18/18 Shirley requested that we have the user pick this value (limited to
        // between 1” and 36”).
        double measLowerWorkEven = project.getBodyHipHeight();
        // For some of our calcs we still need the 3" measurement, for example when the hip
        // height is greater than 3" for when we are making a dress
        double measLowerWorkEvenForCalcs;
        if (measLowerWorkEven > 3.0) {
            measLowerWorkEvenForCalcs = 3.0;
        } else {
            measLowerWorkEvenForCalcs = measLowerWorkEven;
        }

        cropped = project.getCropType().equals("Crop");
        // If we have a crop top, the lower work even doesn't exist so set it to zero
        if (cropped) {
            measLowerWorkEven = 0.0;
            measLowerWorkEvenForCalcs = 0.0;
        }

        // Per Shirley's email on 2/12/18, this is waist to bust measurement
        double measWaistToBust = project.getBodyLenWaistToUnderarm() + project.getBodyLenWaistToUnderarmEase();
        //double measWaistToHip = project.getBodyLenWaistToHip() + project.getBodyLenWaistToHipEase();
        double measWaistToHip = project.getBodyLenWaistToHip();
        double measUpperShapingArea = measWaistToBust - measUpperWorkEven - (0.5 * measWaistHeight);
        double measLowerShapingArea = measWaistToHip - measLowerWorkEvenForCalcs - (0.5 * measWaistHeight);

        // Make sure lower shaping area is not negative
        if (measLowerShapingArea < 0.0) {
            measLowerShapingArea = 0.0;
        }

        // Handle cases where user puts in impossible measurements
        if (measUpperShapingArea < 0.0) {
            measUpperWorkEven = 1.0;
            measUpperShapingArea = measWaistToBust - measUpperWorkEven;
        }
        // Check one more time
        if (measUpperShapingArea < 0.0) {
            measUpperWorkEven = 0.0;
            measUpperShapingArea = measWaistToBust - measUpperWorkEven;
        }
        // And add a default value if measUpperShapingArea is still negative so we avoid a crash
        if (measUpperShapingArea < 0.0) {
            measUpperShapingArea = 1.0;
        }

        // Calculate stitches across each major measurement
        int stsBust;
        int stsWaist;
        int stsHips;
        if (project.getStsCountAutoManual() == 0) {
            // Auto, so round to even or odd based on what the front and back neck are doing
            if (stsEven) {
                // We are even, so make the rest even
                stsBust = (int) roundToNearestEven(((measBustTotal / 2.0) * spi) + selvSts);
                stsWaist = (int) roundToNearestEven(((measWaistTotal / 2.0) * spi) + selvSts);
                stsHips = (int) roundToNearestEven(((measHipsTotal / 2.0) * spi) + selvSts);
            } else {
                // We are odd, so make the rest odd
                stsBust = (int) roundToNearestOdd(((measBustTotal / 2.0) * spi) + selvSts);
                stsWaist = (int) roundToNearestOdd(((measWaistTotal / 2.0) * spi) + selvSts);
                stsHips = (int) roundToNearestOdd(((measHipsTotal / 2.0) * spi) + selvSts);
            }
        } else {
            // Manual
            if (isStitchCountEvenBody(project)) {
                // Make sure sts counts are even
                stsBust = (int) roundToNearestEven(((measBustTotal / 2.0) * spi) + selvSts);
                stsWaist = (int) roundToNearestEven(((measWaistTotal / 2.0) * spi) + selvSts);
                stsHips = (int) roundToNearestEven(((measHipsTotal / 2.0) * spi) + selvSts);
            } else {
                // Make sure sts counts are odd
                stsBust = (int) roundToNearestOdd(((measBustTotal / 2.0) * spi) + selvSts);
                stsWaist = (int) roundToNearestOdd(((measWaistTotal / 2.0) * spi) + selvSts);
                stsHips = (int) roundToNearestOdd(((measHipsTotal / 2.0) * spi) + selvSts);
            }
        }

        // Figure out widest stitch count
        int totalCols = stsHips;
        if (stsWaist > totalCols) {
            totalCols = stsWaist;
        }
        if (stsBust > totalCols) {
            totalCols = stsBust;
        }

        // And also figure out our narrowest columns
        int narrowestCols = stsHips;
        if (stsWaist < narrowestCols) {
            narrowestCols = stsWaist;
        }
        if (stsBust < narrowestCols) {
            narrowestCols = stsBust;
        }

        // Calculate rows between the major measurements
        // Rounding up or down here is according to pg 108 of Knitwear Design Workshop
        // 9/18/18 - Changed this to be just round to the nearest even instead of the round up/down to the nearest even as per pg 108
        int rowsUpperWorkEven = (int) roundToNearestEven(rpi * measUpperWorkEven);
        int rowsUpperShapingArea = (int) roundToNearestEven(rpi * measUpperShapingArea);
        int rowsLowerWorkEven;
        int rowsLowerWorkEvenForCalcs;
        if (cropped) {
            rowsLowerWorkEven = 0;
            rowsLowerWorkEvenForCalcs = 0;
        } else {
            rowsLowerWorkEven = (int) roundToNearestEven(rpi * measLowerWorkEven);
            rowsLowerWorkEvenForCalcs = (int) roundToNearestEven(rpi * measLowerWorkEvenForCalcs);
        }

        int rowsLowerShapingArea = (int) roundToNearestEven(rpi * measLowerShapingArea);
        // Figure out the total rows, and determine the waist rows as the left overs
        double hipToUnderarm = measWaistToHip + measWaistToBust;
        int totalRows = (int) roundToNearestEven(rpi * hipToUnderarm);
        //int rowsWaist = (int) roundToNearestEven(rpi * measWaistHeight);
        int rowsWaist = totalRows - rowsUpperWorkEven - rowsUpperShapingArea - rowsLowerShapingArea - rowsLowerWorkEvenForCalcs;

        // Figure out stitch drop input values for lower shaping area
        int totalStsDroppedPerSide = (Math.abs(stsHips - stsWaist) / 2);
        // Per class and book, remove one stitch and one row since we do the first stitch decrease
        // immediately.
        int stitchesToDropLowerShaping = (Math.abs(stsHips - stsWaist) / 2) - 1;

        // Remove an extra stitch so that we can add it right at the end before we do the waist
        stitchesToDropLowerShaping--;
        if (stitchesToDropLowerShaping < 0) {
            stitchesToDropLowerShaping = 0;
        }
        int rowsToDropOverLowerShaping = rowsLowerShapingArea - 2;

        // Figure out stitch drop input values for upper shaping area
        // Per class and book, remove one stitch and one row since we do the first stitch decrease immediately.
        int stitchesToDropUpperShaping = (Math.abs(stsBust - stsWaist) / 2);
        int rowsToDropOverUpperShaping = rowsUpperShapingArea - 2;
        // Remove an extra stitch so that we can add it right at the end before we do the waist
        stitchesToDropUpperShaping--;

        // Figure out the stitch drop order
        ArrayList<Integer> dtLowerShapingStsDrops = shapingFormulaDoubleTaper(stitchesToDropLowerShaping,
                rowsToDropOverLowerShaping / 2,
                true);
        ArrayList<Integer> dtUpperShapingStsDrops = shapingFormulaDoubleTaper(stitchesToDropUpperShaping,
                rowsToDropOverUpperShaping / 2,
                false);

        // Add back the initially dropped stitch and 2 rows from above, if needed
        if (stitchesToDropLowerShaping != 0) {
            // We want the initial drop at the beginning
            dtLowerShapingStsDrops.add(0, 1);
        }

        // Total height of lower and upper parts of graphic
        int totalRowsLowerPart = rowsLowerWorkEven + rowsLowerShapingArea + rowsWaist;
        int totalRowsUpperPart = rowsUpperWorkEven + rowsUpperShapingArea;

        // Two section arrays
        boolean[][] dtLowerBodyGraphicArray = new boolean[totalCols][totalRowsLowerPart];
        boolean[][] dtUpperBodyGraphicArray = new boolean[totalCols][totalRowsUpperPart];

        // Lower Shaping Area
        if (stsWaist < stsHips) {
            dtLowerBodyTaperBottomWaistSmaller(rowsLowerWorkEven, totalRowsLowerPart, stsWaist, dtLowerShapingStsDrops,
                    dtLowerBodyGraphicArray, rowsWaist, totalStsDroppedPerSide);
        } else if (stsWaist > stsHips) {
            dtLowerBodyTaperBottomWaistBigger(rowsLowerWorkEven, totalRowsLowerPart, stsHips, dtLowerShapingStsDrops,
                    dtLowerBodyGraphicArray, rowsWaist);
        } else {
            // No increase or decrease, just stright up
            dtLowerBodyTaperNoTaper(dtLowerBodyGraphicArray, stsWaist, totalRowsLowerPart);
        }

        // Upper Shaping Area
        if (stsWaist < stsBust) {
            dtLowerBodyTaperTopWaistSmaller(rowsUpperWorkEven, totalRowsUpperPart, stsWaist, dtUpperShapingStsDrops,
                    dtUpperBodyGraphicArray);
        } else if (stsWaist > stsBust) {
            dtLowerBodyTaperTopWaistBigger(rowsUpperWorkEven, totalRowsUpperPart, stsBust, dtUpperShapingStsDrops,
                    dtUpperBodyGraphicArray);
        } else {
            // No increase or decrease, just stright up
            dtLowerBodyTaperNoTaper(dtUpperBodyGraphicArray, stsWaist, totalRowsUpperPart);
        }

        //outputGraphicToLogcat(dtUpperBodyGraphicArray);
        //outputGraphicToLogcat(dtLowerBodyGraphicArray);

        // Remove rows on the top and bottom that are all false
        dtLowerBodyGraphicArray = dtRemoveBlankRows(dtLowerBodyGraphicArray);
        totalRowsLowerPart = dtLowerBodyGraphicArray[0].length;
        dtUpperBodyGraphicArray = dtRemoveBlankRows(dtUpperBodyGraphicArray);
        totalRowsUpperPart = dtUpperBodyGraphicArray[0].length;

        // Combine the two arrays into one
        // The combined array
        boolean[][] dtFullBodyGraphicArray = new boolean[totalCols][totalRowsUpperPart + totalRowsLowerPart];
        for (int i = 0; i < totalCols; i++) {
            for (int j = 0; j < totalRowsUpperPart; j++) {
                dtFullBodyGraphicArray[i][j] = dtUpperBodyGraphicArray[i][j];
            }
            for (int k = 0; k < totalRowsLowerPart; k++) {
                dtFullBodyGraphicArray[i][totalRowsUpperPart + k] = dtLowerBodyGraphicArray[i][k];
            }
        }

        // Remove the 'extra' middle columns
        int colsToRemove = narrowestCols - 6;
        boolean[][] dtSmallerBodyGraphicArray;
        dtSmallerBodyGraphicArray = dtRemoveMiddleCols(dtFullBodyGraphicArray, colsToRemove);

        // Store colsToRemove value
        dt_top_cols = colsToRemove;

        // Output to logcat
        //outputGraphicToLogcat(totalRowsUpperPart, totalCols, dtUpperBodyGraphicArray);
        //outputGraphicToLogcat(totalRowsLowerPart, totalCols, dtLowerBodyGraphicArray);

        return dtSmallerBodyGraphicArray;
    }

    private  boolean[][] dtRemoveMiddleCols(boolean[][] dtFullBodyGraphicArray, int colsToRemove) {
        int colsEachSide = (dtFullBodyGraphicArray.length - colsToRemove) / 2;
        boolean[][] dtSmallerGraphicArray = new boolean[dtFullBodyGraphicArray.length - colsToRemove + numBlankCols][dtFullBodyGraphicArray[0].length];

        // Left columns
        for (int i = 0; i < colsEachSide; i++) {
            dtSmallerGraphicArray[i] = dtFullBodyGraphicArray[i];
        }

        // Middle blank columns
        for (int j = 0; j < numBlankCols; j++) {
            for (int k = 0; k < dtFullBodyGraphicArray[0].length; k++) {
                // Fill in the middle columns with blanks
                dtSmallerGraphicArray[colsEachSide + j][k] = false;
            }
        }

        // Right columns
        for (int m = colsEachSide + colsToRemove; m < dtFullBodyGraphicArray.length; m++) {
            dtSmallerGraphicArray[numBlankCols + m - colsToRemove] = dtFullBodyGraphicArray[m];
        }

        return dtSmallerGraphicArray;
    }

    private void dtLowerBodyTaperTopWaistSmaller(int rowsWorkEven, int totalRows, int stsMiddleCols,
                                                        ArrayList<Integer> stsDrops, boolean[][] graphicArray) {
        // Since we will invert this one, we start off showing the upperWorkEven squares
        int shownSquares = rowsWorkEven;
        int colNum = 0;
        // Remove one shown square so that we shift this up and have all drops happen on an odd numbered row
        shownSquares = shownSquares - 1;

        // Reverse stsDrops since we are going to invert the image
        Collections.reverse(stsDrops);
        int lastIndex = stsDrops.size();

        // Left side
        // Lower shaping area increases
        boolean addBack = true;
        int posOfAddBack = 0;
        for (int i = 0; i < stsDrops.size(); i++) {
            if (stsDrops.get(i) != 0) {
                graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                if (colNum < (graphicArray.length - 1)) {
                    // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                    colNum++;
                }
            }
            if (addBack) {
                // And add back the other two that we removed early on
                shownSquares = shownSquares + 2;
                addBack = false;
                posOfAddBack = i;
            }
            if (i <= lastIndex) {
                shownSquares = shownSquares + 2;
            }
        }
        // Drop the final stitch we took away
        graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
        colNum++;

        // Middle section
        // Add back the row we removed above (which offsets the drops to be on the odd rows)
        shownSquares++;
        for (int i = 0; i < stsMiddleCols; i++) {
            graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
            if (colNum < (graphicArray.length - 1)) {
                // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                colNum++;
            }
        }
        // Remove the row we added immediately above (so we can again offset the drops to be on the odd rows)
        shownSquares--;

        // Pop the first stitch
        graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
        shownSquares = shownSquares - 2;
        colNum++;

        // Right section
        // First reverse the stitch drops
        Collections.reverse(stsDrops);
        // Lower shaping area increases
        for (int j = 0; j < stsDrops.size(); j++) {
            if (stsDrops.get(j) != 0) {
                graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                if (colNum < (graphicArray.length - 1)) {
                    // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                    colNum++;
                }
            }
            if (!addBack && j == (stsDrops.size() - posOfAddBack - 2)) {
                // And add back the other two that we removed early on
                shownSquares = shownSquares - 2;
                addBack = true;
            }
            if (j <= lastIndex) {
                shownSquares = shownSquares - 2;
            }
        }

        // Invert the array about the horizontal axis (put the bottom to the top and vice versa)
        for(int k = 0; k < graphicArray.length; k++) {
            for (int m = 0; m < graphicArray[k].length / 2; m++) {
                boolean temp = graphicArray[k][m];
                graphicArray[k][m] = graphicArray[k][graphicArray[k].length - m - 1];
                graphicArray[k][graphicArray[k].length - m - 1] = temp;
            }
        }
    }

    private void dtLowerBodyTaperTopWaistBigger(int rowsWorkEven, int totalRows, int stsMiddleCols,
                                                       ArrayList<Integer> stsDrops, boolean[][] graphicArray) {
        int shownSquares = 0;
        int colNum = 0;
        int lastIndex = stsDrops.size() - 1;

        // Add a square as an offset
        shownSquares++;

        // Left side
        // Lower shaping area increases
        for (int i = 0; i < stsDrops.size(); i++) {
            if (stsDrops.get(i) != 0) {
                graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                if (colNum < (graphicArray.length - 1)) {
                    // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                    colNum++;
                }
            }
            if (i < lastIndex) {
                shownSquares = shownSquares + 2;
            }
        }

        // Middle section
        // Since we are including the bust rows add them here, and remove the offset we added above
        shownSquares = shownSquares + rowsWorkEven - 1;

        for (int i = 0; i < stsMiddleCols; i++) {
            graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
            if (colNum < (graphicArray.length - 1)) {
                // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                colNum++;
            }
        }

        // Since we are including the bust, we need to drop the bust rows so we can start the lower shaping area increases
        shownSquares = shownSquares - rowsWorkEven;

        // Right section
        // First reverse the stitch drops
        Collections.reverse(stsDrops);
        // Lower shaping area increases
        for (int j = 0; j < stsDrops.size(); j++) {
            if (stsDrops.get(j) != 0) {
                graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                if (colNum < (graphicArray.length - 1)) {
                    // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                    colNum++;
                }
            }
            if (j < lastIndex) {
                shownSquares = shownSquares - 2;
            }
        }
    }

    private void dtLowerBodyTaperNoTaper(boolean[][] graphicArray, int stsWaist, int rowsTotal) {
        for (int i = 0; i < stsWaist; i++) {
            graphicArrayColumn(graphicArray, i, 0, rowsTotal);
        }
    }

    private void dtLowerBodyTaperBottomWaistSmaller(int rowsWorkEven, int totalRows,
                                                    int stsMiddleCols, ArrayList<Integer> stsDrops,
                                                    boolean[][] graphicArray, int rowsWaist,
                                                    int totalStsDroppedPerSide) {
        if (stsDrops.size() > 0) {
            // Lower work even and lower shaping area
            int shownSquares = rowsWorkEven;
            int colNum = 0;
            int lastIndex = stsDrops.size() - 1;

            // Left side
            // Lower shaping area increases
            for (int i = 0; i < stsDrops.size(); i++) {
                if (cropped) {
                    if (i <= lastIndex) {
                        // Each drop happens over 2 rows
                        shownSquares += 2;
                    }
                    if (stsDrops.get(i) != 0) {
                        graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                        if (colNum < (graphicArray.length - 1)) {
                            // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                            colNum++;
                        }
                    }
                } else {
                    if (stsDrops.get(i) != 0) {
                        graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                        if (colNum < (graphicArray.length - 1)) {
                            // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                            colNum++;
                        }
                    }
                    if (i <= lastIndex) {
                        // Each drop happens over 2 rows
                        shownSquares = shownSquares + 2;
                    }
                }
            }
            // Drop the final stitch we took away
            graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
            colNum++;

            // Middle section
            // Since we are including the waist rows add them here
            shownSquares = shownSquares + rowsWaist;

            for (int i = 0; i < stsMiddleCols; i++) {
                graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                if (colNum < (graphicArray.length - 1)) {
                    // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                    colNum++;
                }
            }

            // Since we are including the waist, we need to drop the waist rows so we can start the lower shaping area increases
            shownSquares = shownSquares - rowsWaist;

            // Pop the first stitch
            graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
            colNum++;

            // Right section
            // First reverse the stitch drops
            Collections.reverse(stsDrops);
            // Lower shaping area increases
            for (int j = 0; j < stsDrops.size(); j++) {
                if (cropped) {
                    if (stsDrops.get(j) != 0) {
                        graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                        if (colNum < (graphicArray.length - 1)) {
                            // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                            colNum++;
                        }
                    }
                    if (j <= lastIndex) {
                        shownSquares = shownSquares - 2;
                    }
                } else {
                    if (j <= lastIndex) {
                        shownSquares = shownSquares - 2;
                    }
                    if (stsDrops.get(j) != 0) {
                        graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                        if (colNum < (graphicArray.length - 1)) {
                            // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                            colNum++;
                        }
                    }
                }
            }
        } else {
            // We end up here if there are no stitch drops in the arraylist, so we just need to
            // drop one on each side (the ones that were taken away before we did the shaping formula)
            int shownSquares = rowsWorkEven + (totalRows - rowsWorkEven - rowsWaist);
            int colNum = 0;
            graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
            if (colNum < (graphicArray.length - 1)) {
                // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                colNum++;
            }

            // Middle section
            // Since we are including the waist rows add them here
            shownSquares = shownSquares + rowsWaist;

            for (int i = 0; i < stsMiddleCols; i++) {
                graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                if (colNum < (graphicArray.length - 1)) {
                    // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                    colNum++;
                }
            }

            // Since we are including the waist, we need to drop the waist rows so we can start the lower shaping area increases
            shownSquares = shownSquares - rowsWaist;

            graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
            if (colNum < (graphicArray.length - 1)) {
                // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                colNum++;
            }
        }
    }

    private void dtLowerBodyTaperBottomWaistBigger(int rowsWorkEven, int totalRows,
                                                          int stsMiddleCols, ArrayList<Integer> stsDrops,
                                                          boolean[][] graphicArray, int rowsWaist) {
        // waist
        int shownSquares = rowsWaist;
        int colNum = 0;

        // Reverse stsDrops since we are going to invert the image
        Collections.reverse(stsDrops);
        int lastIndex = stsDrops.size() - 1;

        // Left side
        // Lower shaping area increases
        for (int i = 0; i < stsDrops.size(); i++) {
            if (stsDrops.get(i) != 0) {
                graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                if (colNum < (graphicArray.length - 1)) {
                    // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                    colNum++;
                }
            }
            if (i < lastIndex) {
                shownSquares = shownSquares + 2;
            }
        }

        // Middle section
        // Since we are starting off inverted (since waist is bigger), we now need to add the lower work even squares
        shownSquares = shownSquares + rowsWorkEven;

        for (int i = 0; i < stsMiddleCols; i++) {
            graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
            if (colNum < (graphicArray.length - 1)) {
                // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                colNum++;
            }
        }

        // Since we are starting off inverted (since waist is bigger), we now need to drop the lower work even squares
        shownSquares = shownSquares - rowsWorkEven;

        // Add one to offset the row numbers
        shownSquares++;

        // Right section
        // First reverse the stitch drops
        Collections.reverse(stsDrops);
        // Lower shaping area increases
        for (int j = 0; j < stsDrops.size(); j++) {
            if (stsDrops.get(j) != 0) {
                graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                if (colNum < (graphicArray.length - 1)) {
                    // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                    colNum++;
                }
            }
            if (j < lastIndex) {
                shownSquares = shownSquares - 2;
            }
        }

        // Invert the array about the horizontal axis (put the bottom to the top and vice versa)
        for(int k = 0; k < graphicArray.length; k++) {
            for (int m = 0; m < graphicArray[k].length / 2; m++) {
                boolean temp = graphicArray[k][m];
                graphicArray[k][m] = graphicArray[k][graphicArray[k].length - m - 1];
                graphicArray[k][graphicArray[k].length - m - 1] = temp;
            }
        }
    }

    private boolean[][] dtRemoveBlankRows(boolean[][] graphicArray) {
        boolean removeRow;
        ArrayList<Integer> rowsToKeep = new ArrayList<>();
        for (int i = 0; i < graphicArray[0].length; i++) {
            // Look at each row (i in this case represents the row)
            removeRow = true;
            for (int j = 0; j < graphicArray.length; j++) {
                // j in this case represents the column
                if (graphicArray[j][i]) {
                    removeRow = false;
                }
            }
            if (!removeRow) {
                // keep this row
                rowsToKeep.add(i);
            }
        }

        boolean[][] trimmedGraphicArray = new boolean[graphicArray.length][rowsToKeep.size()];
        for (int p = 0; p < graphicArray.length; p++) {
            for (int q = 0; q < rowsToKeep.size(); q++) {
                trimmedGraphicArray[p][q] = graphicArray[p][rowsToKeep.get(q)];
            }
        }

        // Make sure graphics are centered horizontally
        boolean[][] trimmedAndCenteredGraphicArray = dtCenterHorizontally(trimmedGraphicArray);

        return trimmedAndCenteredGraphicArray;
    }

    private boolean[][] dtCenterHorizontally(boolean[][] graphicArray) {
        boolean emptyCol;
        int emptyColCount = 0;
        boolean[][] shiftedGraphicArray;

        // Count the number of columns that have every row equal to false
        for (int i = 0; i < graphicArray.length; i++) {
            emptyCol = true;
            for (int j = 0; j < graphicArray[0].length; j++) {
                if (graphicArray[i][j]) {
                    emptyCol = false;
                }
            }
            if (emptyCol) {
                emptyColCount++;
            }
        }

        // Divide the [false columns count] by two using integer math
        int leadingColCount = emptyColCount / 2;

        // Insert half of the false columns at the front of the columns, and remove this many from the end
        int newColNum;
        int totalCols = graphicArray.length;
        if (leadingColCount > 0) {
            // Make an array that we use for copying
            shiftedGraphicArray = new boolean[graphicArray.length][graphicArray[0].length];
            for (int k = 0; k < totalCols; k++) {
                newColNum = k + leadingColCount;
                if (newColNum > (totalCols - 1)) {
                    newColNum = newColNum - totalCols;
                }
                shiftedGraphicArray[newColNum] = graphicArray[k];
                //graphicArray[newColNum] = graphicArray[k];
            }
            // graphicArray = shiftedGraphicArray;
        } else {
            shiftedGraphicArray = graphicArray;
        }
        return shiftedGraphicArray;
    }

    private int roundDownToNearestOdd(double numToRound) {
        int roundedNum = (int) numToRound;
        if (roundedNum % 2 == 0) {
            roundedNum = roundedNum - 1;
        }
        return roundedNum;
    }

    private int roundUpToNearestOdd(double numToRound) {
        int roundedNum = (int) numToRound + 1;
        if (roundedNum % 2 == 0) {
            roundedNum = roundedNum + 1;
        }
        return roundedNum;
    }

    private int roundDownToNearestEven(double numToRound) {
        int roundedNum = (int) numToRound;
        if (roundedNum % 2 == 1) {
            roundedNum = roundedNum - 1;
        }
        return roundedNum;
    }

    private int roundUpToNearestEven(double numToRound) {
        int roundedNum = (int) numToRound + 1;
        if (roundedNum % 2 == 1) {
            roundedNum = roundedNum + 1;
        }
        return roundedNum;
    }

    @Override
    public void addStitchColumnCountTextviews(boolean[][] graphicArray, Context context, int sqSizeInPixels,
                                             RelativeLayout relativeLayout) {
        boolean emptyCol;
        int startCol = 0;
        int endCol = 0;

        // Find the start and end of the gap
        for (int i = 0; i < graphicArray.length; i++) {
            emptyCol = true;
            for (int j = 0; j < graphicArray[0].length; j++) {
                // Loop through every row in the column, and if we hit a true then set emptyCol to false and break out
                if (graphicArray[i][j] == true) {
                    emptyCol = false;
                    break;
                }
            }
            if (emptyCol) {
                if (startCol == 0) {
                    startCol = i;
                    endCol = i;
                } else {
                    if (i > endCol) {
                        endCol = i;
                    }
                }
            }
        }

        // Add shelf textviews with the width of the missing rows
        // At the top
        addShelfTextViewMiddleCols(context, relativeLayout, sqSizeInPixels, startCol, endCol - startCol + 1,
                5, graphicArray[0].length, "- -" + dt_top_cols + "- -");
        // In the middle
        //addShelfTextViewMiddleCols(context, relativeLayout, sqSizeInPixels, startCol, endCol - startCol + 1,
        //        graphicArray[0].length / 2 - 1, graphicArray[0].length, "- - -");
        addShelfTextViewMiddleCols(context, relativeLayout, sqSizeInPixels, startCol, endCol - startCol + 1,
                graphicArray[0].length / 2, graphicArray[0].length, "- -" + dt_top_cols + "- -");
        // At the bottom
        addShelfTextViewMiddleCols(context, relativeLayout, sqSizeInPixels, startCol, endCol - startCol + 1,
                graphicArray[0].length - 5, graphicArray[0].length, "- -" + dt_top_cols + "- -");
    }

    private ArrayList<Integer> shapingFormulaDoubleTaper(int divisor, int dividend, boolean spread) {
        /*
         * @param   divisor     The divisor represents the stitches to drop/add
         * @param   dividend    The dividend represents the number of rows to drop/add over
         * @return              An array with the sts to drop per row
         */

        ArrayList<Integer> stsList = new ArrayList<>();

        if (divisor != 0) {
            // The quotient is the number of stitches in the first decrease (or increase) interval
            int quotient = Math.abs(dividend) / Math.abs(divisor);
            // The remainder is the number of stitches in the second decrease (or increase) interval
            int remainder = Math.abs(dividend) % Math.abs(divisor);

            int expandedRemainder = Math.abs(divisor) - remainder;
            int expandedQuotient = quotient + 1;

            /*
             * Add/drop one stitch every <quotient> rows <expanded remainder> times,
             * then add/drop one stitch every <expanded quotient> rows <remainder> times
             */

            for (int i = 0; i < expandedRemainder; i++) {
                for (int j = 0; j < (quotient - 1); j++) {
                    stsList.add(0);
                }
                stsList.add(1);
            }

            for (int k = 0; k < remainder; k++) {
                for (int m = 0; m < (expandedQuotient - 1); m++) {
                    stsList.add(0);
                }
                stsList.add(1);
            }
        }

        // Evenly spread list
        if (spread && (stsList.size() > 0)) {
            spreadSts(stsList);
        }

        return stsList;
    }

    private void spreadSts(ArrayList<Integer> stsList) {
        boolean oldWay = false;
        if (oldWay) {
            // Get the distinct values in the stsList
            boolean abortReorder = false;
            Set<Integer> uniqueStsSet = new HashSet<Integer>(stsList);
            ArrayList<Integer> uniqueStsList = new ArrayList<Integer>(uniqueStsSet);
            Collections.sort(uniqueStsList);
            if (uniqueStsList.get(0) == 0 && uniqueStsList.get(1) == 1 && uniqueStsList.size() == 2) {
                // We only apply this method if we only have 0's and 1's (it is a use case that will cover
                // most scenarios, and all of the other scenarios are not worth the complexity
                // First, figure out the count of 0's and 1's
                int numZero = Collections.frequency(stsList, 0);
                int numOne = Collections.frequency(stsList, 1);
                // Then get the integer half (so rounded down)
                int halfNumZero = numZero / 2;
                int halfNumOne = numOne / 2;
                // Make sure we don't ever divide by 0
                if (halfNumZero == 0 || halfNumOne == 0) {
                    halfNumZero = Math.max(halfNumZero, 1);
                    halfNumOne = Math.max(halfNumOne, 1);
                    abortReorder = true;
                }
                // middleItem is the middle object if we need it.  For now we set it to -1 to make sure
                // it is no used if the conditions are not met
                int middleItem = -1;
                boolean oddSize = stsList.size() % 2 == 1;
                if (oddSize && numZero % 2 == 1) {
                    // If stsList size is odd, and the number of 0's is odd, then the middle item is zero
                    middleItem = 0;
                } else if (oddSize && numOne % 2 == 1) {
                    // If stsList size is odd, and the number of 1's is odd, then the middle item is one
                    middleItem = 1;
                }

                // Figure out the left half
                ArrayList<Integer> orderedStsList = new ArrayList<Integer>();
                int midpointOfHalf = ((halfNumZero + halfNumOne) / 2);
                int itemsInLeftHalf = halfNumZero + halfNumOne;
                if (halfNumZero == 1) {
                    // Put a zero right in the middle of the left half
                    for (int i = 0; i < (itemsInLeftHalf); i++) {
                        if (i == midpointOfHalf) {
                            orderedStsList.add(0);
                            halfNumZero--;
                        } else {
                            orderedStsList.add(1);
                            halfNumOne--;
                        }
                    }
                } else if (halfNumOne == 1) {
                    // Put a one right in the middle of the left half
                    for (int i = 0; i < (itemsInLeftHalf); i++) {
                        if (i == midpointOfHalf) {
                            orderedStsList.add(1);
                            halfNumOne--;
                        } else {
                            orderedStsList.add(0);
                            halfNumZero--;
                        }
                    }
                } else {
                    // Safety markers
                    int safetyCounter = 25;
                    int ratio;
                    int leftSize = stsList.size() / 2;
                    if (halfNumZero >= halfNumOne) {
                        orderedStsList.add(0);
                        halfNumZero--;
                        ratio = halfNumZero / halfNumOne;
                        while (orderedStsList.size() < leftSize && safetyCounter > 0) {
                            if (halfNumOne > 0) {
                                orderedStsList.add(1);
                                halfNumOne--;
                            }
                            for (int j = 0; j < ratio; j++) {
                                if (halfNumZero > 0) {
                                    orderedStsList.add(0);
                                    halfNumZero--;
                                }
                            }
                            safetyCounter--;
                            if (safetyCounter == 1) {
                                abortReorder = true;
                            }
                        }
                    } else {
                        orderedStsList.add(1);
                        halfNumOne--;
                        ratio = halfNumOne / halfNumZero;
                        while (orderedStsList.size() < leftSize && safetyCounter > 0) {
                            if (halfNumZero > 0) {
                                orderedStsList.add(0);
                                halfNumZero--;
                            }
                            for (int j = 0; j < ratio; j++) {
                                if (halfNumOne > 0) {
                                    orderedStsList.add(1);
                                    halfNumOne--;
                                }
                            }
                            safetyCounter--;
                            if (safetyCounter == 1) {
                                abortReorder = true;
                            }
                        }
                    }
                }

                if (!abortReorder) {
                    // Now create updated list
                    stsList.clear();
                    // Left
                    stsList.addAll(orderedStsList);
                    // Middle, if any
                    if (oddSize && middleItem != -1) {
                        orderedStsList.add(middleItem);
                    }
                    // Right
                    Collections.reverse(orderedStsList);
                    stsList.addAll(orderedStsList);
                }
            }
        } else {
            // Add up the sum of all elements
            int sumOfAllElements = 0;
            for (int i = 0; i < stsList.size(); i++) {
                sumOfAllElements += stsList.get(i);
            }

            // If sumOfAllElements is odd, subtract 1 and put it right in the middle (or close to it if arraylist size is even)
            boolean isArrayListSizeEven = (stsList.size() % 2) == 0;
            boolean isSumOfAllElementsEven = (sumOfAllElements % 2 ) == 0;
            if (!isSumOfAllElementsEven) {
                sumOfAllElements--;
            }

            // sumOfAllElements is now even, so divide by two, and then take that number divided by the number of spots is half of the arraylist
            int stsToSpread = sumOfAllElements / 2;
            int sizeOfHalfOfArrayList = stsList.size() / 2;
            double fractionPerSpot = (double) stsToSpread / (double) sizeOfHalfOfArrayList;

            // Make a remainder object, and add the fraction from directly above to it for each iteration
            double partialSts = 0d;

            // If the remainder object is <1, add a zero to the arraylist, else add a 1 and then subtract 1 from the remainder object
            ArrayList<Integer> stsListPartial = new ArrayList<>();
            if (isSumOfAllElementsEven && isArrayListSizeEven) {
                for (int i = 0; i < sizeOfHalfOfArrayList; i++) {
                    partialSts += fractionPerSpot;
                    if (partialSts >= 0.99) {
                        stsListPartial.add(1);
                        partialSts -= 1.0;
                    } else {
                        stsListPartial.add(0);
                    }
                }
                stsList.clear();
                // Add the first half
                stsList.addAll(stsListPartial);
                // Flip the partial arraylist
                Collections.reverse(stsListPartial);
                // Add the second half
                stsList.addAll(stsListPartial);
            } else if (!isSumOfAllElementsEven && isArrayListSizeEven) {
                fractionPerSpot = (double) stsToSpread / (double) (sizeOfHalfOfArrayList - 1);
                for (int i = 0; i < (sizeOfHalfOfArrayList - 1); i++) {
                    partialSts += fractionPerSpot;
                    if (partialSts >= 0.99) {
                        stsListPartial.add(1);
                        partialSts -= 1.0;
                    } else {
                        stsListPartial.add(0);
                    }
                }
                stsList.clear();
                // Add the first half
                stsList.addAll(stsListPartial);
                // Add in the middle two items
                stsList.add(1);
                stsList.add(0);
                // Flip the partial arraylist
                Collections.reverse(stsListPartial);
                // Add the second half
                stsList.addAll(stsListPartial);
            } else if (!isSumOfAllElementsEven && !isArrayListSizeEven) {
                fractionPerSpot = (double) stsToSpread / (double) sizeOfHalfOfArrayList;
                for (int i = 0; i < sizeOfHalfOfArrayList; i++) {
                    partialSts += fractionPerSpot;
                    if (partialSts >= 0.99) {
                        stsListPartial.add(1);
                        partialSts -= 1.0;
                    } else {
                        stsListPartial.add(0);
                    }
                }
                stsList.clear();
                // Add the first half
                stsList.addAll(stsListPartial);
                // Add in the middle 1
                stsList.add(1);
                // Flip the partial arraylist
                Collections.reverse(stsListPartial);
                // Add the second half
                stsList.addAll(stsListPartial);
            }  else if (isSumOfAllElementsEven && !isArrayListSizeEven) {
                fractionPerSpot = (double) stsToSpread / (double) sizeOfHalfOfArrayList;
                for (int i = 0; i < sizeOfHalfOfArrayList; i++) {
                    partialSts += fractionPerSpot;
                    if (partialSts >= 0.99) {
                        stsListPartial.add(1);
                        partialSts -= 1.0;
                    } else {
                        stsListPartial.add(0);
                    }
                }
                stsList.clear();
                // Add the first half
                stsList.addAll(stsListPartial);
                // Add in the middle zero
                stsList.add(0);
                // Flip the partial arraylist
                Collections.reverse(stsListPartial);
                // Add the second half
                stsList.addAll(stsListPartial);
            }
        }
    }

    @Override
    public TextView addColoredSquare(boolean[][] graphicArray, int col, int row, Context context,
                                     int sqSizeInPixels, int invertedRowNum, int leftMargin,
                                     int topMargin, RelativeLayout relativeLayout, int centerColumnOffset) {
        TextView tv = null;

        if (graphicArray[col][row]) {
            String squareLabel = "";

            // Check left side
            if (col > (graphicArray.length / 2)) {
                // We are past the middle, so we want the left edge to be blank (0)
                squareLabel += "0";
            } else if ((col - 1) < 0 || !graphicArray[col - 1][row]) {
                // left edge is red
                squareLabel += "r";
            } else if (graphicArray[col - 1][row]) {
                // left edge is 0 (nothing, i.e. blank)
                squareLabel += "0";
            }

            // Check top side
            if ((row - 1) < 0) {
                // top edge is blank (0)
                squareLabel += "0";
            } else if (!graphicArray[col][row - 1]) {
                // top edge is red
                squareLabel += "r";
            } else if (graphicArray[col][row - 1]) {
                // top edge is black
                squareLabel += "b";
            }

            // Check right side
            if ((col + 1) == leftSideFinalColumn) {
                // right side should be blank
                squareLabel += "0";
            } else if ((col + 1) > (graphicArray.length - 1) || !graphicArray[col + 1][row]) {
                // right edge is red
                squareLabel += "r";
            } else if (graphicArray[col + 1][row]) {
                // right edge is black
                squareLabel += "b";
            }

            // Check if we need a red bottom
            if ((row + 1) == graphicArray[0].length) {
                // If we are at the bottom of the graphic we also want a red bottom
                squareLabel += "r";
            } else if ((row < graphicArray[0].length) && graphicArray[col][row] && !graphicArray[col][row + 1]) {
                // We need a red bottom
                squareLabel += "r";
            }

            // Use (col + 1) here since col starts at 0 and we want to consider the first column as 1
            if (((invertedRowNum + 1) % 10 == 0 && ((col + 1) - centerColumnOffset) % 10 == 0)
                    && (squareLabel.equals("rbb") || squareLabel.equals("0bb") || squareLabel.equals("rbbr"))) {
                // We need the top of this row to be thick, and the right side to be thick
                squareLabel += "_tb";
            } else if ((invertedRowNum + 1) % 10 == 0 && (squareLabel.equals("rbr") || squareLabel.equals("rbb")
                    || squareLabel.equals("0br") || squareLabel.equals("0bb") || squareLabel.equals("0brr")
                    || squareLabel.equals("rbbr") || squareLabel.equals("0b0"))) {
                // We need the top of this row to be thick
                squareLabel += "_tt";
            } else if (((col + 1) - centerColumnOffset) % 10 == 0 && (squareLabel.equals("rrb") || squareLabel.equals("rbb")
                    || squareLabel.equals("0rb") || squareLabel.equals("0bb") || squareLabel.equals("00b")
                    || squareLabel.equals("0bbr") || squareLabel.equals("rbbr"))) {
                // We need the right side to be thick
                squareLabel += "_tr";
            }

            switch (squareLabel) {
                case "000":
                    tv = addSquare(context, square_000, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0b0":
                    tv = addSquare(context, square_0b0, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0b0_tt":
                    tv = addSquare(context, square_0b0_tt, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0b0r":
                    tv = addSquare(context, square_0b0r, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0bb":
                    tv = addSquare(context, square_0bb, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0bbr":
                    tv = addSquare(context, square_0bbr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0bbr_tr":
                    tv = addSquare(context, square_0bbr_tr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0br":
                    tv = addSquare(context, square_0br, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0brr":
                    tv = addSquare(context, square_0brr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0brr_tt":
                    tv = addSquare(context, square_0brr_tt, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0rb":
                    tv = addSquare(context, square_0rb, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0rr":
                    tv = addSquare(context, square_0rr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rbb":
                    tv = addSquare(context, square_rbb, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rbr":
                    tv = addSquare(context, square_rbr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rrb":
                    tv = addSquare(context, square_rrb, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rrr":
                    tv = addSquare(context, square_rrr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "00b":
                    tv = addSquare(context, square_00b, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "00b_tr":
                    tv = addSquare(context, square_00b_tr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "00r":
                    tv = addSquare(context, square_00r, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "r0b":
                    tv = addSquare(context, square_r0b, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rbbr":
                    tv = addSquare(context, square_rbbr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rbbr_tb":
                    tv = addSquare(context, square_rbbr_tb, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rbbr_tr":
                    tv = addSquare(context, square_rbbr_tr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rbbr_tt":
                    tv = addSquare(context, square_rbbr_tt, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rbb_tb":
                    tv = addSquare(context, square_rbb_tb, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0bb_tb":
                    tv = addSquare(context, square_0bb_tb, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rbr_tt":
                    tv = addSquare(context, square_rbr_tt, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rbb_tt":
                    tv = addSquare(context, square_rbb_tt, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0br_tt":
                    tv = addSquare(context, square_0br_tt, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0bb_tt":
                    tv = addSquare(context, square_0bb_tt, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rrb_tr":
                    tv = addSquare(context, square_rrb_tr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "rbb_tr":
                    tv = addSquare(context, square_rbb_tr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0rb_tr":
                    tv = addSquare(context, square_0rb_tr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0bb_tr":
                    tv = addSquare(context, square_0bb_tr, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                default:
                    // set the default case to 0bb so we can see it
                    Log.d("squareLabel", squareLabel);
                    tv = addSquare(context, square_000, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
            }
        }
        return tv;
    }

    @Override
    public void setRowStartOffset(boolean[][] graphicArray) {
        this.rowStartOffset = 1;
    }

    public void addShelfTextViewMiddleCols(Context context, RelativeLayout relativeLayout, int sqSizeInPixels, int leftSquareCount,
                                 int squaresWide, int rowOfShelf, int totalRows, String tvText) {
        int leftMargin = leftSquareCount * sqSizeInPixels;
        int topMargin;
        if (rowOfShelf > 1) {
            topMargin = (rowOfShelf - 2) * sqSizeInPixels;
        } else if (rowOfShelf > 0) {
            topMargin = (rowOfShelf - 1) * sqSizeInPixels;
        } else {
            topMargin = rowOfShelf * sqSizeInPixels;
        }
        int bottomMargin = (totalRows - rowOfShelf) * sqSizeInPixels;
        TextView textView = new TextView(context);
        RelativeLayout.LayoutParams tvparams = new RelativeLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        tvparams.setMargins(leftMargin, topMargin, 0, bottomMargin);
        tvparams.width = squaresWide * sqSizeInPixels;
        textView.setLayoutParams(tvparams);
        textView.setTextSize(18);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setGravity(Gravity.CENTER);
        textView.setPadding(5, 0, 5, 0);
        textView.setTypeface(textView.getTypeface(), Typeface.BOLD_ITALIC);
        textView.setLines(1);
        textView.setText(tvText);

        relativeLayout.addView(textView);
    }
}
