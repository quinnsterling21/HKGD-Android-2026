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
    private static int imageResourceBlack = R.drawable.square_black;
    private static int imageResourceRed = R.drawable.square_red;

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
        SweaterOutline.leftShoulderSection(context, leftShoulder_ll, shoulderRowsDropped,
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
            schematicColumn(context, leftShoulder_ll, hiddenSquares, totalRows - hiddenSquares, 0);
            if ((i + 1)%stitchesPerRowJump == 0) {
                hiddenSquares = Math.max(0, (hiddenSquares - 2));
            }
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
            schematicColumn(context, rightShoulder_ll, hiddenSquares, totalRows - hiddenSquares, 0);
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

    private static void schematicColumn(Context context, LinearLayout section_ll,
                                        int numberOfHiddenSquares, int numberOfShownSquares, int squareColor) {
        LinearLayout ll = new LinearLayout(context);
        ll.setOrientation(LinearLayout.VERTICAL);

        ViewGroup.LayoutParams LLParams = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        ll.setLayoutParams(LLParams);

        section_ll.addView(ll);

        for (int i = 0; i < numberOfHiddenSquares + numberOfShownSquares; i++) {
            if (i < numberOfHiddenSquares) {
                addSquare(true, context, ll, squareColor);
            } else {
                addSquare(false, context, ll, squareColor);
            }
        }
    }

    private static void addSquare(boolean hidden, Context context, LinearLayout ll, int squareColor) {
        ImageView image = new ImageView(context);

        switch (squareColor) {
            case 0:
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
                //schematicColumn(context, frontNeck_ll, 4 + (i * 2), totalRows - (4 + (i * 2)));
                schematicColumn(context, frontNeck_ll, hiddenSquares, totalRows - hiddenSquares, 1);
            }
            hiddenSquares = hiddenSquares + 2;
        }

        // middle third of neck
        for (int k = 0; k < middleThird; k++) {
            schematicColumn(context, frontNeck_ll, hiddenSquares, totalRows - hiddenSquares, 0);
        }

        // Subtract a hidden square for the first row addition (see graphic pg 21 of DMCH)
        hiddenSquares--;

        // right third of neck
        Collections.reverse(stitchDrops);
        for (int l = 0; l < stitchDrops.size(); l++) {
            int numStitches = (int) stitchDrops.get(l);
            for (int m = 0; m < numStitches; m++) {
                schematicColumn(context, frontNeck_ll, hiddenSquares, totalRows - hiddenSquares, 1);
            }
            hiddenSquares = hiddenSquares - 2;
        }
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
                                       int stitchesToDrop, int stsPerInch, int rowsPerInch) {
        int hiddenSquares;
        int shownSquares;

        // from DMCH: drop stitches over 1.5 inches
        Double totalRowsCalc = rowsPerInch * 1.5;
        int rowsToDropOver = totalRowsCalc.intValue();
        //Log.i("SweaterOutline double: ", totalRowsCalc.toString());
        //Log.i("SweaterOutline int: ", totalRows + "");

        ArrayList<Integer> stitchDrops = figureOutStitchDropOrder(stitchesToDrop, rowsToDropOver);
        //Log.i("StitchDrops array: ", stitchDrops.toString());
        int factorRowsPerStitchDropItem = rowsPerStitchDropItem(stitchDrops.size(), rowsToDropOver);

        // add one full length columns plus 10 squares to allow for padding graphic on top and bottom
        schematicColumn(context, ll, 0, (stitchDrops.size() * 2 * factorRowsPerStitchDropItem) + 5, 0);

        // set initial hidden squares to show
        hiddenSquares = 5;
        shownSquares = stitchDrops.size() * 2 * factorRowsPerStitchDropItem;

        for (int i = 0; i < stitchDrops.size(); i++) {
            for (int j = 0; j < (stitchDrops.get(i)); j++) {
                // add 5 to each to allow showing of full length column and the final stitch drop
                schematicColumn(context, ll, hiddenSquares, shownSquares, 0);
            }
            hiddenSquares = hiddenSquares + (2 * factorRowsPerStitchDropItem);
            shownSquares = shownSquares - (2 * factorRowsPerStitchDropItem);
        }
    }

    public static void backNeck() {
        // TODO - figure out how this works

    }
}
