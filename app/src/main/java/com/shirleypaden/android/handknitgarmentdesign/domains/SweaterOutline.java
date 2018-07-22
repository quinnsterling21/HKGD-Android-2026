package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.shirleypaden.android.handknitgarmentdesign.R;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Created by johnkennedy on 3/2/17.
 */

public class SweaterOutline extends AppCompatActivity {
    private static final String TAG = "SweaterOutline.java";

    private static boolean frontNeckAndShouldersGraphicArray[][];
    private static boolean backNeckAndShouldersGraphicArray[][];
    private static int square_empty = R.drawable.square_empty;
    private static int square_rrr = R.drawable.square_rrr;
    private static int square_rbr = R.drawable.square_rbr;
    private static int square_rbr_tt = R.drawable.square_rbr_thick_top;
    private static int square_rrb = R.drawable.square_rrb;
    private static int square_rrb_tr = R.drawable.square_rrb_thick_right;
    private static int square_rbb = R.drawable.square_rbb;
    private static int square_rbb_tb = R.drawable.square_rbb_thick_both;
    private static int square_rbb_tr = R.drawable.square_rbb_thick_right;
    private static int square_rbb_tt = R.drawable.square_rbb_thick_top;
    private static int square_0rr = R.drawable.square_0rr;
    private static int square_0rb = R.drawable.square_0rb;
    private static int square_0rb_tr = R.drawable.square_0rb_thick_right;
    private static int square_0br = R.drawable.square_0br;
    private static int square_0br_tt = R.drawable.square_0br_thick_top;
    private static int square_0bb = R.drawable.square_0bb;
    private static int square_0bb_tb = R.drawable.square_0bb_thick_both;
    private static int square_0bb_tr = R.drawable.square_0bb_thick_right;
    private static int square_0bb_tt = R.drawable.square_0bb_thick_top;
    private static int dt_top_cols;

