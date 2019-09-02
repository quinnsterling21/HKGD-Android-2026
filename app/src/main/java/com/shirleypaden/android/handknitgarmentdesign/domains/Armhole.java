package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;

public class Armhole extends Sweater implements Parcelable {
    public Armhole(Project project) {
        boolean[][] combinedGraphicArray;
        boolean[][] armholeGraphicArrayRight;
        boolean[][] armholeGraphicArrayLeft;
        boolean[][] middleBlankCols;

        // How many blank columns do we want for padding on the high/middle side of the graphic?
        int paddingColumns = 4;
        // How many rows do we want as padding at the top (will only be shown on the left full columns?
        int paddingRows = 0;

        ArrayList<Integer> stitchDrops = armholeStitchDropsArrayList(project);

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
        middleBlankCols = new boolean[numBlankCols][graphicRows];
        combinedGraphicArray = new boolean[graphicCols + numBlankCols + graphicCols][graphicRows];

        // Set up middle blank columns
        for (int i = 0; i < numBlankCols; i++) {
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

        booleanGraphicArray = combinedGraphicArray;

        int stsShown = 0;
        int totalRows = booleanGraphicArray[0].length;
        for (int i = 0; i < booleanGraphicArray.length; i++) {
            // Count the visible squares (sts) along the bottom row
            if (booleanGraphicArray[i][totalRows - 1]) {
                stsShown += 1;
            }
        }
        // Start with sts in the bust and figure out what we removed
        double measBust = (project.getBodyChestBust() + project.getBodyChestBustEase()) / 2.0;
        double stsBustUnrounded = measBust * project.getSwStsPerInch();
        int stsBust = 0;

        if (isStitchCountEvenBody(project)) {
            // Make sure totalStsWide is even
            stsBust = (int) roundToNearestEven(stsBustUnrounded);
        } else {
            // Make sure totalStsWide is odd
            stsBust = (int) roundToNearestOdd(stsBustUnrounded);
        }
        // Add the selvedge sts
        int selvSts = project.getSwSelvedgeSts();
        stsBust += selvSts;
        // Add the label
        int removedCols = stsBust - stsShown;

        // Store this to be used in work even label later
        totalArmholeRows = (int) roundToNearestEven((project.getBodyArmholeDepth() + project.getBodyArmholeDepthEase()) * project.getSwRowsPerInch());

        setGraphicVisualValues(removedCols, selvSts);
    }

    @Override
    public void createStitchColumnCountTextviewsAdder(Context context, int sqSizeInPixels) {
        boolean emptyCol;
        int startCol = 0;
        int endCol = 0;

        // Find the start and end of the gap
        for (int i = 0; i < booleanGraphicArray.length; i++) {
            emptyCol = true;
            for (int j = 0; j < booleanGraphicArray[0].length; j++) {
                // Loop through every row in the column, and if we hit a true then set emptyCol to false and break out
                if (booleanGraphicArray[i][j]) {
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

        // Add the removed column count in the middle of the gap
        addShelfTextViewMiddleCols(context, sqSizeInPixels, startCol, endCol - startCol + 1,
                (booleanGraphicArray[0].length + 1) / 2, booleanGraphicArray[0].length, "" + removedMiddleCols);

        /**************************************
         * Add the work even label at the top *
         **************************************/
        // First find where the initial bind off is
        int maxGraphicDepth = 0;
        for (int col = 0; col < booleanGraphicArray.length; col++) {
            for (int row = 0; row < booleanGraphicArray[0].length; row++) {
                if (booleanGraphicArray[col][row]) {
                    if (row > maxGraphicDepth) {
                        maxGraphicDepth = row;
                    }
                    break;
                }
            }
        }
        // We subtract 2 from the max depth here because we always have two non-visible rows at the top of the graphic for padding.
        maxGraphicDepth -= 2;

        // Finally subtract the number of rows that we have in the graphic for the armhole shaping.
        int rowsToShowInLabel = totalArmholeRows - maxGraphicDepth;

        // Add the label
        addWorkEvenLabel(context, sqSizeInPixels, rowsToShowInLabel);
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
        out.writeInt(maxHeight);
        out.writeInt(rowStartOffset);
        out.writeIntArray(topOfGraphic);
        out.writeInt(topRowOfGraphic);
        out.writeInt(leftSideFinalColumn);
        out.writeInt(removedMiddleCols);
        out.writeInt(totalArmholeRows);
    }

    // This is used to regenerate the Armhole object. All Parcelables must have a CREATOR that
    // implements these two methods
    public static final Parcelable.Creator<Armhole> CREATOR = new Parcelable.Creator<Armhole>() {
        public Armhole createFromParcel(Parcel in) {
            return new Armhole(in);
        }

        public Armhole[] newArray(int size) {
            return new Armhole[size];
        }
    };

    // Constructor that takes a Parcel and gives you an object populated with it's values
    private Armhole(Parcel in) {
        int numberOfColumns = in.readInt();
        int numberOfRows = in.readInt();
        booleanGraphicArray = new boolean[numberOfColumns][numberOfRows];
        for (int i = 0; i < numberOfColumns; i++) {
            booleanGraphicArray[i] = in.createBooleanArray();
        }
        maxHeight = in.readInt();
        rowStartOffset = in.readInt();
        topOfGraphic = in.createIntArray();
        topRowOfGraphic = in.readInt();
        leftSideFinalColumn = in.readInt();
        removedMiddleCols = in.readInt();
        totalArmholeRows = in.readInt();
    }
}
