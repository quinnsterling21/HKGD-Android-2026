package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;

public class Armhole extends Sweater implements Parcelable {
    private int maxHeight = 1000;
    int[] topOfGraphic;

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

        // Set the top edge of the graphic
        setTopEdgeOfGraphic(combinedGraphicArray);

        int cols = combinedGraphicArray.length;
        int rows = combinedGraphicArray[0].length;

        // This array stores the row at which we have the first true (shown square) for each column
        topOfGraphic = new int[cols];

        // Find the top edge of the graphic
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                // Find the first square that is true
                if (combinedGraphicArray[i][j]) {
                    topOfGraphic[i] = j;
                    if (j < maxHeight) {
                        maxHeight = j;
                    }
                    break;
                }
            }
        }

        booleanGraphicArray = combinedGraphicArray;
        setLeftSideFinalColumn();
    }

    @Override
    public void createStitchColumnCountTextviews(boolean[][] graphicArray, Context context, int sqSizeInPixels) {
        int rows = graphicArray[0].length;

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

        // Put textviews where we have at least 1 columns wide
        int squaresWide;
        for (int i = 0; i < listOfShelves.size(); i++) {
            squaresWide = listOfShelves.get(i)[1] - listOfShelves.get(i)[0];
            // Set minimum column squares wide to show the column count textview
            if (squaresWide > 0) {
                // Add shelf textview with the width
                addShelfTextView(context, sqSizeInPixels, listOfShelves.get(i)[0], squaresWide,
                        listOfShelves.get(i)[2], rows, squaresWide);
            }
        }
    }

    /*@Override
    public String getSquareCode(boolean[][] graphicArray, int col, int row,
                                 int invertedRowNum, int centerColumnOffset) {
        String squareLabel = "";

        // Check left side
        if (col == ((graphicArray.length + numBlankCols) / 2)) {
            // This is the column that is on the left side of the right-hand armhole graphic, so we want it to start with a 0
            squareLabel += "0";
        } else if ((col - 1) < 0 || !graphicArray[col - 1][row]) {
            // left edge is red
            squareLabel += "r";
        } else if (graphicArray[col - 1][row]) {
            // left edge is 0 (nothing, i.e. blank)
            squareLabel += "0";
        }

        // Check top side
        if (row == maxHeight) {
            // top edge is empty
            squareLabel += "0";
        } else if ((row - 1) < 0 || !graphicArray[col][row - 1]) {
            // top edge is red
            squareLabel += "r";
        } else if (graphicArray[col][row - 1]) {
            // top edge is black
            squareLabel += "b";
        }

        // Check right side
        if (col == ((graphicArray.length - numBlankCols) / 2) - 1) {
            // This is the column that is on the right side of the left-hand armhole graphic, so we want it to end with a 0
            squareLabel += "0";
        } else if ((col + 1) > (graphicArray.length - 1) || !graphicArray[col + 1][row]) {
            // right edge is red
            squareLabel += "r";
        } else if (graphicArray[col + 1][row]) {
            // right edge is black
            squareLabel += "b";
        }

        // Use (col + 1) here since col starts at 0 and we want to consider the first column as 1
        if (((invertedRowNum + 1) % 10 == 0 && ((col + 1) - centerColumnOffset) % 10 == 0) && (squareLabel.equals("rbb") || squareLabel.equals("0bb"))) {
            // We need the top of this row to be thick, and the right side to be thick
            squareLabel += "_tb";
        } else if ((invertedRowNum + 1) % 10 == 0 &&
                (squareLabel.equals("rbr") ||
                        squareLabel.equals("rbb") ||
                        squareLabel.equals("0br") ||
                        squareLabel.equals("0bb") ||
                        squareLabel.equals("0b0"))) {
            // We need the top of this row to be thick
            squareLabel += "_tt";
        } else if (((col + 1) - centerColumnOffset) % 10 == 0 &&
                (squareLabel.equals("rrb") ||
                        squareLabel.equals("rbb") ||
                        squareLabel.equals("0rb") ||
                        squareLabel.equals("0bb") ||
                        squareLabel.equals("00b") ||
                        squareLabel.equals("r0b"))) {
            // We need the right side to be thick
            squareLabel += "_tr";
        }

        return squareLabel;
    }*/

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
    }
}