    private static TextView addColoredSquare(boolean[][] graphicArray, int col, int row, Context context,
                                         int sqSizeInPixels, int invertedRowNum, int leftMargin,
                                         int topMargin, RelativeLayout relativeLayout, int centerColumnOffset) {
        TextView tv = null;

        if (graphicArray[col][row]) {
            String squareLabel = "";

            // Check left side
            if ((col - 1) < 0 || !graphicArray[col - 1][row]) {
                // left edge is red
                squareLabel += "r";
            } else if (graphicArray[col - 1][row]) {
                // left edge is 0 (nothing, i.e. blank)
                squareLabel += "0";
            } else {
                // should never hit this
            }

            // Check top side
            if ((row - 1) < 0 || !graphicArray[col][row - 1]) {
                // top edge is red
                squareLabel += "r";
            } else if (graphicArray[col][row - 1]) {
                // top edge is black
                squareLabel += "b";
            } else {
                // should never hit this
                //Log.d("Problem", "We should never have hit this else statement.");
            }

            // Check right side
            if ((col + 1) > (graphicArray.length - 1) || !graphicArray[col + 1][row]) {
                // right edge is red
                squareLabel += "r";
            } else if (graphicArray[col + 1][row]) {
                // right edge is black
                squareLabel += "b";
            } else {
                // should never hit this
                //Log.d("Problem", "We should never have hit this else statement.");
            }

            // Use (col + 1) here since col starts at 0 and we want to consider the first column as 1
            if ((invertedRowNum % 10 == 0 && ((col + 1) - centerColumnOffset) % 10 == 0) && (squareLabel.equals("rbb") || squareLabel.equals("0bb"))) {
                // We need the top of this row to be thick, and the right side to be thick
                squareLabel += "_tb";
            } else if (invertedRowNum % 10 == 0 && (squareLabel.equals("rbr") || squareLabel.equals("rbb")
                    || squareLabel.equals("0br") || squareLabel.equals("0bb"))) {
                // We need the top of this row to be thick
                squareLabel += "_tt";
            } else if (((col + 1) - centerColumnOffset) % 10 == 0 && (squareLabel.equals("rrb") || squareLabel.equals("rbb")
                    || squareLabel.equals("0rb") || squareLabel.equals("0bb"))) {
                // We need the right side to be thick
                squareLabel += "_tr";
            }

            switch (squareLabel) {
                case "0bb":
                    tv = addSquare(context, square_0bb, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
                case "0br":
                    tv = addSquare(context, square_0br, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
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
                    tv = addSquare(context, square_0bb, invertedRowNum, col, graphicArray.length, leftMargin, topMargin, relativeLayout);
                    break;
            }
        }
        return tv;
    }

    private static TextView addSquare(Context context, int imgResource, int rowNum, int colNum, int totalCols,
                                  int leftMargin, int topMargin, RelativeLayout relativeLayout) {
        // Put the square defined by imgResource into the Relative Layout
        ImageView image = new ImageView(context);
        int viewId = image.generateViewId();
        image.setId(viewId);
        image.setBackgroundResource(imgResource);

        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(leftMargin, topMargin, 0, 0);
        image.setLayoutParams(params);

        relativeLayout.addView(image);

        // Now add the row number containing textview where appropriate
        /* NOTE:
         * Odd numbered row numbers are on the right side, and even row numbers are on the left side
         */
        // Flag to tell if we are on the left half of the graphic image or not
        boolean leftSide = totalCols / 2 > colNum;
        if ((imgResource == square_rbb || imgResource == square_rrb) && leftSide && rowNum % 2 == 0) {
            // We have a square that we want the number to align its left edge to (a left side row number to display)
            TextView textView = new TextView(context);
            RelativeLayout.LayoutParams tvparams = new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            tvparams.addRule(RelativeLayout.ALIGN_LEFT, viewId);
            tvparams.addRule(RelativeLayout.ALIGN_BOTTOM, viewId);
            tvparams.setMargins(10, 0, 10, 0);
            textView.setLayoutParams(tvparams);
            textView.setTextSize(12);
            textView.setPadding(10, 0, 10, 0);
            textView.setTypeface(textView.getTypeface(), Typeface.BOLD_ITALIC);
            textView.setBackground(context.getResources().getDrawable(R.drawable.img_row_num_circle));
            textView.setText(Integer.toString(rowNum));
            // We need to return this textview so we can add it at the end so it is on top.
            return textView;
        } else if ((imgResource == square_0br || imgResource == square_0rr) && !leftSide && rowNum % 2 == 1) {
            // We have a square that we want the number to align its right edge to (a right side row number)
            TextView textView = new TextView(context);
            RelativeLayout.LayoutParams tvparams = new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            tvparams.addRule(RelativeLayout.ALIGN_RIGHT, viewId);
            tvparams.addRule(RelativeLayout.ALIGN_BOTTOM, viewId);
            tvparams.setMargins(10, 0, 10, 0);
            textView.setLayoutParams(tvparams);
            textView.setTextSize(12);
            textView.setPadding(10, 0, 10, 0);
            textView.setTypeface(textView.getTypeface(), Typeface.BOLD_ITALIC);
            textView.setBackground(context.getResources().getDrawable(R.drawable.img_row_num_circle));
            textView.setText(Integer.toString(rowNum));
            // We need to return this textview so we can add it at the end so it is on top.
            return textView;
        }
        return null;
    }

    /*private static void addSquareOriginal(Context context, LinearLayout ll, int imgResource) {
        // Puts the square defined by imgResource into the LinearLayout ll
        ImageView image = new ImageView(context);
        image.setBackgroundResource(imgResource);
        ll.addView(image);
    }*/

    public static boolean[][] frontNeckAndShouldersArray(Project project) {
        // [#1 Shoulder Width] * [swatch stitches per inch]
        int totalStsWide = (int) ((project.getBodyShoulderWidth() +
                project.getBodyShoulderWidthEase()) * project.getSwStsPerInch());

        // DMC pg 25 states "use half for neck opening", so half of what is left for each shoulder
        int shoulderStsWide = totalStsWide / 4;

        /* Since we use integer arithmetic above, we need to figure out the remaining stitches by
           subtracting what we used in both shoulders, thus [shoulderStsWide * 2].
          */
        int neckStsWide = totalStsWide - (shoulderStsWide * 2);

        // ([#4 Raglan depth] - [#3 armhole depth]) * [swatch rows per inch]
        int shoulderRowsDropped = (int) (((project.getBodyRaglanDepth() +
                project.getBodyRaglanDepthEase()) -
                (project.getBodyArmholeDepth() + project.getBodyArmholeDepthEase())) *
                project.getSwRowsPerInch());
        if (shoulderRowsDropped < 0) {
            shoulderRowsDropped = 0;
        }

        // [#8 Neck depth] * [swatch rows per inch]
        int neckRowsDropped = (int) ((project.getBodyNeckDepth() +
                project.getBodyNeckDepthEase()) * project.getSwRowsPerInch());

        // helper to make graphic
        int totalGraphicRows;
        if (neckRowsDropped > shoulderRowsDropped) {
            totalGraphicRows = Math.max(0, neckRowsDropped) + 4 + 2;
        } else {
            totalGraphicRows = Math.max(0, shoulderRowsDropped) + 4 + 2;
        }

        // Create 2D array that contains the hidden and shown squares for the graphic
        frontNeckAndShouldersGraphicArray = new boolean[(shoulderStsWide * 2) + neckStsWide][totalGraphicRows];

        // Create the combined array of the 3 parts
        leftShoulderArray(shoulderRowsDropped, shoulderStsWide, totalGraphicRows, frontNeckAndShouldersGraphicArray);
        frontNeckArray(neckStsWide, neckRowsDropped, totalGraphicRows, shoulderStsWide);
        rightShoulderArray(shoulderRowsDropped, shoulderStsWide, totalGraphicRows, neckStsWide, frontNeckAndShouldersGraphicArray);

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

        largeLog("FrontNeckGraphicArray", testOutput.toString());

        return frontNeckAndShouldersGraphicArray;
    }

    private static void leftShoulderArray(int shoulderRowsDropped, int shoulderStsWide,
                                          int totalRows, boolean[][] array) {
        int hiddenSquares = 2 + Math.max(0, (shoulderRowsDropped - 2));
        int colCounter = 0;
        ArrayList<Integer> stitchDrops = figureOutLinearStitchDropOrder(shoulderStsWide, shoulderRowsDropped);
        for (int stitchDropItem: stitchDrops) {
            for (int i = 0; i < stitchDropItem; i++) {
                graphicArrayColumn(array, colCounter, hiddenSquares, totalRows);
                colCounter++;
            }
            hiddenSquares = Math.max(0, (hiddenSquares - 2));
        }
    }

    private static void frontNeckArray(int neckStsWide, int neckDepthRows, int totalRows, int shoulderStsWide) {
        int hiddenSquares;
        int leftRightThirds = (int) Math.floor(neckStsWide / 3.0);
        int middleThird = neckStsWide - (2 * leftRightThirds);

        ArrayList<Integer> stitchDrops = figureOutStitchDropOrderFrontNeck(leftRightThirds, neckDepthRows);

        // Left third of neck section
        // Set initial hidden squares to show. Subtract 4 to allow for 4 squares at bottom.
        hiddenSquares = totalRows - (stitchDrops.size() * 2) - 4;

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

    private static void rightShoulderArray(int shoulderRowsDropped, int shoulderStsWide,
                                           int totalRows, int neckStsWide, boolean[][] array) {
        // 0 + 2
        int hiddenSquares = 2;
        int colCounter = 0;
        boolean firstDropDone = false;

        ArrayList<Integer> stitchDrops = figureOutLinearStitchDropOrder(shoulderStsWide, shoulderRowsDropped);
        Collections.reverse(stitchDrops);

        for (int stitchDropItem: stitchDrops) {
            for (int i = 0; i < stitchDropItem; i++) {
                graphicArrayColumn(array, shoulderStsWide + neckStsWide + colCounter, hiddenSquares, totalRows);
                colCounter++;
            }
            if (firstDropDone) {
                hiddenSquares = hiddenSquares + 2;
            } else {
                hiddenSquares = hiddenSquares + 3;
                firstDropDone = true;
            }
        }
    }

    private static void backNeckArray(int neckStsWide, int neckDepthRows, int totalRows, int shoulderStsWide) {
        int hiddenSquares;
        int leftRightQuarters = (int) Math.floor(neckStsWide / 4.0);
        int middleHalf = neckStsWide - (2 * leftRightQuarters);

        ArrayList<Integer> stitchDrops = figureOutLinearStitchDropOrder(leftRightQuarters, neckDepthRows);

        // Left quarter of neck section
        // Set initial hidden squares to show. Subtract 4 to allow for 4 squares at bottom.
        hiddenSquares = totalRows - (stitchDrops.size() * 2) - 4;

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

    private static void graphicArrayColumn(boolean[][] graphicArray, int columnNumber, int hiddenSquares, int totalSquares) {
        for (int i = 0; i < totalSquares; i++) {
            graphicArray[columnNumber][i] = i >= hiddenSquares;
        }
    }

    private static ArrayList<Integer> figureOutStitchDropOrderFrontNeck(int stitchesToDrop, int rowsToDropOver) {
        // This figures out the order of stitch drops for the front neck round and armhole
        int stitchesLeft = stitchesToDrop;
        int currentHighestDrop = 0;
        ArrayList<Integer> stitchDrops = new ArrayList<>();
        int stitchDropItem;

        // Standard (generic) way (should be the way used most)
        while (stitchesLeft > 0) {
            stitchDropItem = 1;
            while (stitchDropItem <= (currentHighestDrop + 1) && stitchesLeft > 0) {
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

        double factorAvgStsToDropPerRow = avgStsToDropPerRow(stitchesToDrop, rowsToDropOver);
        int factorRowsPerStitchDropItem = rowsPerStitchDropItem(stitchDrops.size(), rowsToDropOver);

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

    private static ArrayList<Integer> figureOutStitchDropOrderArmhole(int stitchesToDrop, int rowsToDropOver, Project project) {
        // This figures out the order of stitch drops for the armhole (and part of the sleeve cap)
        // From KDW pg 75: "It usually begins with an initial bind off that measures 1/2" to 1" in width at each side,
        // followed by successively fewer stitches bound off and ending with one or more single stitch bind offs."
        // We'll use 0.75" for the initial bind off since it is right in the middle.
        int stitchesLeft = stitchesToDrop;
        ArrayList<Integer> stitchDrops = new ArrayList<>();
        int initialBindOff = (int) (project.getSwStsPerInch() * 0.75);
        //Log.i("Armhole", "Initial bind off: " + initialBindOff);

        // Remove the initial bind-off from stitchesLeft
        //Log.i("Armhole", "stitchesLeft: " + stitchesLeft);
        stitchesLeft -= initialBindOff;
        //Log.i("Armhole", "stitchesLeft: " + stitchesLeft);

        int stsItem;
        while (stitchesLeft > 0) {
            stsItem = 1;
            while ((stsItem < initialBindOff) && (stitchesLeft >= stsItem)) {
                stitchDrops.add(stsItem);
                stitchesLeft -= stsItem;
                stsItem++;
            }
        }

        // Sort first
        Collections.sort(stitchDrops);
        // Add back the initial bind off
        stitchDrops.add(initialBindOff);
        return stitchDrops;
    }

    private static ArrayList<Integer> figureOutLinearStitchDropOrder(int stitchesToDrop, int rowsToDropOver) {
        // This figures out the order of stitch drops for a linear drop order
        int stitchesLeft = stitchesToDrop;
        ArrayList<Integer> stitchDrops = new ArrayList<>();
        int stitchDropItem;
        int numberOfDrops;

        numberOfDrops = rowsToDropOver / 2;

        stitchesLeft = stitchesToDrop;
        for (int i = 0; i < numberOfDrops; i++) {
            stitchDropItem = stitchesLeft / (numberOfDrops - i);
            stitchDrops.add(stitchDropItem);
            stitchesLeft = stitchesLeft - stitchDropItem;
        }

        return stitchDrops;
    }

    private static double avgStsToDropPerRow(int stitchesToDrop, int rowsToDropOver) {
        return ((double) stitchesToDrop) / ((double) rowsToDropOver);
    }

    private static int rowsPerStitchDropItem(int stitchDropArrayLen, int rowsToDropOver) {
        return rowsToDropOver / stitchDropArrayLen;
    }

    private static ArrayList<Integer> armholeStitchDropsArrayList(Project project, int rowsToDropOver) {
        int stitchesToDrop = armholeStsToDrop(project);
        //Log.i("Armhole", "Sts to drop: " + rowsToDropOver);
        //Log.i("Armhole", "Sts drop order: " + figureOutStitchDropOrderArmhole(stitchesToDrop, rowsToDropOver, project));
        return figureOutStitchDropOrderArmhole(stitchesToDrop, rowsToDropOver, project);
    }

    private static int armholeRowsToDropOver(Project project) {
        // from KDW pg 75: drop stitches over 1.5 to 3 inches, so let's use 2.25
        Double exactRowsToDropOverCalc = project.getSwRowsPerInch() * 2.25;
        //Log.i("Armhole", "Rows to drop over: " + exactRowsToDropOverCalc.intValue());
        return exactRowsToDropOverCalc.intValue();
    }

    public static boolean[][] armholeArray(Project project) {
        boolean combinedGraphicArray[][];
        boolean armholeGraphicArrayRight[][];
        boolean armholeGraphicArrayLeft[][];
        boolean middleBlankCols[][];
        int middleColCount = 5;

        // How many blank columns do we want for padding on the left side of the graphic?
        int paddingColumns = 4;
        // How many rows do we want as padding at the top (will only be shown on the left full columns?
        int paddingRows = 0;

        int rowsToDropOver = armholeRowsToDropOver(project);

        ArrayList<Integer> stitchDrops = armholeStitchDropsArrayList(project, rowsToDropOver);

        // add padding columns
        int graphicCols = paddingColumns;
        // add 2*paddingRows to allow for padding graphic on top and bottom
        int graphicRows = (stitchDrops.size() * 2) + (2 * paddingRows) + 3;

        for (int i = 0; i < stitchDrops.size(); i++) {
            // Here we add the value of each item since that represents the number of stitches per
            // drop, and each stitch is represented by a column
            graphicCols += stitchDrops.get(i);
        }

        // Create 2D array that contains the hidden and shown squares for the graphic
        // armholeGraphicArray[columns][rows]
        armholeGraphicArrayRight = new boolean[graphicCols][graphicRows];
        armholeGraphicArrayLeft = new boolean[graphicCols][graphicRows];
        middleBlankCols = new boolean[middleColCount][graphicRows];
        combinedGraphicArray = new boolean[graphicCols + middleColCount + graphicCols][graphicRows];

        // Set up middle blank columns
        for (int i = 0; i < middleColCount; i++) {
            graphicArrayColumn(middleBlankCols, i, graphicRows, graphicRows);
        }

        // set padding columns to fully shown
        for (int n = 0; n < paddingColumns; n++) {
            graphicArrayColumn(armholeGraphicArrayRight, n, 2, graphicRows);
            graphicArrayColumn(armholeGraphicArrayLeft, n, 2, graphicRows);
        }

        // set initial hidden squares to show to push curve down on graphic
        int hiddenSquaresRight = paddingRows + 2;
        int hiddenSquaresLeft = paddingRows + 2;

        // start column counter at paddingColumns to account for far left full columns added above
        int columnCounter = paddingColumns;
        hiddenSquaresRight += 2;
        hiddenSquaresLeft += 1;
        for (int k = 0; k < stitchDrops.size(); k++) {
            for (int j = 0; j < (stitchDrops.get(k)); j++) {
                graphicArrayColumn(armholeGraphicArrayRight, columnCounter, hiddenSquaresRight, graphicRows);
                graphicArrayColumn(armholeGraphicArrayLeft, columnCounter, hiddenSquaresLeft, graphicRows);
                columnCounter++;
            }
            hiddenSquaresRight += 2;
            hiddenSquaresLeft += 2;
        }

        // Reverse the left array
        for(int i = 0; i < armholeGraphicArrayLeft.length / 2; i++)
        {
            boolean[] temp = armholeGraphicArrayLeft[i];
            armholeGraphicArrayLeft[i] = armholeGraphicArrayLeft[armholeGraphicArrayLeft.length - i - 1];
            armholeGraphicArrayLeft[armholeGraphicArrayLeft.length - i - 1] = temp;
        }

        // Combine all three arrays
        for (int i = 0; i < armholeGraphicArrayLeft.length; i++) {
            combinedGraphicArray[i] = armholeGraphicArrayLeft[i];
        }
        for (int i = 0; i < middleBlankCols.length; i++) {
            combinedGraphicArray[armholeGraphicArrayLeft.length + i] = middleBlankCols[i];
        }
        for (int i = 0; i < armholeGraphicArrayRight.length; i++) {
            combinedGraphicArray[armholeGraphicArrayLeft.length + middleBlankCols.length + i] = armholeGraphicArrayRight[i];
        }

        /*
        StringBuilder testOutput = new StringBuilder();
        for (int l = 0; l < combinedGraphicArray[0].length; l++) {
            for (int m = 0; m < combinedGraphicArray.length; m++) {
                //testOutput = testOutput + graphicArray[j][i] + " ";
                if (combinedGraphicArray[m][l]) {
                    testOutput.append("1 ");
                } else {
                    testOutput.append("0 ");
                }
            }
            testOutput.append("\n");
        }

        Log.i("ArmholeArray", testOutput.toString());
        */

        return combinedGraphicArray;
    }

    public static boolean[][] dtLowerBodyArray(Project project) {
        // This will help us with the graphic for the Double Taper lower body (the "hourglass" shape)
        // Swatch
        double rpi = project.getSwRowsPerInch();
        double spi = project.getSwStsPerInch();
        int selvSts = project.getSwSelvedgeSts();

        // Horizontal measurements
        double measBustTotal = project.getBodyChestBust() + project.getBodyChestBustEase();
        double measWaistTotal = project.getBodyWaist() + project.getBodyWaistEase();
        double measHipsTotal = project.getBodyHips() + project.getBodyWaistEase();

        // Vertical measurements
        double measWaistToHip = project.getBodyLenWaistToHip() + project.getBodyLenWaistToHipEase();
        // Per Shirley's email on 2/12/18, this is waist to bust measurement
        double measWaistToBust = project.getBodyLenWaistToUnderarm();
        // Per Shirley's email on 2/12/18, use 1.5 inches for this measurement
        double measWaistHeight = 1.5;
        // Per Craftsy class, work even for 3 inches from the bottom, then start decreasing
        double measLowerWorkEven = 3.0;
        double measLowerShapingArea = measWaistToHip - measLowerWorkEven - measWaistHeight;
        // Handle cases where the user inputs bad measurements
        while ((measLowerShapingArea < 0.0) && (measLowerWorkEven > 0.0)) {
            measLowerWorkEven = measLowerWorkEven - 1.0;
            measLowerShapingArea = measWaistToHip - measLowerWorkEven - measWaistHeight;
        }
        // If the user puts in bad measurements (i.e. measWaistToHip is less than 1.5) we will end
        // this loop with the shaping area as a negative, so we must set a default value to avoid crash
        if (measLowerShapingArea < 0.0) {
            measLowerShapingArea = 1.0;
        }

        // Per Shirley's email on 2/12/18, use 2.5 inches for this measurement
        double measUpperWorkEven = 2.5;
        double measUpperShapingArea = measWaistToBust - measUpperWorkEven;
        // Handle cases where user puts in impossible measurements
        if (measUpperShapingArea < 0) {
            measUpperWorkEven = 1.0;
            measUpperShapingArea = measWaistToBust - measUpperWorkEven;
        }
        // Check one more time
        if (measUpperShapingArea < 0) {
            measUpperWorkEven = 0.0;
            measUpperShapingArea = measWaistToBust - measUpperWorkEven;
        }
        // And add a default value if measUpperShapingArea is still negative so we avoid a crash
        if (measUpperShapingArea < 0) {
            measUpperShapingArea = 1.0;
        }

        // Calculate stitches across each major measurement
        // Rounding up or down here is according to pg 108 of Knitwear Design Workshop
        // TODO - discuss this item with Shirley (6/23/18)
        int stsBust = roundDownToNearestOdd(((measBustTotal / 2.0) * spi) + selvSts);
        int stsWaist = roundUpToNearestOdd(((measWaistTotal / 2.0) * spi) + selvSts);
        int stsHips = roundDownToNearestOdd(((measHipsTotal / 2.0) * spi) + selvSts);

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
        int rowsUpperWorkEven = roundUpToNearestEven(rpi * measUpperWorkEven);
        int rowsUpperShapingArea = roundDownToNearestEven(rpi * measUpperShapingArea);
        int rowsWaist = roundDownToNearestEven(rpi * measWaistHeight);
        int rowsLowerWorkEven = roundDownToNearestEven(rpi * measLowerWorkEven);
        int rowsLowerShapingArea = roundUpToNearestEven(rpi * measLowerShapingArea);

        // Figure out stitch drop input values for lower shaping area
        // Per class and book, remove one stitch and one row since we do the first stitch decrease immediately.
        int stitchesToDropLowerShaping = (Math.abs(stsHips - stsWaist) / 2) - 1;
        if (stitchesToDropLowerShaping < 0) {
            stitchesToDropLowerShaping = 0;
        }
        int rowsToDropOverLowerShaping = rowsLowerShapingArea - 1;

        // Figure out stitch drop input values for upper shaping area
        // Per class and book, remove one stitch and one row since we do the first stitch decrease immediately.
        int stitchesToDropUpperShaping = (Math.abs(stsBust - stsWaist) / 2);
        int rowsToDropOverUpperShaping = rowsUpperShapingArea;

        // Figure out the stitch drop order
        ArrayList<Integer> dtLowerShapingStsDrops = shapingFormulaDoubleTaper(stitchesToDropLowerShaping, rowsToDropOverLowerShaping);
        ArrayList<Integer> dtUpperShapingStsDrops = shapingFormulaDoubleTaper(stitchesToDropUpperShaping, rowsToDropOverUpperShaping);

        // Add back the initially dropped stitch and row from above, if needed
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
                    dtLowerBodyGraphicArray, rowsWaist);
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

    private static boolean[][] dtRemoveMiddleCols(boolean[][] dtFullBodyGraphicArray, int colsToRemove) {
        int colsEachSide = (dtFullBodyGraphicArray.length - colsToRemove) / 2;
        int numBlankCols = 4;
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

    private static void dtLowerBodyTaperTopWaistSmaller(int rowsWorkEven, int totalRows, int stsMiddleCols,
                                                        ArrayList<Integer> stsDrops, boolean[][] graphicArray) {
        // Since we will invert this one, we start off showing the upperWorkEven squares
        int shownSquares = rowsWorkEven;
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
                shownSquares++;
            }
        }

        // Middle section
        for (int i = 0; i < stsMiddleCols; i++) {
            graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
            if (colNum < (graphicArray.length - 1)) {
                // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                colNum++;
            }
        }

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
                shownSquares--;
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

    private static void dtLowerBodyTaperTopWaistBigger(int rowsWorkEven, int totalRows, int stsMiddleCols,
                                                       ArrayList<Integer> stsDrops, boolean[][] graphicArray) {
        int shownSquares = 0;
        int colNum = 0;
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
                shownSquares++;
            }
        }

        // Middle section
        // Since we are including the waist rows add them here
        shownSquares = shownSquares + rowsWorkEven;

        for (int i = 0; i < stsMiddleCols; i++) {
            graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
            if (colNum < (graphicArray.length - 1)) {
                // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                colNum++;
            }
        }

        // Since we are including the waist, we need to drop the waist rows so we can start the lower shaping area increases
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
                shownSquares--;
            }
        }
    }

    private static void dtLowerBodyTaperNoTaper(boolean[][] graphicArray, int stsWaist, int rowsTotal) {
        for (int i = 0; i < stsWaist; i++) {
            graphicArrayColumn(graphicArray, i, 0, rowsTotal);
        }
    }

    private static void dtLowerBodyTaperBottomWaistSmaller(int rowsWorkEven, int totalRows,
                                                          int stsMiddleCols, ArrayList<Integer> stsDrops,
                                                          boolean[][] graphicArray, int rowsWaist) {
        // Lower work even and lower shaping area
        int shownSquares = rowsWorkEven;
        int colNum = 0;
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
                shownSquares++;
            }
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
                shownSquares--;
            }
        }
    }

