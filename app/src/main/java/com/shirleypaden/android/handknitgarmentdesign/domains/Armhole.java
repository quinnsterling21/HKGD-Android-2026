package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Collections;

public class Armhole extends SweaterOutline {
    boolean[][] armholeGraphicArray;

    public Armhole(Project project, int sqSizeInPixels, String viewName, Context context, View rootView) {
        armholeGraphicArray = armholeArray(project);
        createGraphic(armholeGraphicArray, sqSizeInPixels, viewName, context, rootView);
    }

    public static boolean[][] armholeArray(Project project) {
        boolean combinedGraphicArray[][];
        boolean armholeGraphicArrayRight[][];
        boolean armholeGraphicArrayLeft[][];
        boolean middleBlankCols[][];
        int middleColCount = 6;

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

    @Override
    public void addStitchColumnCountTextviews(boolean[][] graphicArray, Context context, int sqSizeInPixels,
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
}
