package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.Collections;

public class FrontNeckVneck extends FrontNeck {

    /* public FrontNeckVneck(Project project, int sqSizeInPixels, Context context, View rootView) {
        frontNeckAndShouldersGraphicArray = frontNeckAndShouldersArray(project);
        createGraphics(frontNeckAndShouldersGraphicArray, sqSizeInPixels, context, rootView);
    } */

    public FrontNeckVneck(Project project) {
        createFrontNeckBooleanArray(project);
    }

    public void frontNeckArray(Project project, int neckStsWide, int neckDepthRows, int totalRows, int shoulderStsWide) {
        int hiddenSquares;
        // Set an initial middle bind-off
        int middleBindOff = 1;
        int leftRightSides;

        if (neckStsWide % 2 == 0) {
            // Even count, so add one more to make sure everything stays even
            middleBindOff++;
        }

        leftRightSides = neckStsWide - middleBindOff;

        // Leave 1/2" of row gauge at the top, rounded to nearest even (and add the 2 that are
        //  hidden already, and subtract 1 as per Mari's examples)
        //int rowsToLeaveAtTop = 5 + 2;
        int rowsToLeaveAtTop = (int) roundToNearestEven(0.5 * project.getSwRowsPerInch()) + 1;
        int usableNeckDepthRows = neckDepthRows - rowsToLeaveAtTop + 2; // Testing - all of the testing showed we needed 2 more rows in the neck rows dropped, so going to add here

        ArrayList<Integer> stitchDrops = stitchDropOrderFrontNeck(usableNeckDepthRows, leftRightSides);

        // The middle bind off is whatever is left after dropping all of the stitchDrops stitches twice
        int sumOfStitchDrops = 0;
        for (int sts : stitchDrops) {
            sumOfStitchDrops += sts;
        }
        middleBindOff = neckStsWide - (2 * sumOfStitchDrops);

        // Left slope
        // Set initial hidden squares to show. Subtract bottomPadding value to allow for <bottomPadding> squares at bottom.
        hiddenSquares = rowsToLeaveAtTop;
        // We need a counter to count the neck section columns
        int neckColCounter = 0;
        for (int i = 0; i < stitchDrops.size(); i++) {
            if (stitchDrops.get(i) > 0) {
                for (int j = 0; j < stitchDrops.get(i); j++) {
                    // Since this is the second section (after the left shoulder, we need to add shoulderStsWide to neckColCounter
                    graphicArrayColumn(booleanGraphicArray, (shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
                    neckColCounter++;
                }
            }
            hiddenSquares = hiddenSquares + 2;
        }

        // Middle part of neck
        for (int k = 0; k < middleBindOff; k++) {
            graphicArrayColumn(booleanGraphicArray, (shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
            neckColCounter++;
        }

        // Subtract 3 hidden squares for the first row addition (see graphic pg 21 of DMCH)
        hiddenSquares = hiddenSquares - 3;

        // right third of neck
        Collections.reverse(stitchDrops);
        for (int l = 0; l < stitchDrops.size(); l++) {
            if (stitchDrops.get(l) > 0) {
                for (int m = 0; m < stitchDrops.get(l); m++) {
                    graphicArrayColumn(booleanGraphicArray, (shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
                    neckColCounter++;
                }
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
            if (i == (totalDropsPerSide - 1)) {
                // Figure out how many stitches are in the drops array so far
                int sumOfStitchDrops = 0;
                for (int sts : stitchDrops) {
                    sumOfStitchDrops += sts;
                }
                // Add the remaining sts in the last drop
                int finalSts = Math.max(0, totalStsDroppedPerSide - sumOfStitchDrops);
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

        return stitchDrops;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    // Write object's data to the Parcel
    @Override
    public void writeToParcel(Parcel out, int flags) {
        int numberOfColumns = booleanGraphicArray.length;
        int numberOfRows = booleanGraphicArray[0].length;
        out.writeInt(numberOfColumns); // save number of arrays
        out.writeInt(numberOfRows);
        for (int i = 0; i < numberOfColumns; i++) {
            out.writeBooleanArray(booleanGraphicArray[i]);
        }
        out.writeInt(rowStartOffset);
    }

    // This is used to regenerate the FrontNeckVneck object. All Parcelables must have a CREATOR that
    // implements these two methods
    public static final Parcelable.Creator<FrontNeckVneck> CREATOR = new Parcelable.Creator<FrontNeckVneck>() {
        public FrontNeckVneck createFromParcel(Parcel in) {
            return new FrontNeckVneck(in);
        }

        public FrontNeckVneck[] newArray(int size) {
            return new FrontNeckVneck[size];
        }
    };

    // Constructor that takes a Parcel and gives you an object populated with it's values
    private FrontNeckVneck(Parcel in) {
        int numberOfColumns = in.readInt();
        int numberOfRows = in.readInt();
        booleanGraphicArray = new boolean[numberOfColumns][numberOfRows];
        for (int i = 0; i < numberOfColumns; i++) {
            booleanGraphicArray[i] = in.createBooleanArray();
        }
        rowStartOffset = in.readInt();
    }
}