    private static void dtLowerBodyTaperBottomWaistBigger(int rowsWorkEven, int totalRows,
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
                shownSquares++;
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
                shownSquares--;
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

    private static boolean[][] dtRemoveBlankRows(boolean[][] graphicArray) {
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

    private static boolean[][] dtCenterHorizontally(boolean[][] graphicArray) {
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

    private static int roundDownToNearestOdd(double numToRound) {
        int roundedNum = (int) numToRound;
        if (roundedNum % 2 == 0) {
            roundedNum = roundedNum - 1;
        }
        return roundedNum;
    }

    private static int roundUpToNearestOdd(double numToRound) {
        int roundedNum = (int) numToRound + 1;
        if (roundedNum % 2 == 0) {
            roundedNum = roundedNum + 1;
        }
        return roundedNum;
    }

    private static int roundDownToNearestEven(double numToRound) {
        int roundedNum = (int) numToRound;
        if (roundedNum % 2 == 1) {
            roundedNum = roundedNum - 1;
        }
        return roundedNum;
    }

    private static int roundUpToNearestEven(double numToRound) {
        int roundedNum = (int) numToRound + 1;
        if (roundedNum % 2 == 1) {
            roundedNum = roundedNum + 1;
        }
        return roundedNum;
    }

    public static void createGraphicViews(String viewName, Project project,
                                          Context context, View rootView, int sqSizeInPixels) {
        boolean[][] graphicArray;
        RelativeLayout relativeLayout = (RelativeLayout) rootView.findViewById(R.id.rl_image_display);

        switch (viewName) {
            case "ARMHOLE":
                graphicArray = armholeArray(project);
                break;
            case "FRONTNECK":
                graphicArray = frontNeckAndShouldersArray(project);
                break;
            case "BACKNECK":
                graphicArray = backNeckAndShouldersArray(project);
                break;
            case "SLEEVECAP":
                graphicArray = sleeveCapArray(project);
                break;
            case "DTLOWERBODY":
                graphicArray = dtLowerBodyArray(project);
                break;
            default:
                graphicArray = armholeArray(project);
                break;
        }

        int cols = graphicArray.length;
        int rows = graphicArray[0].length;
        int invertedRowNum;
        int leftMargin;
        int topMargin;
        ArrayList<ViewAndPosition> tvArray = new ArrayList<>();
        TextView tv;

        // Figure out how to center the thick lines.  We don't want a thick line in the center, but offset 5 cols from the center
        int centerColumnOffset = (graphicArray.length / 2) - 5;
        centerColumnOffset = centerColumnOffset % 10;

        //for (int i = 0; i < 1; i++) {
        for (int i = 0; i < cols; i++) {
            leftMargin = i * sqSizeInPixels;
            for (int j = 0; j < rows; j++) {
                topMargin = j * sqSizeInPixels;
                // Calculate the row number starting at the bottom of the graphic (invert the number)
                invertedRowNum = rows - j;
                // Add a NON-blank square since this is part of the graphic
                tv = addColoredSquare(graphicArray, i, j, context, sqSizeInPixels, invertedRowNum, leftMargin, topMargin, relativeLayout, centerColumnOffset);
                if (tv != null) {
                    // Create a new object that contains the row, column and textview
                    ViewAndPosition obj = new ViewAndPosition(tv, j, i, true);
                    tvArray.add(obj);
                }
            }
        }
        // Now add all the row value textviews with text on top of image
        addRowCountTextviews(tvArray, relativeLayout);
        // Now add all of the stitch (column) count numbers (except on the double taper)
        if (viewName.equals("DTLOWERBODY")) {
            dtAddRemovedColCount(graphicArray, context, sqSizeInPixels, relativeLayout);
        } else if (viewName.equals("ARMHOLE")) {
            addStitchColumnCountTextviewsArmhole(graphicArray, context, sqSizeInPixels, relativeLayout);
        } else {
            addStitchColumnCountTextviews(graphicArray, context, sqSizeInPixels, relativeLayout);
        }
    }

    private static void dtAddRemovedColCount(boolean[][] graphicArray, Context context, int sqSizeInPixels,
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
        addShelfTextView(context, relativeLayout, sqSizeInPixels, startCol, endCol - startCol + 1,
                5, graphicArray[0].length, dt_top_cols);
        // In the middle
        addShelfTextView(context, relativeLayout, sqSizeInPixels, startCol, endCol - startCol + 1,
                graphicArray[0].length / 2, graphicArray[0].length, dt_top_cols);
        // At the bottom
        addShelfTextView(context, relativeLayout, sqSizeInPixels, startCol, endCol - startCol + 1,
                graphicArray[0].length - 5, graphicArray[0].length, dt_top_cols);
    }

    private static void addStitchColumnCountTextviewsArmhole(boolean[][] graphicArray, Context context, int sqSizeInPixels,
                                                      RelativeLayout relativeLayout) {
        int cols = graphicArray.length;
        int rows = graphicArray[0].length;

        // This array stores the row at which we have the first true (shown square) for each column
        int[] topOfGraphic;
        topOfGraphic = new int[cols];

        // Find the top edge of the graphic
        int maxHeight = 1000;
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                // Find the first square that is true
                if (graphicArray[i][j]) {
                    topOfGraphic[i] = j;
                    if (j < maxHeight) {
                        maxHeight = j;
                    }
                    break;
                }
            }
        }

        //Log.i("Armhole", "topOfGraphic: " + Arrays.toString(topOfGraphic));

        int startCol = 0;
        int endCol = 1;
        int row = topOfGraphic[0];
        ArrayList<int[]> listOfShelves = new ArrayList<>();
        int[] shelfItem = new int[3];

        for (int i = 1; i < topOfGraphic.length; i++) {
            if (topOfGraphic[i] == topOfGraphic[i-1]) {
                // Update the last column to the current column
                endCol = i + 1;
            } else {
                // The row of the first true for this column has changed, so the current shelf has ended.  We need to add that shelf to the list
                if ((row != 0) && (row != maxHeight)) {
                    shelfItem[0] = startCol;
                    shelfItem[1] = endCol;
                    shelfItem[2] = row;
                    listOfShelves.add(shelfItem);
                }


                // And now start the new 'shelf' array
                shelfItem = new int[3];
                startCol = i;
                endCol = i + 1;
                row = topOfGraphic[i];
            }
        }
        // Add the last array
        shelfItem[0] = startCol;
        shelfItem[1] = endCol;
        shelfItem[2] = row;
        listOfShelves.add(shelfItem);

        // Put textviews where we have at least 3 columns wide
        int squaresWide;
        for (int i = 0; i < listOfShelves.size(); i++) {
            squaresWide = listOfShelves.get(i)[1] - listOfShelves.get(i)[0];
            // Set minimum column squares wide to show the column count textview
            if (squaresWide > 0) {
                // Add shelf textview with the width
                addShelfTextView(context, relativeLayout, sqSizeInPixels, listOfShelves.get(i)[0], squaresWide,
                        listOfShelves.get(i)[2], rows, squaresWide);
            }
        }
    }

    private static void addStitchColumnCountTextviews(boolean[][] graphicArray, Context context, int sqSizeInPixels,
                                                      RelativeLayout relativeLayout) {
        int cols = graphicArray.length;
        int rows = graphicArray[0].length;

        // This array stores the row at which we have the first true (shown square) for each column
        int[] topOfGraphic;
        topOfGraphic = new int[cols];

        // Find the top edge of the graphic
        for (int i = 0; i < cols; i++) {

            for (int j = 0; j < rows; j++) {
                // Find the first square that is true
                if (graphicArray[i][j]) {
                    topOfGraphic[i] = j;
                    break;
                }
            }
        }

        int startCol = 0;
        int endCol = 1;
        int row = topOfGraphic[0];
        ArrayList<int[]> listOfShelves = new ArrayList<>();
        int[] shelfItem = new int[3];

        for (int i = 1; i < topOfGraphic.length; i++) {
            if (topOfGraphic[i] == topOfGraphic[i-1]) {
                // Update the last column to the current column
                endCol = i + 1;
            } else {
                // The row of the first true for this column has changed, so the current shelf has ended.  We need to add that shelf to the list
                shelfItem[0] = startCol;
                shelfItem[1] = endCol;
                shelfItem[2] = row;
                listOfShelves.add(shelfItem);

                // And now start the new 'shelf' array
                shelfItem = new int[3];
                startCol = i;
                endCol = i + 1;
                row = topOfGraphic[i];
            }
        }
        // Add the last array
        shelfItem[0] = startCol;
        shelfItem[1] = endCol;
        shelfItem[2] = row;
        listOfShelves.add(shelfItem);

        // Put textviews where we have at least 3 columns wide
        int squaresWide;
        for (int i = 0; i < listOfShelves.size(); i++) {
            squaresWide = listOfShelves.get(i)[1] - listOfShelves.get(i)[0];
            // Set minimum column squares wide to show the column count textview
            if (squaresWide > 0) {
                // Add shelf textview with the width
                addShelfTextView(context, relativeLayout, sqSizeInPixels, listOfShelves.get(i)[0], squaresWide,
                        listOfShelves.get(i)[2], rows, squaresWide);
            }
        }
    }

    private static void addRowCountTextviews(ArrayList<ViewAndPosition> tvArray, RelativeLayout relativeLayout) {
        int numItems = tvArray.size();
        int rowDiff;
        int colDiff;
        boolean skipNextCounter = false;
        // Figure out if there is another textview within 3 positions (column-wise) or 2 positions (row-wise)
        // This method will hide the ones that are two close to each other, and then not add the hidden ones to the view

        for (int i = 0; i < numItems; i++) {
            if (skipNextCounter) {
                skipNextCounter = false;
            } else {
                for (int j = i + 1; j < numItems; j++) {
                    rowDiff = Math.abs(tvArray.get(i).getRow() - tvArray.get(j).getRow());
                    colDiff = Math.abs(tvArray.get(i).getColumn() - tvArray.get(j).getColumn());
                    //if (((rowDiff < 2) && (colDiff < 2)) || ((rowDiff < 2) && (colDiff < 3))) {
                    if (((rowDiff < 2) && (colDiff < 3))) {
                        // Mark textview as not visible
                        tvArray.get(j).setVisible(false);
                        skipNextCounter = true;
                    }
                }
            }
        }

        // Now add remaining TextViews
        for (ViewAndPosition item: tvArray) {
            if (item.isVisible()) {
                relativeLayout.addView(item.getTextView());
            }
        }
    }

    private static void addShelfTextView(Context context, RelativeLayout relativeLayout, int sqSizeInPixels, int leftSquareCount,
                                         int squaresWide, int rowOfShelf, int totalRows, int tvText) {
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
        //textView.setBackground(context.getResources().getDrawable(R.drawable.img_row_num_circle));
        textView.setText(Integer.toString(tvText));

        relativeLayout.addView(textView);
    }

    private static int armholeStsToDrop(Project project) {
            /* From pg 24 of DMCH
              We divide the bust by 2 to get the width of the garment back or front (bust
              is a circumference measurement). We then divide the difference between the garment
              width and crossback by 2 to split the amount between both armholes.

              ([#2 Bust / 2] - [#1 Shoulder Width (crossback)]) / 2
             */

        int bustSts = (int) ((project.getBodyChestBust() +
                project.getBodyChestBustEase()) * project.getSwStsPerInch() / 2);
        int shoulderWidthSts = (int) ((project.getBodyShoulderWidth() +
                project.getBodyShoulderWidthEase()) * project.getSwStsPerInch());
        return (bustSts - shoulderWidthSts) / 2;
    }

    public static boolean[][] backNeckAndShouldersArray(Project project) {
        // Use one-half initial bind off method (pg 78 of Knitwear Design Workshop)
        // [#1 Shoulder Width] * [swatch stitches per inch]
        int totalStsWide = (int) ((project.getBodyShoulderWidth() +
                project.getBodyShoulderWidthEase()) * project.getSwStsPerInch());

        // DMC pg 25 states "use half for neck opening", so half of what is left for each shoulder
        int shoulderStsWide = totalStsWide / 4;

        /* Since we use integer arithmetic above, we need to figure out the remaining stitches by
           subtracting what we used in both shoulders, thus [shoulderStsWide * 2].
          */
        int neckStsWide = totalStsWide - (shoulderStsWide * 2);

        // ([#4 Raglan depth] - [#3 armhole depth]) * [swatch rows per inch]
        int shoulderRowsDropped = (int) (((project.getBodyRaglanDepth() +
                project.getBodyRaglanDepthEase()) -
                (project.getBodyArmholeDepth() + project.getBodyArmholeDepthEase())) *
                project.getSwRowsPerInch());
        if (shoulderRowsDropped < 0) {
            shoulderRowsDropped = 0;
        }

        // [3/4 inch] * [swatch rows per inch]
        // From pg 80 of KDW, "shape the back neck over 3/4", using the one-half initial bind-off method"
        int neckRowsDropped = (int) (0.75 * project.getSwRowsPerInch());

        // helper to make graphic
        int totalGraphicRows;
        if (neckRowsDropped > shoulderRowsDropped) {
            totalGraphicRows = Math.max(0, neckRowsDropped) + 4;
        } else {
            totalGraphicRows = Math.max(0, shoulderRowsDropped) + 4;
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

    public static boolean[][] sleeveCapArray(Project project) {
        // Section 1: Armhole Bond-Off Match
        ArrayList<Integer> armholeStitchDrops = armholeStitchDropsArrayList(project, armholeRowsToDropOver(project));
        // Reverse it so the largest drop is first
        Collections.reverse(armholeStitchDrops);
        int firstDrop = armholeStitchDrops.get(0);

        // Section 4: Final Bind-Off
        // From pg 85 of KDW:
        // First divide the upper arm width by 4, then subtract 1/4" (6 mm) from this number.
        double upperArmMeasurement = project.getBodyUpperArm() + project.getBodyUpperArmEase();
        double finalBindOffWidth = (upperArmMeasurement / 4.0) - 0.25;
        // Multiply by stitch gauge to get the number of stitches in this width
        // We round up to the nearest even/odd (based on if the upper arm stitch count is even or odd (per email to Shirley on 4/11/17)
        int stsInFinalBindOff = (int) Math.ceil(finalBindOffWidth * project.getSwStsPerInch());
        if (isUpperArmStitchCountEven(project)) {
            // Make sure stsInFinalBindOff is even, if not add one to make it so
            if (stsInFinalBindOff % 2 != 0) {
                stsInFinalBindOff++;
            }
        } else {
            // Make sure stsInFinalBindOff is odd, if not add one to make it so
            if (stsInFinalBindOff % 2 == 0) {
                stsInFinalBindOff++;
            }
        }

        // Section 3: Top Slope
        // From pg 86 of KDW
        // 2" of stitches (1" on each side) are bound off over this final 0.5" of rows
        int stsToBeBoundOffInTopSlope = ((int) Math.round(project.getSwStsPerInch())) * 2;
        // The bind-off must occur over an even number of rows
        int roundedRowsPerInch = (int) Math.round(project.getSwRowsPerInch());
        if (roundedRowsPerInch % 2 != 0) {
            roundedRowsPerInch++;
        }
        int rowsToWorkTheFinalBindOffs = roundedRowsPerInch / 2;
        if (rowsToWorkTheFinalBindOffs % 2 != 0) {
            rowsToWorkTheFinalBindOffs++;
        }
        //int stsToBindOffPerRow = stsToBeBoundOffInTopSlope / rowsToWorkTheFinalBindOffs;
        ArrayList<Integer> topSlopeBindOffs = new ArrayList<>();
        int stsBoundOffAlready = 0;
        int avgDrop = stsToBeBoundOffInTopSlope / rowsToWorkTheFinalBindOffs;
        for (int a = 0; a < (rowsToWorkTheFinalBindOffs / 2); a++) {
            if (a == ((rowsToWorkTheFinalBindOffs / 2) - 1)) {
                topSlopeBindOffs.add((stsToBeBoundOffInTopSlope / 2) - stsBoundOffAlready);
            } else {
                topSlopeBindOffs.add(avgDrop);
                stsBoundOffAlready = stsBoundOffAlready + avgDrop;
            }
        }

        // Section 2: Center Cap
        double halfOfFinalBindOffWidth = finalBindOffWidth / 2.0;
        double estCapLen;
        double bustMeasurement = project.getBodyChestBust() + project.getBodyChestBustEase();
        /* From pg 84 in KDW:
         * For a proper fit when the pieces are seamed, the cap must be a few inches shorter than the
         * armhole depth (underarm to shoulder).
         * In general, the difference between the length of the sleeve cap and the length of the
         * armhole is based on the bust/chest circumference.  Typically, for bust/chest circumferences
         * <= 30" (76 cm), the difference is 2" (5 cm);
         * between 30" and 48" (76 and 122 cm), the difference is 3" (7.5 cm);
         * > 48" (122 cm), the difference is 4" (10 cm); */
        if (bustMeasurement < 30) {
            estCapLen = 2.0;
        } else if (bustMeasurement >= 30 && bustMeasurement <= 48) {
            estCapLen = 3.0;
        } else {
            estCapLen = 4.0;
        }

        double armholeDepth = project.getBodyArmholeDepth() + project.getBodyArmholeDepthEase();
        double totalCapLen = armholeDepth - (estCapLen / 2.0) - halfOfFinalBindOffWidth;
        int totalRowsInCenterCap = (int) (Math.ceil(totalCapLen) * project.getSwRowsPerInch());

        int stsInUpperArm = (int) Math.round(upperArmMeasurement * project.getSwStsPerInch());
        int totalStitchesToDropInCenterCap = stsInUpperArm - (2 * firstDrop) - stsToBeBoundOffInTopSlope - stsInFinalBindOff;
        int totalRowsToDropOverCenterCap = totalRowsInCenterCap - 2 - rowsToWorkTheFinalBindOffs;

        ArrayList<Integer> centerCapStsDrops = shapingFormulaCenterCap(totalRowsToDropOverCenterCap, totalStitchesToDropInCenterCap);

        // **********************************
        // Create whole array of stitch drops
        // **********************************
        int centerCapArrayCols = (2 * firstDrop) + stsInFinalBindOff + stsToBeBoundOffInTopSlope + totalStitchesToDropInCenterCap;
        int centerCapArrayRows = 1 + 2 + 2 + (rowsToWorkTheFinalBindOffs) + (centerCapStsDrops.size());
        int colNum = 0;
        int hiddenSquares = centerCapArrayRows;

        boolean[][] centerCapGraphicArray = new boolean[centerCapArrayCols][centerCapArrayRows];

        // Left armhole bind-off match (#1)
        hiddenSquares = hiddenSquares - 2;
        for(int i = 0; i < firstDrop; i++) {
            graphicArrayColumn(centerCapGraphicArray, i, hiddenSquares, centerCapArrayRows);
            colNum++;
        }

        // Left half of center cap (#2)
        int halfSizeOfCenterCapStsDrops = centerCapStsDrops.size() / 2;
        for(int j = 0; j < halfSizeOfCenterCapStsDrops; j++) {
            hiddenSquares = hiddenSquares - 2;
            for(int k = 0; k < centerCapStsDrops.get(j); k++) {
                graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
                colNum++;
            }
        }

        // Left top slope (#3)
        for (int b = 0; b < topSlopeBindOffs.size(); b++) {
            hiddenSquares = hiddenSquares - 2;
            for (int m = 0; m < topSlopeBindOffs.get(b); m++) {
                graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
                colNum++;
            }
        }

        // Final bind-off (#4)
        hiddenSquares = hiddenSquares - 1;
        for(int n = 0; n < stsInFinalBindOff; n++) {
            graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
            colNum++;
        }

        // Right top slope (#3)
        Collections.reverse(topSlopeBindOffs);
        for (int c = 0; c < topSlopeBindOffs.size(); c++) {
            hiddenSquares = hiddenSquares + 2;
            for (int q = 0; q < topSlopeBindOffs.get(c); q++) {
                graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
                colNum++;
            }
        }

        // Right half of center cap (#2)
        for (int r = 0; r < halfSizeOfCenterCapStsDrops; r++) {
            hiddenSquares = hiddenSquares + 2;
            /* Use [halfSizeOfCenterCapStsDrops + r] here so we start in the middle of the array
             * and continue forward with the sts drops since we already mirrored this array. */
            for(int s = 0; s < centerCapStsDrops.get(halfSizeOfCenterCapStsDrops + r); s++) {
                graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
                colNum++;
            }
        }

        // Right armhole bind-off match (#1)
        hiddenSquares = hiddenSquares + 2;
        for(int i = 0; i < firstDrop; i++) {
            graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
            colNum++;
        }

        outputGraphicToLogcat(centerCapArrayRows, centerCapArrayCols, centerCapGraphicArray);

        return centerCapGraphicArray;
    }

    private static void outputGraphicToLogcat(int centerCapArrayRows, int centerCapArrayCols,
                                       boolean[][] centerCapGraphicArray) {
        StringBuilder testOutput = new StringBuilder();
        for (int i = 0; i < centerCapArrayRows; i++) {
            for (int j = 0; j < centerCapArrayCols; j++) {
                if (centerCapGraphicArray[j][i]) {
                    testOutput.append("1 ");
                } else {
                    testOutput.append("0 ");
                }
            }
            testOutput.append("\n");
        }

        largeLog("CenterCapGraphicArray", testOutput.toString());
    }

    private static ArrayList<Integer> shapingFormulaDoubleTaper(int divisor, int dividend) {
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
        return stsList;
    }

    private static ArrayList<Integer> shapingFormulaCenterCap(int divisor, int dividend) {
        // The divisor represents the rows to drop over
        // The dividend represents the stitches to drop over those rows

        //Log.i("Counts", "Sts: " + dividend);
        //Log.i("Counts", "Rows: " + divisor);

        int quotient = dividend / divisor;
        int remainder = dividend % divisor;
        ArrayList<Integer> stsList = new ArrayList<>();

        int stsCounter = 0;
        int safetyCounter = 0;

        if (divisor > 0) {
            // Make sure we have rows to drop over, otherwise return an empty arraylist
            if (remainder != 0 && quotient != 0) {
                int expandedRemainder = divisor - remainder;
                int expandedQuotient = quotient + 1;
                int remainderRatioFactor = remainder / expandedRemainder;
                int expandedRemainderRatioFactor = expandedRemainder / remainder;

                if (remainderRatioFactor == 0) {
                    remainderRatioFactor = 1;
                }
                if (expandedRemainderRatioFactor == 0) {
                    expandedRemainderRatioFactor = 1;
                }

                while (stsCounter < dividend && safetyCounter < 100) {
                    for (int i = 0; i < remainderRatioFactor; i++) {
                        if ((stsCounter + expandedQuotient) <= dividend) {
                            stsList.add(expandedQuotient);
                            stsCounter = stsCounter + expandedQuotient;
                        }
                    }
                    for (int j = 0; j < expandedRemainderRatioFactor; j++) {
                        if ((stsCounter + quotient) <= dividend) {
                            stsList.add(quotient);
                            stsCounter = stsCounter + quotient;
                        }
                    }
                    safetyCounter++;
                }
            } else if (remainder == 0) {
                // This by definition will be mirrored about its center
                while (stsCounter < dividend && safetyCounter < 100) {
                    for (int j = 0; j < divisor; j++) {
                        if ((stsCounter + quotient) <= dividend) {
                            stsList.add(quotient);
                            stsCounter = stsCounter + quotient;
                        }
                    }
                    safetyCounter++;
                }
            } else {
                // We encounter this case whenever the totalStitchesToDropInCenterCap is less than the totalRowsToDropOverCenterCap
                /* First we need to figure out how many "extra" rows we will have by simply
                 * subtracting the stitches to drop from the rows to drop over. This will tell us how
                 * many zeroes we will have to add to our arraylist. */
                int extraRows = divisor - dividend;
                // Divide the arraylist length by the number of zeroes we need to put in so we know where to put them.
                int arrayListSectionLength = Math.round((float) remainder / extraRows);

                // Counters
                int countOfOne = 0;
                int countOfZero = 0;
                boolean insertZero;

                for (int i = 0; i < divisor; i++) {
                    /* Since the quotient will always be 0 in this case, the expanded quotient will always be 1.
                     * This means that we bind off 1 stitch [remainder] times, and insert zeroes where they are
                     * needed so we get enough rows. */
                    // First test if it is time to add a zero.
                    try {
                        insertZero = (i + 1) % arrayListSectionLength == 0;
                    } catch (Exception exception) {
                        Log.d("SLEEVECAP", "arrayListSectionLength is zero: " + exception);
                        insertZero = false;
                    }

                    if (insertZero && countOfZero < extraRows) {
                        stsList.add(0);
                        countOfZero++;
                    } else if (countOfOne < remainder) {
                        stsList.add(1);
                        countOfOne++;
                    } else {
                        stsList.add(0);
                    }
                }
            }
            stsList = mirrorCenterCapArraylist(stsList);
        }
        return stsList;
    }

    private static ArrayList<Integer> mirrorCenterCapArraylist(ArrayList<Integer> arrayList) {
        /* If the arraylist size is odd, take the last item and split it into two,
         * and insert one of the new halves right in the middle (for symmetry). */
        if (arrayList.size() % 2 == 1) {
            int lastItem = arrayList.get(arrayList.size() - 1);
            int middlePosition = arrayList.size() / 2;
            lastItem = lastItem / 2;
            arrayList.set(arrayList.size() - 1, lastItem);
            arrayList.add(middlePosition, lastItem);
        }

        // If the arraylist is even, let's make sure it mirrors over its center
        if (arrayList.size() % 2 == 0) {
            ArrayList<Integer> stsListHalf = new ArrayList<>();
            for (int i = 0; i < (arrayList.size() / 2); i++) {
                // Get the left half of the arraylist
                stsListHalf.add(arrayList.get(i));
            }
            // Clear the current stsList
            arrayList.clear();
            // Add the left half
            arrayList.addAll(stsListHalf);
            // Add the right (mirrored) half
            Collections.reverse(stsListHalf);
            arrayList.addAll(stsListHalf);
        }

        return arrayList;
    }

    private static boolean isUpperArmStitchCountEven(Project project) {
        int upperArmStitchCount = (int) (Math.round((project.getBodyUpperArm()
                + project.getBodyUpperArmEase()) * project.getSwStsPerInch()));
        return upperArmStitchCount % 2 == 0;
    }

    private static void largeLog(String msgTag, String content) {
        if (content.length() > 4000) {
            //Log.d(msgTag, content.substring(0, 4000));
            largeLog(msgTag, content.substring(4000));
        } else {
            //Log.d(msgTag, content);
        }
    }


    /*private static void printMyArray(int[] myArray) {
        // Create string from array
        StringBuilder myArrayString = new StringBuilder();
        for (int i = 0; i < myArray.length; i++) {
            if (i > 0) {
                myArrayString.append(", ");
            }
            myArrayString.append(myArray[i]);
        }

        Log.i("My array top", myArrayString.toString());
    }*/
}
