package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.shirleypaden.android.handknitgarmentdesign.R;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Created by johnkennedy on 3/2/17.
 */

//public class SweaterOutline {
public class SweaterOutline extends AppCompatActivity {
    private static final String TAG = "SweaterOutline.java";

    //private static final int[] themeColors = {Color.rgb(255,0,0), Color.rgb(255,0,255)};
    //private static Drawable drawableTest = new SquareWithColor(themeColors);

    private static boolean graphicArray[][];
    private static int imageResourceBlack = R.drawable.square_black;
    private static int imageResourceRed = R.drawable.square_red;

    public static void createFrontNeckShouldersViews(boolean[][] graphicArray, Context context,
                                               View rootView) {
        int imageResourceEmpty = R.drawable.square_empty;
        LinearLayout front_neck_shoulders_ll = (LinearLayout) rootView.findViewById(R.id.front_neck_shoulders_ll);
        int cols = graphicArray.length;
        int rows = graphicArray[0].length;

        for (int i = 0; i < cols; i++) {
            LinearLayout ll = new LinearLayout(context);
            ll.setOrientation(LinearLayout.VERTICAL);

            ViewGroup.LayoutParams LLParams = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT);
            ll.setLayoutParams(LLParams);
            front_neck_shoulders_ll.addView(ll);

            for (int j = 0; j < rows; j++) {
                if (graphicArray[i][j]) {
                    addColoredSquare(graphicArray, i, j, context, ll);
                } else {
                    addSquare(context, ll, imageResourceEmpty);
                }
            }
        }
    }

    private static void addColoredSquare(boolean[][] graphicArray, int col, int row, Context context,
                                  LinearLayout linearLayout) {
        int square_empty = R.drawable.square_empty;
        int square_rrr = R.drawable.square_rrr;
        int square_rrb = R.drawable.square_rrb;
        int square_rbb = R.drawable.square_rbb;
        int square_0rr = R.drawable.square_0rr;
        int square_0rb = R.drawable.square_0rb;
        int square_0br = R.drawable.square_0br;
        int square_0bb = R.drawable.square_0bb;

        String squareLabel = "";

        // Check left side
        if ((col - 1) < 0 || !graphicArray[col - 1][row]) {
            // left edge is red
            squareLabel += "r";
        } else if (graphicArray[col - 1][row]) {
            // left edge is 0
            squareLabel += "0";
        } else {
            // should never hit this
        }

        // Check top side
        if ((row - 1) < 0 || !graphicArray[col][row -1]) {
            // top edge is red
            squareLabel += "r";
        } else if (graphicArray[col][row -1]) {
            // top edge is black
            squareLabel += "b";
        } else {
            // should never hit this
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
        }

        switch (squareLabel) {
            case "0bb":
                addSquare(context, linearLayout, square_0bb);
                break;
            case "0br":
                addSquare(context, linearLayout, square_0br);
                break;
            case "0rb":
                addSquare(context, linearLayout, square_0rb);
                break;
            case "0rr":
                addSquare(context, linearLayout, square_0rr);
                break;
            case "rbb":
                addSquare(context, linearLayout, square_rbb);
                break;
            case "rrb":
                addSquare(context, linearLayout, square_rrb);
                break;
            case "rrr":
                addSquare(context, linearLayout, square_rrr);
                break;
            default:
                addSquare(context, linearLayout, square_empty);
                break;
        }
    }

    private static void addSquare(Context context, LinearLayout ll, int imgResource) {
        ImageView image = new ImageView(context);
        image.setBackgroundResource(imgResource);
        ll.addView(image);
    }

    public static boolean[][] frontNeckAndShouldersArray(BodyMeasurement bodyMeasurement, Swatch swatch) {

        // [#1 Shoulder Width] * [swatch stitches per inch]
        int totalStsWide = (int) ((bodyMeasurement.getBodyShoulderWidth() +
                bodyMeasurement.getBodyShoulderWidthEase()) * swatch.getStsPerInch());

        // DMC pg 25 states "use half for neck opening", so half of what is left for each shoulder
        int shoulderStsWide = totalStsWide / 4;

        /* Since we use integer arithmetic above, we need to figure out the remaining stitches by
           subtracting what we used in both shoulders, thus [shoulderStsWide * 2].
          */
        int neckStsWide = totalStsWide - (shoulderStsWide * 2);

        // ([#4 Raglan depth] - [#3 armhole depth]) * [swatch rows per inch]
        // TODO - make sure this is never <0
        int shoulderRowsDropped = (int) (((bodyMeasurement.getBodyRaglanDepth() +
                bodyMeasurement.getBodyRaglanDepthEase()) -
                (bodyMeasurement.getBodyArmholeDepth() + bodyMeasurement.getBodyArmholeDepthEase())) *
                swatch.getRowsPerInch());

        // [#8 Neck depth] * [swatch rows per inch]
        int neckRowsDropped = (int) ((bodyMeasurement.getBodyNeckDepth() +
                bodyMeasurement.getBodyNeckDepthEase()) * swatch.getRowsPerInch());

        // helper to make graphic
        int totalGraphicRows;
        if (neckRowsDropped > shoulderRowsDropped) {
            totalGraphicRows = Math.max(0, neckRowsDropped) + 4;
        } else {
            totalGraphicRows = Math.max(0, shoulderRowsDropped) + 4;
        }

        // Create 2D array that contains the hidden and shown squares for the graphic
        graphicArray = new boolean[(shoulderStsWide * 2) + neckStsWide][totalGraphicRows];

        // Create the combined array of the 3 parts
        leftShoulderArray(shoulderRowsDropped, shoulderStsWide, totalGraphicRows);
        frontNeckArray(neckStsWide, neckRowsDropped, totalGraphicRows, shoulderStsWide);
        rightShoulderArray(shoulderRowsDropped, shoulderStsWide, totalGraphicRows, neckStsWide);

        String testOutput = "";
        for (int i = 0; i < totalGraphicRows; i++) {
            for (int j = 0; j < ((shoulderStsWide * 2) + neckStsWide); j++) {
                //testOutput = testOutput + graphicArray[j][i] + " ";
                if (graphicArray[j][i]) {
                    testOutput = testOutput + "1 ";
                } else {
                    testOutput = testOutput + "0 ";
                }
            }
            testOutput = testOutput + "\n";
        }

        Log.i("TestGraphicArray", testOutput);

        return graphicArray;
    }

    private static void leftShoulderArray(int shoulderRowsDropped, int shoulderStsWide, int totalRows) {
        int stitchesPerRowJump;
        int hiddenSquares = Math.max(0, (shoulderRowsDropped - 2));

        if (shoulderRowsDropped > 0) {
            // Divide shoulderRowsDropped by 2 to account for jumping by 2 rows at a time
            stitchesPerRowJump = (shoulderStsWide / (shoulderRowsDropped / 2));
        } else {
            stitchesPerRowJump = shoulderStsWide;
        }

        for (int i = 0; i < shoulderStsWide; i++) {
            graphicArrayColumn(i, hiddenSquares, totalRows);
            if ((i + 1)%stitchesPerRowJump == 0) {
                hiddenSquares = Math.max(0, (hiddenSquares - 2));
            }
        }

    }

    private static void frontNeckArray(int neckStsWide, int neckDepthRows, int totalRows, int shoulderStsWide) {
        int hiddenSquares;
        int leftRightThirds = (int) Math.floor(neckStsWide / 3.0);
        int middleThird = neckStsWide - (2 * leftRightThirds);

        //ArrayList stitchDrops = figureOutStitchDropOrderOriginal(leftRightThirds);
        ArrayList<Integer> stitchDrops = figureOutStitchDropOrder(leftRightThirds, neckDepthRows);
        Log.i("leftthird neck", stitchDrops.toString());

        // Left third of neck section
        // Set initial hidden squares to show. Subtract 4 to allow for 4 squares at bottom.
        hiddenSquares = totalRows - (stitchDrops.size() * 2) - 4;

        // we need a counter to count the neck section columns
        int neckColCounter = 0;
        for (int i = 0; i < stitchDrops.size(); i++) {
            for (int j = 0; j < stitchDrops.get(i); j++) {
                // Since this is the second section (after the left shoulder, we need to add shoulderStsWide to neckColCounter
                graphicArrayColumn((shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
                neckColCounter++;
            }
            hiddenSquares = hiddenSquares + 2;
        }

        // middle third of neck
        for (int k = 0; k < middleThird; k++) {
            graphicArrayColumn((shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
            neckColCounter++;
        }

        // Subtract a hidden square for the first row addition (see graphic pg 21 of DMCH)
        hiddenSquares--;

        // right third of neck
        Collections.reverse(stitchDrops);
        for (int l = 0; l < stitchDrops.size(); l++) {
            int numStitches = (int) stitchDrops.get(l);
            for (int m = 0; m < numStitches; m++) {
                graphicArrayColumn((shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
                neckColCounter++;
            }
            hiddenSquares = hiddenSquares - 2;
        }
    }

    private static void rightShoulderArray(int shoulderRowsDropped, int shoulderStsWide, int totalRows, int neckStsWide) {
        int stitchesPerRowJump;
        int hiddenSquares = 0;
        boolean firstDropDone = false;

        if (shoulderRowsDropped > 0) {
            stitchesPerRowJump = (shoulderStsWide / (shoulderRowsDropped / 2));
        } else {
            stitchesPerRowJump = shoulderStsWide;
        }

        for (int i = 0; i < shoulderStsWide; i++) {
            // Since this section is right of the leftShoulder and Neck, we need to add those stsWide to i
            graphicArrayColumn((shoulderStsWide + neckStsWide + i), hiddenSquares, totalRows);
            if ((i + 1)%stitchesPerRowJump == 0) {
                if (firstDropDone) {
                    hiddenSquares = hiddenSquares + 2;
                } else {
                    hiddenSquares = hiddenSquares + 3;
                    firstDropDone = true;
                }
            }
        }
    }

    public static void frontNeckAndShoulders(Context context, LinearLayout leftShoulder_ll,
                                             LinearLayout frontNeck_ll, LinearLayout rightShoulder_ll,
                                             BodyMeasurement bodyMeasurement, Swatch swatch) {

        // [#1 Shoulder Width] * [swatch stitches per inch]
        int totalStsWide = (int) ((bodyMeasurement.getBodyShoulderWidth() +
                bodyMeasurement.getBodyShoulderWidthEase()) * swatch.getStsPerInch());

        // DMC pg 25 states "use half for neck opening", so half of what is left for each shoulder
        int shoulderStsWide = totalStsWide / 4;

        /* Since we use integer arithmetic above, we need to figure out the remaining stitches by
           subtracting what we used in both shoulders, thus [shoulderStsWide * 2].
          */
        int neckStsWide = totalStsWide - (shoulderStsWide * 2);

        // ([#4 Raglan depth] - [#3 armhole depth]) * [swatch rows per inch]
        // TODO - make sure this is never <0
        int shoulderRowsDropped = (int) (((bodyMeasurement.getBodyRaglanDepth() +
                bodyMeasurement.getBodyRaglanDepthEase()) -
                (bodyMeasurement.getBodyArmholeDepth() + bodyMeasurement.getBodyArmholeDepthEase())) *
                swatch.getRowsPerInch());

        // [#8 Neck depth] * [swatch rows per inch]
        int neckRowsDropped = (int) ((bodyMeasurement.getBodyNeckDepth() +
                bodyMeasurement.getBodyNeckDepthEase()) * swatch.getRowsPerInch());

        // helper to make graphic
        int totalGraphicRows;
        if (neckRowsDropped > shoulderRowsDropped) {
            totalGraphicRows = Math.max(0, neckRowsDropped) + 4;
        } else {
            totalGraphicRows = Math.max(0, shoulderRowsDropped) + 4;
        }

        // Create each of the three pieces
        // TODO - make sure we have valid numbers for graphic (use default? or somehow hide invalid graphic?)
        leftShoulderSection(context, leftShoulder_ll, shoulderRowsDropped,
                shoulderStsWide, totalGraphicRows);
        SweaterOutline.frontNeckSection(context, frontNeck_ll, neckStsWide, neckRowsDropped,
                totalGraphicRows);
        SweaterOutline.rightShoulderSection(context, rightShoulder_ll, shoulderRowsDropped,
                shoulderStsWide, totalGraphicRows);
    }

    private static void leftShoulderSection(Context context, LinearLayout leftShoulder_ll,
                                           int shoulderRowsDropped, int stitchesWide, int totalRows) {
        int stitchesPerRowJump;
        int hiddenSquares = Math.max(0, (shoulderRowsDropped - 2));

        if (shoulderRowsDropped > 0) {
            // Divide shoulderRowsDropped by 2 to account for jumping by 2 rows at a time
            stitchesPerRowJump = (stitchesWide / (shoulderRowsDropped / 2));
        } else {
            stitchesPerRowJump = stitchesWide;
        }

        for (int i = 0; i < stitchesWide; i++) {
            schematicColumn(context, leftShoulder_ll, hiddenSquares, totalRows, 0);
            if ((i + 1)%stitchesPerRowJump == 0) {
                hiddenSquares = Math.max(0, (hiddenSquares - 2));
            }
        }

    }

    private static void frontNeckSection(Context context, LinearLayout frontNeck_ll,
                                         int neckWidthStitches, int neckDepthRows, int totalRows) {
        int hiddenSquares;
        int leftRightThirds = (int) Math.floor(neckWidthStitches / 3.0);
        int middleThird = neckWidthStitches - (2 * leftRightThirds);

        //ArrayList stitchDrops = figureOutStitchDropOrderOriginal(leftRightThirds);
        ArrayList<Integer> stitchDrops = figureOutStitchDropOrder(leftRightThirds, neckDepthRows);
        Log.i("leftthird neck", stitchDrops.toString());

        // Left third of neck section
        // Set initial hidden squares to show. Subtract 4 to allow for 4 squares at bottom.
        hiddenSquares = totalRows - (stitchDrops.size() * 2) - 4;

        for (int i = 0; i < stitchDrops.size(); i++) {
            for (int j = 0; j < stitchDrops.get(i); j++) {
                schematicColumn(context, frontNeck_ll, hiddenSquares, totalRows, 1);
            }
            hiddenSquares = hiddenSquares + 2;
        }

        // middle third of neck
        for (int k = 0; k < middleThird; k++) {
            schematicColumn(context, frontNeck_ll, hiddenSquares, totalRows, 0);
        }

        // Subtract a hidden square for the first row addition (see graphic pg 21 of DMCH)
        hiddenSquares--;

        // right third of neck
        Collections.reverse(stitchDrops);
        for (int l = 0; l < stitchDrops.size(); l++) {
            int numStitches = (int) stitchDrops.get(l);
            for (int m = 0; m < numStitches; m++) {
                schematicColumn(context, frontNeck_ll, hiddenSquares, totalRows, 1);
            }
            hiddenSquares = hiddenSquares - 2;
        }
    }

    private static void rightShoulderSection(Context context, LinearLayout rightShoulder_ll,
                                            int shoulderRowsDropped, int stitchesWide, int totalRows) {
        int stitchesPerRowJump;
        int hiddenSquares = 0;
        boolean firstDropDone = false;

        if (shoulderRowsDropped > 0) {
            stitchesPerRowJump = (stitchesWide / (shoulderRowsDropped / 2));
        } else {
            stitchesPerRowJump = stitchesWide;
        }

        for (int i = 0; i < stitchesWide; i++) {
            schematicColumn(context, rightShoulder_ll, hiddenSquares, totalRows, 0);
            if ((i + 1)%stitchesPerRowJump == 0) {
                if (firstDropDone) {
                    hiddenSquares = hiddenSquares + 2;
                } else {
                    hiddenSquares = hiddenSquares + 3;
                    firstDropDone = true;
                }
            }
        }

    }

    private static void graphicArrayColumn(int columnNumber, int hiddenSquares, int totalSquares) {
        for (int i = 0; i < totalSquares; i++) {
            if (i < hiddenSquares) {
                graphicArray[columnNumber][i] = false;
            } else {
                graphicArray[columnNumber][i] = true;
            }
        }
    }

    private static void schematicColumn(Context context, LinearLayout section_ll,
                                        int hiddenSquares, int totalSquares, int squareColor) {
        LinearLayout ll = new LinearLayout(context);
        ll.setOrientation(LinearLayout.VERTICAL);

        ViewGroup.LayoutParams LLParams = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        ll.setLayoutParams(LLParams);

        section_ll.addView(ll);

        for (int i = 0; i < totalSquares; i++) {
            if (i < hiddenSquares) {
                addSquareOld(true, context, ll, squareColor);
            } else {
                addSquareOld(false, context, ll, squareColor);
            }
        }
    }

    private static void addSquareOld(boolean hidden, Context context, LinearLayout ll, int squareColor) {
        ImageView image = new ImageView(context);

        switch (squareColor) {
            case 0:
                //Drawable dr = new SquareWithColor(themeColors);
                //Bitmap bitmap = ((BitmapDrawable) dr).getBitmap();
                // Scale it to 50 x 50
                //Drawable d = new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(bitmap, 50, 50, true));
                // Set your new, scaled drawable "d"
                //image.setBackground(d);

                image.setBackgroundResource(imageResourceBlack);
                break;
            case 1:
                image.setBackgroundResource(imageResourceRed);
                break;
            default:
                image.setBackgroundResource(imageResourceBlack);
                break;
        }

        if (hidden) {
            image.setVisibility(View.INVISIBLE);  // make image invisible
        }
        ll.addView(image);
    }

    private static ArrayList figureOutStitchDropOrder(int stitchesToDrop, int rowsToDropOver) {
        int stitchesLeft = stitchesToDrop;
        int currentHighestDrop = 0;
        ArrayList<Integer> stitchDrops = new ArrayList<Integer>();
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
        Log.i("stitchDrops: ", "factorRows is " + factorRowsPerStitchDropItem);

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

    private static double avgStsToDropPerRow(int stitchesToDrop, int rowsToDropOver) {
        return ((double) stitchesToDrop) / ((double) rowsToDropOver);
    }

    private static int rowsPerStitchDropItem(int stitchDropArrayLen, int rowsToDropOver) {
        return rowsToDropOver / stitchDropArrayLen;
    }

    public static void armholeDecrease(Context context, LinearLayout ll,
                                       int stitchesToDrop, int rowsPerInch) {
        // from DMCH: drop stitches over 1.5 inches
        Double exactRowsToDropOverCalc = rowsPerInch * 1.5;
        int rowsToDropOver = exactRowsToDropOverCalc.intValue();

        ArrayList<Integer> stitchDrops = figureOutStitchDropOrder(stitchesToDrop, rowsToDropOver);
        int factorRowsPerStitchDropItem = rowsPerStitchDropItem(stitchDrops.size(), rowsToDropOver);

        // add one full length columns plus 10 squares to allow for padding graphic on top and bottom
        int totalRows = (stitchDrops.size() * 2 * factorRowsPerStitchDropItem) + 18;
        schematicColumn(context, ll, 0, totalRows, 0);

        // set initial hidden squares to show to push curve down on graphic
        int hiddenSquares = 10;

        for (int i = 0; i < stitchDrops.size(); i++) {
            for (int j = 0; j < (stitchDrops.get(i)); j++) {
                schematicColumn(context, ll, hiddenSquares, totalRows, 0);
            }
            hiddenSquares = hiddenSquares + (2 * factorRowsPerStitchDropItem);
        }
    }

    public static void backNeck() {
        // TODO - figure out how this works

    }
}
