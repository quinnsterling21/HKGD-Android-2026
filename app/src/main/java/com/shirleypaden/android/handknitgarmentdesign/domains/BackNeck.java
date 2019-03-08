package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.Collections;

public class BackNeck extends Sweater {
    private boolean[][] backNeckAndShouldersGraphicArray;
    int bottomPadding = 4;

    /*public BackNeck(Project project, int sqSizeInPixels, Context context, View rootView) {
        backNeckAndShouldersGraphicArray = backNeckAndShouldersArray(project);
        //outputGraphicToLogcat(backNeckAndShouldersGraphicArray[0].length, backNeckAndShouldersGraphicArray.length, backNeckAndShouldersGraphicArray);
        createGraphics(backNeckAndShouldersGraphicArray, sqSizeInPixels, context, rootView);
    } */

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

    public BackNeck(Project project) {
    //private boolean[][] backNeckAndShouldersArray(Project project) {
        // Use one-half initial bind off method (pg 78 of Knitwear Design Workshop)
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

        // [3/4 inch] * [swatch rows per inch]
        // From pg 80 of KDW, "shape the back neck over 3/4", using the one-half initial bind-off method"
        int neckRowsDropped = ((int) Math.round(0.75 * project.getSwRowsPerInch())) - 1;

        // helper to make graphic
        int totalGraphicRows;
        if (neckRowsDropped > shoulderRowsDropped) {
            totalGraphicRows = Math.max(0, neckRowsDropped) + bottomPadding + 1;
        } else {
            totalGraphicRows = Math.max(0, shoulderRowsDropped) + bottomPadding + 1;
        }

        // Create 2D array that contains the hidden and shown squares for the graphic
        backNeckAndShouldersGraphicArray = new boolean[(shoulderStsWide * 2) + neckStsWide][totalGraphicRows];

        // Determine if we have a shaped shoulder
        String shoulderShaping = project.getBodyShoulderType();
        boolean shaped = shoulderShaping.equals("Shaped");

        // Create the combined array of the 3 parts
        leftShoulderArray(shaped, shoulderRowsDropped, shoulderStsWide, totalGraphicRows,
                backNeckAndShouldersGraphicArray);
        backNeckArray(neckStsWide, neckRowsDropped, totalGraphicRows, shoulderStsWide);
        rightShoulderArray(shaped, shoulderRowsDropped, shoulderStsWide, totalGraphicRows, neckStsWide,
                backNeckAndShouldersGraphicArray);

        booleanGraphicArray = backNeckAndShouldersGraphicArray;
    }

    private void backNeckArray(int neckStsWide, int neckDepthRows, int totalRows, int shoulderStsWide) {
        if (neckDepthRows == 1) {
            // left, right, and middle part of neck all at once
            int hiddenSquares = 0;
            int neckColCounter = 0;
            // Look at hidden squares in last left shoulder column, and make it one more
            while (!backNeckAndShouldersGraphicArray[shoulderStsWide - 1][hiddenSquares]) {
                // We use hiddenSquares count here as a proxy for a counter
                // Find hidden squares in last column of left shoulder
                hiddenSquares++;
            }
            // Add one more hidden square, as we need to start the back neck drop one below the last left shoulder column
            hiddenSquares++;
            // Add all of the neck squares at one level
            for (int i = 0; i < neckStsWide; i++) {
                graphicArrayColumn(backNeckAndShouldersGraphicArray, (shoulderStsWide + neckColCounter), hiddenSquares, totalRows);
                neckColCounter++;
            }
        } else {
            int hiddenSquares = 0;
            // int leftRightQuarters = (int) Math.floor(neckStsWide / 4.0);
            // int middleHalf = neckStsWide - (2 * leftRightQuarters);

            int middleHalf;
            if (neckStsWide % 2 == 0) {
                // neckStsWide is even, so middleHalf must also be even
                middleHalf = (int) roundToNearestEven(((double) neckStsWide / 2.0));
            } else {
                // neckStsWide is odd, so middleHalf must also be odd
                middleHalf = (int) roundToNearestOdd(((double) neckStsWide / 2.0));
            }
            int leftRightQuarters = (neckStsWide - middleHalf) / 2;

            ArrayList<Integer> stitchDrops = figureOutLinearStitchDropOrder(leftRightQuarters, neckDepthRows);

            // Left quarter of neck section
            // Look at hidden squares in last left shoulder column, and make it one more
            while (!backNeckAndShouldersGraphicArray[shoulderStsWide - 1][hiddenSquares]) {
                // We use hiddenSquares count here as a proxy for a counter
                // Find hidden squares in last column of left shoulder
                hiddenSquares++;
            }
            // Add one more hidden square, as we need to start the back neck drop one below the last left shoulder column
            hiddenSquares++;
            // A catchall to prevent array out of range
            if (hiddenSquares > backNeckAndShouldersGraphicArray[shoulderStsWide - 1].length) {
                hiddenSquares = backNeckAndShouldersGraphicArray[shoulderStsWide - 1].length;
            }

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

    // This is used to regenerate the BackNeck object. All Parcelables must have a CREATOR that
    // implements these two methods
    public static final Parcelable.Creator<BackNeck> CREATOR = new Parcelable.Creator<BackNeck>() {
        public BackNeck createFromParcel(Parcel in) {
            return new BackNeck(in);
        }

        public BackNeck[] newArray(int size) {
            return new BackNeck[size];
        }
    };

    // Constructor that takes a Parcel and gives you an object populated with it's values
    private BackNeck(Parcel in) {
        int numberOfColumns = in.readInt();
        int numberOfRows = in.readInt();
        booleanGraphicArray = new boolean[numberOfColumns][numberOfRows];
        for (int i = 0; i < numberOfColumns; i++) {
            booleanGraphicArray[i] = in.createBooleanArray();
        }
        rowStartOffset = in.readInt();
    }
}
