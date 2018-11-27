package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Collections;

public class SingleTaperLowerBody extends SweaterOutline {
    private boolean[][] stLowerBodyGraphicArray;
    private int dt_top_cols;
    private boolean stsEven;
    private boolean cropped;
    private final int numBlankCols = 4;
    private int leftSideFinalColumn; // This is the left inside edge of middle of the double taper graphic

    public SingleTaperLowerBody(Project project, int sqSizeInPixels, Context context, View rootView) {
        stsEven = isStitchCountEvenBody(project);
        stLowerBodyGraphicArray = stLowerBodyArray(project);

        if (stLowerBodyGraphicArray.length % 2 == 0) {
            leftSideFinalColumn = (stLowerBodyGraphicArray.length / 2) - (numBlankCols / 2);
        } else {
            leftSideFinalColumn = (stLowerBodyGraphicArray.length / 2) - ((numBlankCols / 2) - 1);
        }

        createGraphic(stLowerBodyGraphicArray, sqSizeInPixels, context, rootView);
        //outputGraphicToLogcat(dtLowerBodyGraphicArray[0].length, dtLowerBodyGraphicArray.length, dtLowerBodyGraphicArray);
    }

    private boolean[][] stLowerBodyArray(Project project) {
        // This will help us with the graphic for the Double Taper lower body (the "hourglass" shape)
        // Swatch
        double rpi = project.getSwRowsPerInch();
        double spi = project.getSwStsPerInch();
        int selvSts = project.getSwSelvedgeSts();

        // Horizontal measurements
        double measBustTotal = project.getBodyChestBust() + project.getBodyChestBustEase();
        double measHipsTotal = project.getBodyHips() + project.getBodyHipsEase();

        // Vertical measurements
        // Per Shirley's email on 2/12/18, use 2.5 inches for this measurement
        double measBustWorkEven = 2.5;
        // Per Craftsy class, work even for 3 inches from the bottom, then start decreasing
        // On 10/18/18 Shirley requested that we have the user pick this value (limited to
        // between 1” and 36”).
        double measHipWorkEven = project.getBodyHipHeight();
        // For some of our calcs we still need the 3" measurement, for example when the hip
        // height is greater than 3" for when we are making a dress
        double measLowerWorkEvenForCalcs;
        if (measHipWorkEven > 3.0) {
            measLowerWorkEvenForCalcs = 3.0;
        } else {
            measLowerWorkEvenForCalcs = measHipWorkEven;
        }

        cropped = project.getCropType().equals("Crop");
        // If we have a crop top, the lower work even doesn't exist so set it to zero
        if (cropped) {
            measHipWorkEven = 0.0;
            measLowerWorkEvenForCalcs = 0.0;
        }

        // Per Shirley's email on 2/12/18, this is waist to bust measurement
        double measWaistToBust = project.getBodyLenWaistToUnderarm() + project.getBodyLenWaistToUnderarmEase();
        double measWaistToHip = project.getBodyLenWaistToHip();
        // Make sure hip to waist measurement is at least 1.5 inches
        if (measWaistToHip < 1.5) {
            measWaistToHip = 1.5;
        }

        double measShapingArea = measWaistToBust + measWaistToHip - measBustWorkEven - measHipWorkEven;

        // Add a default value if measShapingArea is negative so we avoid a crash
        if (measShapingArea < 0.0) {
            measShapingArea = 1.0;
        }

        // Calculate stitches across each major measurement
        int stsBust;
        int stsHips;
        if (project.getStsCountAutoManual() == 0) {
            // Auto, so round to even or odd based on what the front and back neck are doing
            if (stsEven) {
                // We are even, so make the rest even
                stsBust = (int) roundToNearestEven(((measBustTotal / 2.0) * spi) + selvSts);
                stsHips = (int) roundToNearestEven(((measHipsTotal / 2.0) * spi) + selvSts);
            } else {
                // We are odd, so make the rest odd
                stsBust = (int) roundToNearestOdd(((measBustTotal / 2.0) * spi) + selvSts);
                stsHips = (int) roundToNearestOdd(((measHipsTotal / 2.0) * spi) + selvSts);
            }
        } else {
            // Manual
            if (isStitchCountEvenBody(project)) {
                // Make sure sts counts are even
                stsBust = (int) roundToNearestEven(((measBustTotal / 2.0) * spi) + selvSts);
                stsHips = (int) roundToNearestEven(((measHipsTotal / 2.0) * spi) + selvSts);
            } else {
                // Make sure sts counts are odd
                stsBust = (int) roundToNearestOdd(((measBustTotal / 2.0) * spi) + selvSts);
                stsHips = (int) roundToNearestOdd(((measHipsTotal / 2.0) * spi) + selvSts);
            }
        }

        // Figure out widest stitch count
        int totalCols = stsHips;
        if (stsBust > totalCols) {
            totalCols = stsBust;
        }

        // And also figure out our narrowest columns
        int narrowestCols = stsHips;
        if (stsBust < narrowestCols) {
            narrowestCols = stsBust;
        }

        // Figure out the total rows
        double hipToUnderarm = measWaistToHip + measWaistToBust;
        int totalRows = (int) roundToNearestEven(rpi * hipToUnderarm);

        // Calculate rows between the major measurements
        // Rounding up or down here is according to pg 108 of Knitwear Design Workshop
        // 9/18/18 - Changed this to be just round to the nearest even instead of the round up/down to the nearest even as per pg 108
        int rowsBustWorkEven = (int) roundToNearestEven(rpi * measBustWorkEven);
        int rowsHipWorkEven;
        int rowsLowerWorkEvenForCalcs;
        if (cropped) {
            // We need to add one (or two?) rows to the bottom (as the work even) or it will seem
            // like the first stitch drop disappeared
            rowsHipWorkEven = 2;
        } else {
            rowsHipWorkEven = (int) roundToNearestEven(rpi * measHipWorkEven);
            rowsLowerWorkEvenForCalcs = (int) roundToNearestEven(rpi * measLowerWorkEvenForCalcs);
        }
        // Whatever is left over goes into the shaping area
        //int rowsShapingArea = (int) roundToNearestEven(rpi * measShapingArea);
        int rowsShapingArea = totalRows - rowsBustWorkEven - rowsHipWorkEven;

        // Figure out stitch drop input values for lower shaping area
        int totalStsDroppedPerSide = (Math.abs(stsHips - stsBust) / 2);

        // Figure out the stitch drop order
        ArrayList<Integer> stShapingStsDrops = stitchDropOrderSingleTaper(rowsShapingArea, totalStsDroppedPerSide);

        // The graphic array
        stLowerBodyGraphicArray = new boolean[totalCols][totalRows];

        // Shaping Area
        if (stsBust < stsHips) {
            // This is a reverse single taper, where the hip measurement is wider than the bust
            stTaper(rowsHipWorkEven, rowsBustWorkEven, totalRows, stsBust, stShapingStsDrops,
                    stLowerBodyGraphicArray, false);
        } else if (stsBust > stsHips) {
            // This is a regular single taper
            stTaper(rowsBustWorkEven, rowsHipWorkEven, totalRows, stsHips, stShapingStsDrops,
                    stLowerBodyGraphicArray, true);
        } else {
            // No increase or decrease, just straight up
            stNoTaper(stLowerBodyGraphicArray, stsBust, totalRows);
        }

        // Remove the 'extra' middle columns
        int colsToRemove = narrowestCols - 6;
        boolean[][] dtSmallerBodyGraphicArray;
        dtSmallerBodyGraphicArray = dtRemoveMiddleCols(stLowerBodyGraphicArray, colsToRemove);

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

    public ArrayList<Integer> stitchDropOrderSingleTaper(int rowsToDropOver, int stsToDrop) {
        ArrayList<Integer> stitchDrops = new ArrayList<>();

        // We can only drop sts every two rows
        int totalDropsPerSide = rowsToDropOver / 2;

        // This is the linear sts per drop
        double slope = (double) stsToDrop / (double) totalDropsPerSide;

        double stsHolder = 0;
        for (int i = 0; i < totalDropsPerSide; i++) {
            if (i == (totalDropsPerSide - 1)) {
                // Figure out how many stitches are in the drops array so far
                int sumOfStitchDrops = 0;
                for (int sts : stitchDrops) {
                    sumOfStitchDrops += sts;
                }
                // Add the remaining sts in the last drop
                int finalSts = Math.max(0, stsToDrop - sumOfStitchDrops);
                stitchDrops.add(finalSts);
            } else {
                stsHolder += slope;
                if (stsHolder >= 1.0) {
                    stitchDrops.add((int) stsHolder);
                    stsHolder -= (int) stsHolder;
                } else {
                    stitchDrops.add(0);
                }
            }
        }

        // Distribute zeros, half on front and half on back
        int initialZeroCount = 0;
        for (int i = 0; i < stitchDrops.size(); i++) {
            if (stitchDrops.get(i) == 0) {
                initialZeroCount++;
            } else {
                break;
            }
        }
        for (int j = 0; j < (initialZeroCount / 2); j++) {
            stitchDrops.remove(0);
            stitchDrops.add(0);
        }

        return stitchDrops;
    }

    private void stTaper(int rowsLowerWorkEven, int rowsUpperWorkEven, int totalRows, int stsMiddleCols,
                         ArrayList<Integer> stsDrops, boolean[][] graphicArray, boolean flip) {
        // Lower work even and lower shaping area
        int shownSquares = rowsLowerWorkEven;
        int colNum = 0;
        int lastIndex = stsDrops.size();

        if (flip) {
            Collections.reverse(stsDrops);
        }

        // Left side
        // Lower shaping area increases
        for (int i = 0; i < stsDrops.size(); i++) {
            for (int j = 0; j < stsDrops.get(i); j++) {
                graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                if (colNum < (graphicArray.length - 1)) {
                    // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                    colNum++;
                }
            }
            if (i < lastIndex) {
                // Each drop happens over 2 rows
                shownSquares = shownSquares + 2;
            }
        }

        // Middle section
        // Since we are including the waist rows add them here
        shownSquares = shownSquares + rowsUpperWorkEven;

        for (int i = 0; i < stsMiddleCols; i++) {
            graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
            if (colNum < (graphicArray.length - 1)) {
                // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                colNum++;
            }
        }

        // Remove the upper work even rows
        shownSquares = shownSquares - rowsUpperWorkEven;

        // Right section
        // First reverse the stitch drops
        Collections.reverse(stsDrops);
        // Lower shaping area increases
        for (int i = 0; i < stsDrops.size(); i++) {
            if (i < lastIndex) {
                shownSquares = shownSquares - 2;
            }
            for (int j = 0; j < stsDrops.get(i); j++) {
                graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                if (colNum < (graphicArray.length - 1)) {
                    // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                    colNum++;
                }
            }
        }

        if (flip) {
            flipGraphic(graphicArray);
        }
    }

    private void stNoTaper(boolean[][] graphicArray, int stsWidth, int totalRows) {
        int colNum = 0;
        for (int i = 0; i < stsWidth; i++) {
            graphicArrayColumn(graphicArray, colNum, 0, totalRows);
            if (colNum < (graphicArray.length - 1)) {
                // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                colNum++;
            }
        }
    }

    private void flipGraphic(boolean[][] graphicArray) {
        int totalCols = graphicArray.length;
        int totalRows = graphicArray[0].length;
        boolean[][] tempGraphicArray = graphicArray;

        // Make a fresh array
        stLowerBodyGraphicArray = new boolean[totalCols][totalRows];

        for (int i = 0; i < totalRows; i++) {
            for (int j = 0; j < totalCols; j++) {
                stLowerBodyGraphicArray[j][i] = tempGraphicArray[j][totalRows - 1 - i];
            }
        }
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
