package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.TextViewCompat;

import com.shirleypaden.android.handknitgarmentdesign.R;
import com.shirleypaden.android.handknitgarmentdesign.customclasses.SquareItem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/**
 * Created by johnkennedy on 3/2/17.
 */

public class Sweater extends AppCompatActivity implements Parcelable {
    public ArrayList<SquareItem> visibleGraphicSquares = new ArrayList<>();
    public ArrayList<TextView> rowLabels =  new ArrayList<>();
    public ArrayList<TextView> columnLabels = new ArrayList<>();
    public boolean[][] booleanGraphicArray;
    public int[] topOfGraphic;
    public int maxHeight = 1000;

    // Set the number of columns in the middle of the graphic, separating the left and right sides. Must be even!
    public final int numBlankCols = 4;
    // In the double and single taper, we remove a lot of the middle columns. This is the count of those.
    public int removedMiddleCols = -1;
    // This is the left inside edge of middle of the single and double taper graphic and lower body graphic.
    public int leftSideFinalColumn = -1;
    // This is the value that lets us start the first row number higher up on the graphic, perhaps in row 4
    public int rowStartOffset;
    public int topRowOfGraphic = -1;
    // This is a key for us to know if the bottom of the graphic is red (and should have the cast-on text). This is for the tapers and the sleeve.
    boolean bottomEdgeRed = false;
    // This tells us if we want to display the row numbers outside of the graphic
    boolean displayOutboard = false;
    // This variable is for label displaying the selvedge sts count later after we no longer have the project available
    public int selvSts = 0;
    // This variable is for label displaying the work even label for the armhole later after we no longer have the project available
    public int totalArmholeRows = -1;

    public Sweater() {
        // Empty constructor
    }

    public void createGraphics(int sqSizeInPixels, Context context) {
        setRowStartOffset(booleanGraphicArray);

        // Add main graphic squares
        addMainGraphicSquares(booleanGraphicArray, sqSizeInPixels, context);

        // Now add all of the stitch (column) count numbers
        createStitchColumnCountTextviews(booleanGraphicArray, context, sqSizeInPixels);
    }

    public void setRowStartOffset(boolean[][] graphicArray) {
        this.rowStartOffset = 2;
    }

    public void addMainGraphicSquares(boolean[][] graphicArray, int sqSizeInPixels, Context context) {
        int cols = graphicArray.length;
        int rows = graphicArray[0].length;
        int invertedRowNum;
        int leftMargin;
        int topMargin;
        int viewId;

        String[][] edges; // {widths, colors}

        // Figure out how to center the thick lines.  We don't want a thick line in the center, but offset 5 cols from the center
        int centerColumnOffset = (graphicArray.length / 2) - 5;
        centerColumnOffset = centerColumnOffset % 10;
        SquareItem squareItem;

        for (int col = 0; col < cols; col++) {
            leftMargin = (col + 1) * sqSizeInPixels; // The +1 here is to pad by one square on the left side so we can put the row number there if we want.
            for (int row = 0; row < rows; row++) {
                topMargin = row * sqSizeInPixels;
                // Calculate the row number starting at the bottom of the graphic (invert the number)
                invertedRowNum = rows - row;
                // Add a NON-blank square since this is part of the graphic
                if (graphicArray[col][row]) {
                    // Get edge widths and colors
                    edges = getSquareEdges(graphicArray, col, row, invertedRowNum, centerColumnOffset);

                    // Add the square item
                    squareItem = new SquareItem(new Point(leftMargin, topMargin), edges[0], edges[1], sqSizeInPixels);
                    visibleGraphicSquares.add(squareItem);

                    // Add the row number if needed
                    addRowNumber(context, edges[1], invertedRowNum - 1, col, cols, sqSizeInPixels, leftMargin, topMargin);
                }
            }
        }
    }

    public String[][] getSquareEdges(boolean[][] graphicArray, int col, int row,
                            int invertedRowNum, int centerColumnOffset) {
        // Initialize default arrays for our colors and thicknesses of each side of our square
        String[] widths = {"none", "none", "none", "none"};
        String[] colors = {"clear", "clear", "clear", "clear"};

        // Check left side
        if (leftSideFinalColumn > -1 && col == (leftSideFinalColumn + numBlankCols)) {
            // This is specifically for the left edge of the right half of the taper and of the armhole shaping graphic
            widths[0] = "thin";
            colors[0] = "gray";
        } else if ((col - 1) < 0 || !graphicArray[col - 1][row]) {
            // left edge is red
            widths[0] = "normal";
            colors[0] = "red";
        } else if (graphicArray[col - 1][row]) {
            // left edge is 0 (nothing, i.e. blank)
            widths[0] = "none";
            colors[0] = "clear";
        }

        // Check top side
        if (topRowOfGraphic > -1 && leftSideFinalColumn > -1 && row == topRowOfGraphic) {
            // Top edge is gray
            widths[1] = "thin";
            colors[1] = "gray";
        } else if ((row - 1) < 0 || !graphicArray[col][row - 1]) {
            // top edge is red
            widths[1] = "normal";
            colors[1] = "red";
        } else if (graphicArray[col][row - 1]) {
            // top edge is black
            widths[1] = "normal";
            colors[1] = "black";
        }

        // Check right side
        if (leftSideFinalColumn > -1 && col == (leftSideFinalColumn - 1)) {
            // Right edge is gray. This is specifically for the right edge of the left section of the armhole shaping and taper graphics
            widths[2] = "thin";
            colors[2] = "gray";
        } else if ((col + 1) > (graphicArray.length - 1) || !graphicArray[col + 1][row]) {
            // right edge is red
            widths[2] = "normal";
            colors[2] = "red";
        } else if (graphicArray[col + 1][row]) {
            // right edge is black
            widths[2] = "normal";
            colors[2] = "black";
        }

        // Bottom side
        if (invertedRowNum == 1 && !bottomEdgeRed) {
            // This is a bottom edge, so let's set it to gray (most graphics)
            widths[3] = "thin";
            colors[3] = "gray";
        } else if (invertedRowNum == 1) {
            // This is a bottom edge that is red (tapers and sleeve)
            widths[3] = "normal";
            colors[3] = "red";
        } else if (((row + 1) < graphicArray[0].length) && !booleanGraphicArray[col][row + 1]) {
            // bottom edge is red
            widths[3] = "normal";
            colors[3] = "red";
        }

        // Figure out where we need thick black lines
        // Use (col + 1) here since col starts at 0 and we want to consider the first column as 1
        if (((invertedRowNum) % 10 == 0 && ((col + 1) - centerColumnOffset) % 10 == 0) && (colors[1].equals("black") && colors[2].equals("black"))) {
            // We need the top of this row to be thick, and the right side to be thick
            widths[1] = "thick";
            widths[2] = "thick";
        } else if ((invertedRowNum) % 10 == 0 && (colors[1].equals("black"))) {
            // We need the top of this row to be thick
            widths[1] = "thick";
        } else if (((col + 1) - centerColumnOffset) % 10 == 0 && (colors[2].equals("black"))) {
            // We need the right side to be thick
            widths[2] = "thick";
        }

        String[][] edges = {widths, colors};

        return edges;
    }

    public void addRowNumber(Context context, String[] colors, int rowNum, int colNum, int totalCols,
                             int sqSizeInPixels, int leftMargin, int topMargin) {
        // Now add the row number containing textview where appropriate
        /* NOTE:
         * Odd numbered row numbers are on the right side, and even row numbers are on the left side
         */
        // Flag to tell if we are on the left half of the graphic image or not
        boolean leftSide = totalCols / 2 > colNum;
        int actualRowNum = rowNum - (rowStartOffset - 2);
        if (colors[0].equals("red") &&
                leftSide &&
                actualRowNum % 2 == 0 &&
                actualRowNum > 0) {
            // We have a square that we want the number to align its left edge to (a left side row number to display)
            AppCompatTextView textView = new AppCompatTextView(context);
            RelativeLayout.LayoutParams tvparams = new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            if (displayOutboard) {
                tvparams.leftMargin = leftMargin - sqSizeInPixels;
            } else {
                tvparams.leftMargin = leftMargin;
            }
            tvparams.topMargin = topMargin;
            textView.setLayoutParams(tvparams);
            textView.getLayoutParams().width = sqSizeInPixels;
            textView.getLayoutParams().height = sqSizeInPixels;
            // This does auto-resizing of font size to fit the textview
            TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(textView, 1, 24, 1,
                    TypedValue.COMPLEX_UNIT_DIP);
            textView.setLines(1);
            textView.setMaxLines(1);
            textView.setGravity(Gravity.CENTER);
            textView.setPadding(1, 1, 1, 1);
            textView.setTypeface(textView.getTypeface(), Typeface.NORMAL);
            textView.setTextColor(context.getResources().getColor(R.color.black));
            textView.setText(String.format(Locale.US, "%d", actualRowNum));

            // Add it to the arraylist so we can add it on later
            rowLabels.add(textView);
        } else if (colors[2].equals("red") &&
                !leftSide &&
                actualRowNum % 2 == 1 &&
                actualRowNum > 0) {
            // We have a square that we want the number to align its right edge to (a right side row number)
            AppCompatTextView textView = new AppCompatTextView(context);
            RelativeLayout.LayoutParams tvparams = new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            if (displayOutboard) {
                tvparams.leftMargin = leftMargin + sqSizeInPixels;
            } else {
                tvparams.leftMargin = leftMargin;
            }
            tvparams.topMargin = topMargin;
            textView.setLayoutParams(tvparams);
            textView.getLayoutParams().width = sqSizeInPixels;
            textView.getLayoutParams().height = sqSizeInPixels;
            // This does auto-resizing of font size to fit the textview
            TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(textView, 1, 24, 1,
                    TypedValue.COMPLEX_UNIT_DIP);
            textView.setLines(1);
            textView.setMaxLines(1);
            textView.setGravity(Gravity.CENTER);
            textView.setPadding(1, 1, 1, 1);
            textView.setTypeface(textView.getTypeface(), Typeface.NORMAL);
            textView.setTextColor(context.getResources().getColor(R.color.black));
            textView.setText(String.format(Locale.US, "%d", actualRowNum));

            // Add it to the arraylist so we can add it on later
            rowLabels.add(textView);
        }
    }

    public void graphicArrayColumn(boolean[][] graphicArray, int columnNumber, int hiddenSquares, int totalSquares) {
        for (int i = 0; i < totalSquares; i++) {
            graphicArray[columnNumber][i] = i >= hiddenSquares;
        }
    }

    public void createStitchColumnCountTextviews(boolean[][] graphicArray, Context context, int sqSizeInPixels) {
        int cols = graphicArray.length;
        int rows = graphicArray[0].length;

        // This array stores the row at which we have the first true (shown square) for each column
        topOfGraphic = new int[cols];

        // Find the top edge of the graphic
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
                if ((removedMiddleCols > -1 && row != 0 && row != maxHeight) || (removedMiddleCols == -1)) {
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

        // Do any additional items
        createStitchColumnCountTextviewsAdder(context, sqSizeInPixels);
    }

    public void createStitchColumnCountTextviewsAdder(Context context, int sqSizeInPixels) {
        // Stub
    }

    public void addShelfTextViewMiddleCols(Context context, int sqSizeInPixels, int leftSquareCount,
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
        AppCompatTextView textView = new AppCompatTextView(context);
        RelativeLayout.LayoutParams tvparams = new RelativeLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        tvparams.setMargins(leftMargin + sqSizeInPixels, topMargin, 0, bottomMargin); // The +sqSizeInPixels here is for the added padding column that we put on the left side of the graphic.
        tvparams.width = squaresWide * sqSizeInPixels;
        tvparams.height = sqSizeInPixels * 3;

        // This does auto-resizing of font size to fit the textview
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(textView, 1, 24, 1, TypedValue.COMPLEX_UNIT_DIP);

        textView.setLayoutParams(tvparams);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setGravity(Gravity.CENTER);
        textView.setPadding(5, 0, 5, 0);
        textView.setTypeface(textView.getTypeface(), Typeface.BOLD);
        textView.setLines(3);
        textView.setMaxLines(3);
        String fullText = "Center\nSts\n- - " + tvText + " - -";
        textView.setText(fullText);

        columnLabels.add(textView);
    }

    public void addShelfTextView(Context context, int sqSizeInPixels, int leftSquareCount,
                                         int squaresWide, int rowOfShelf, int totalRows, int tvText) {
        int leftMargin = (leftSquareCount + 1) * sqSizeInPixels; // The +1 here is to pad by one square on the left side so we can put the row number there if we want.
        int topMargin;
        if (rowOfShelf > 1) {
            topMargin = (rowOfShelf - 1) * sqSizeInPixels;
        } else if (rowOfShelf > 0) {
            topMargin = (rowOfShelf - 0) * sqSizeInPixels;
        } else {
            topMargin = (rowOfShelf + 1) * sqSizeInPixels;
        }
        //int bottomMargin = (totalRows - rowOfShelf) * sqSizeInPixels;
        int bottomMargin = 0;
        AppCompatTextView textView = new AppCompatTextView(context);
        RelativeLayout.LayoutParams tvparams = new RelativeLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        tvparams.setMargins(leftMargin, topMargin, 0, bottomMargin);
        tvparams.width = squaresWide * sqSizeInPixels;
        tvparams.height = sqSizeInPixels;
        textView.setLayoutParams(tvparams);
        //textView.setTextSize(18);
        // This does auto-resizing of font size to fit the textview
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(textView, 1, 24, 1,
                TypedValue.COMPLEX_UNIT_DIP);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setGravity(Gravity.CENTER);
        textView.setPadding(5, 0, 5, 0);
        textView.setTypeface(textView.getTypeface(), Typeface.BOLD);
        textView.setText(String.format(Locale.US, "%d", (tvText)));

        columnLabels.add(textView);
    }

    public void addCastOnLabel(Context context, int sqSizeInPixels, boolean[][] graphicArray, int totalCols, int totalRows) {
        int topMargin = sqSizeInPixels * totalRows;
        int leftMargin = sqSizeInPixels; // We pad by sqSizeInPixels on the left because the whole graphic is padded by this much in the RelativeLayout.

        int stsCount = 0;
        int lastRow = totalRows - 1;
        for (int i = 0; i < totalCols; i++) {
            if (graphicArray[i][lastRow]) {
                stsCount = stsCount + 1;
            }
        }

        // Figure out if we need to add the removed middle columns (for the lower body arrays)
        int castOnStsMinusSelv;
        int castOnStsPlusSelv;
        if (removedMiddleCols > -1) {
            castOnStsMinusSelv = stsCount + removedMiddleCols - selvSts;
            castOnStsPlusSelv = stsCount + removedMiddleCols;
        } else {
            castOnStsMinusSelv = stsCount - selvSts;
            castOnStsPlusSelv = stsCount;
        }

        String textToDisplay = "Cast on " + castOnStsMinusSelv + " + " + selvSts
                + " selv = " + castOnStsPlusSelv + " sts";

        AppCompatTextView textView = new AppCompatTextView(context);
        RelativeLayout.LayoutParams tvparams = new RelativeLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        tvparams.setMargins(leftMargin, topMargin, 0, 0);
        tvparams.width = totalCols * sqSizeInPixels;
        tvparams.height = 2 * sqSizeInPixels;

        // This does auto-resizing of font size to fit the textview
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(textView, 1, 24, 1, TypedValue.COMPLEX_UNIT_DIP);

        textView.setLayoutParams(tvparams);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setGravity(Gravity.CENTER);
        textView.setPadding(5, 0, 5, 0);
        textView.setTypeface(textView.getTypeface(), Typeface.BOLD);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setText(textToDisplay);

        columnLabels.add(textView);
    }

    public void addWorkEvenLabel(Context context, int sqSizeInPixels, int rowsToWorkEven) {
        int topMargin = sqSizeInPixels; // We have two blank rows at the top already.
        int leftMargin = sqSizeInPixels; // We pad by sqSizeInPixels on the left because the whole graphic is padded by this much in the RelativeLayout.

        String textToDisplay = "Work even " + rowsToWorkEven + " more rows";

        AppCompatTextView textView = new AppCompatTextView(context);
        RelativeLayout.LayoutParams tvparams = new RelativeLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        tvparams.setMargins(leftMargin, topMargin, 0, 0);
        tvparams.width = booleanGraphicArray.length * sqSizeInPixels;
        tvparams.height = sqSizeInPixels;

        // This does auto-resizing of font size to fit the textview
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(textView, 1, 24, 1, TypedValue.COMPLEX_UNIT_DIP);

        textView.setLayoutParams(tvparams);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setGravity(Gravity.CENTER);
        textView.setPadding(5, 0, 5, 0);
        textView.setTypeface(textView.getTypeface(), Typeface.BOLD);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setText(textToDisplay);

        columnLabels.add(textView);
    }

    public void outputGraphicToLogcat() {
        int arrayRows = booleanGraphicArray[0].length;
        int arrayCols = booleanGraphicArray.length;

        StringBuilder testOutput = new StringBuilder();
        testOutput.append("\n");
        for (int i = 0; i < arrayRows; i++) {
            for (int j = 0; j < arrayCols; j++) {
                if (booleanGraphicArray[j][i]) {
                    testOutput.append("0");
                } else {
                    testOutput.append("_");
                }
            }
            testOutput.append("\n");
        }

        largeLog("GraphicArray", testOutput.toString());
    }

    public void largeLog(String msgTag, String content) {
        if (content.length() > 4000) {
            Log.d(msgTag, content.substring(0, 4000));
            largeLog(msgTag, content.substring(4000));
        } else {
            Log.d(msgTag, content);
        }
    }

    public ArrayList<Integer> armholeStitchDropsArrayList(Project project) {
        int stitchesToDrop = armholeStsToDrop(project);
        return figureOutStitchDropOrderArmhole(stitchesToDrop, project);
    }

        private ArrayList<Integer> figureOutStitchDropOrderArmhole(int stitchesToDrop, Project project) {
        // This figures out the order of stitch drops for the armhole (and part of the sleeve cap)
        // From KDW pg 75: "It usually begins with an initial bind off that measures 1/2" to 1" in width at each side,
        // followed by successively fewer stitches bound off and ending with one or more single stitch bind offs."
        int stitchesLeft = stitchesToDrop;
        ArrayList<Integer> stitchDrops = new ArrayList<>();

        boolean imperial = project.isUnitsImperial();

        double bustMeasurement = project.getBodyChestBust() + project.getBodyChestBustEase();
        int initialBindOff;

        if (imperial) {
            if (bustMeasurement < 30) {
                initialBindOff = (int) Math.round(project.getSwStsPerInch() * 0.5);
            } else if (bustMeasurement >= 30 && bustMeasurement <= 48) {
                initialBindOff = (int) Math.round(project.getSwStsPerInch() * 0.75);
            } else {
                initialBindOff = (int) Math.round(project.getSwStsPerInch() * 1.0);
            }
            if (initialBindOff == 1) {
                initialBindOff = (int) Math.round(project.getSwStsPerInch() * 1.0);
            }
        } else {
            // Use metric values
            if (bustMeasurement < 76.2) {
                initialBindOff = (int) Math.round(project.getSwStsPerInch() * 0.5 * 2.54);
            } else if (bustMeasurement >= 76.2 && bustMeasurement <= 121.92) {
                initialBindOff = (int) Math.round(project.getSwStsPerInch() * 0.75 * 2.54);
            } else {
                initialBindOff = (int) Math.round(project.getSwStsPerInch() * 1.0 * 2.54);
            }
            if (initialBindOff == 1) {
                initialBindOff = (int) Math.round(project.getSwStsPerInch() * 1.0 * 2.54);
            }
        }

        int stsItem;
        while (stitchesLeft > 0) {
            stsItem = initialBindOff;
            while (stsItem > 0) {
                if (stsItem <= stitchesLeft) {
                    stitchDrops.add(stsItem);
                    stitchesLeft -= stsItem;
                }
                stsItem--;
            }
        }

        // Sort first
        Collections.sort(stitchDrops);

        // Now make sure we are under 3.5" for the height of our armhole shaping
        double armholeHeight = stitchDrops.size() * 2 / project.getSwRowsPerInch();
        if ((imperial && (armholeHeight > 3.5)) || (!imperial && (armholeHeight > 8.89))) {
            // We need to shorten the armhole height
            int rowsToShorten;
            if (imperial) {
                rowsToShorten = (int) Math.ceil((armholeHeight - 3.5) * project.getSwRowsPerInch());
            } else {
                rowsToShorten = (int) Math.ceil((armholeHeight - 8.89) * project.getSwRowsPerInch());
            }
            // Make sure it is even, otherwise add one (since stitch drops happen every two rows on each side)
            if (rowsToShorten % 2 != 0) {
                rowsToShorten++;
            }

            // Number of pairs of stitch drops we need to replace with a single stitch drop (i.e. we are taking 4 rows out and replacing with 2)
            int cycles = rowsToShorten / 2;
            //cycles = 0; // Uncomment this to prevent this reshaping from happening

            // stitchDrops item to start with
            //int startPosition = 0;
            int startPosition = (int) (stitchDrops.size() / 2);

            boolean breakFlag;
            for (int i = 0; i < cycles; i++) {
                breakFlag = false;
                for (int j = startPosition; j < stitchDrops.size(); j++) {
                    // Find the drop that when added to the above equals initialBindOff (stitchDrops.get(j) + stitchDrops.get(k))
                    for (int k = 0; k < stitchDrops.size(); k++) {
                        if ((j != k) && ((stitchDrops.get(j) + stitchDrops.get(k)) == initialBindOff)) {
                            // Remove both from the list and add the new one
                            stitchDrops.remove(j);
                            stitchDrops.remove(k);
                            stitchDrops.add(initialBindOff);
                            breakFlag = true;
                        }
                        if (breakFlag) {
                            break;
                        }
                    }
                    if (breakFlag) {
                        break;
                    }
                }
            }
        } else if ((imperial && (armholeHeight <= 1.0)) || (!imperial && (armholeHeight <= 2.54))) {
            // We need to split the drops into more drops
            int safetyCounter = 0;
            int stsToMove;
            int tempHolder;
            while (((imperial && (armholeHeight <= 1.0)) || (!imperial && (armholeHeight <= 2.54))) && (safetyCounter < stitchDrops.size())) {
                tempHolder = stitchDrops.get(safetyCounter);
                if (tempHolder > 1) {
                    if (tempHolder > 4) {
                        stsToMove = 2;
                    } else {
                        stsToMove = 1;
                    }
                    //stsToMove = tempHolder / 2;
                    // Strip a stitch off here, and add it to the end of the arraylist
                    stitchDrops.remove(safetyCounter);
                    stitchDrops.add(safetyCounter,tempHolder - stsToMove);
                    stitchDrops.add(stsToMove);
                }
                armholeHeight = stitchDrops.size() * 2 / project.getSwRowsPerInch();
                safetyCounter++;
            }
        }

        // Sort again
        Collections.sort(stitchDrops);

        return stitchDrops;
    }

    private int armholeStsToDrop(Project project) {
        /* From pg 24 of DMCH
          We divide the bust by 2 to get the width of the garment back or front (bust
          is a circumference measurement). We then divide the difference between the garment
          width and crossback by 2 to split the amount between both armholes.

          ([#2 Bust / 2] - [#1 Shoulder Width (crossback)]) / 2
         */

        double bust = project.getBodyChestBust() + project.getBodyChestBustEase();
        double garmentWidth = bust / 2;
        double crossback = project.getBodyShoulderWidth();
        // Figure out difference between garment width and crossback, and then divide by 2 to split that measurement between each armhole
        double halfOfDiff = (garmentWidth - crossback) / 2.0;
        int stsToDrop = (int) Math.round(halfOfDiff * project.getSwStsPerInch());
        return stsToDrop;
    }

    public ArrayList<Integer> figureOutLinearStitchDropOrder(int stitchesToDrop, int rowsToDropOver) {
        // This figures out the order of stitch drops for a linear drop order
        int stitchesLeft = stitchesToDrop;
        ArrayList<Integer> stitchDrops = new ArrayList<>();
        int stitchDropItem;
        int numberOfDrops;

        numberOfDrops = rowsToDropOver / 2;
        if (numberOfDrops < 1) {
            numberOfDrops = 1;
        }

        //stitchesLeft = stitchesToDrop;
        for (int i = 0; i < numberOfDrops; i++) {
            stitchDropItem = stitchesLeft / (numberOfDrops - i);
            stitchDrops.add(stitchDropItem);
            stitchesLeft = stitchesLeft - stitchDropItem;
        }

        return stitchDrops;
    }

    public void leftShoulderArray(boolean shaped, int shoulderRowsDropped, int shoulderStsWide,
                                  int totalRows, boolean[][] array) {
        /* For shaped shoulder: KDW pg 79 - work over 1".  Divide by 2 to figure out how many drops
           we have (there are 2 rows per drop) */

        int hiddenSquares = 2;
        if (shaped) {
            hiddenSquares += Math.max(0, (shoulderRowsDropped - 2));
        }
        int colCounter = 0;
        ArrayList<Integer> stitchDrops = figureOutLinearStitchDropOrder(shoulderStsWide, shoulderRowsDropped);
        for (int stitchDropItem: stitchDrops) {
            for (int i = 0; i < stitchDropItem; i++) {
                graphicArrayColumn(array, colCounter, hiddenSquares, totalRows);
                colCounter++;
            }
            if (shaped) {
                hiddenSquares = Math.max(0, (hiddenSquares - 2));
            }
        }
    }

    public void rightShoulderArray(boolean shaped, int shoulderRowsDropped, int shoulderStsWide,
                                   int totalRows, int neckStsWide, boolean[][] array) {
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
            if (shaped) {
                if (firstDropDone) {
                    hiddenSquares = hiddenSquares + 2;
                } else {
                    hiddenSquares = hiddenSquares + 3;
                    firstDropDone = true;
                }
            }
        }
    }

    public long roundToNearestEven(double startVal) {
        return Math.round(startVal / 2) * 2;
    }

    public long roundToNearestOdd(double startVal) {
        return (Math.round((startVal - 1) / 2) * 2) + 1;
    }

    public long roundRegular(double startVal) {
        return Math.round(startVal);
    }

    public boolean isStitchCountEvenBody(Project project) {
        boolean stsEven;
        double hipsMeas = project.getBodyHips() + project.getBodyHipsEase();
        double bustMeas = project.getBodyChestBust() + project.getBodyChestBustEase();
        double spi = project.getSwStsPerInch();
        int sts;

        // Use the hips measurement if we have it, and if not use the bust.
        if (hipsMeas > 0.0) {
            sts = (int) Math.round(hipsMeas / 2 * spi);
        } else {
            sts = (int) Math.round(bustMeas / 2 * spi);
        }

        if (project.getStsCountAutoManual() == 0) {
            // The project is in AUTO, so we need to determine if the body is odd or even based on
            // the hips if we have it, and if not we use the bust
            if (sts % 2 == 0) {
                stsEven = true;
            } else {
                stsEven = false;
            }
        } else {
            // The project is in MANUAL, so use the project setting
            if (project.getStsCountEvenBody() == 0) {
                stsEven = true;
            } else {
                stsEven = false;
            }
        }

        return stsEven;
    }

    public boolean isStitchCountEvenSleeve(Project project) {
        boolean stsEven;
        if (project.getStsCountEvenSleeve() == 0) {
            stsEven = true;
        } else {
            stsEven = false;
        }

        return stsEven;
    }

    public int getTotalNeckAndShouldersStsWide(Project project) {
        int totalStsWide;
        double unroundedSts;
        // First we need to determine if we are doing a classic body style or dropped shoulder style
        if (project.getProjType().equals("Dropped Shoulder")) {
            // We have a dropped shoulder, so use the bust + ease measurement instead of the shoulder width
            unroundedSts = ((project.getBodyChestBust() + project.getBodyChestBustEase()) / 2.0) * project.getSwStsPerInch();
        } else {
            // We have a classic body, so use shoulder width
            unroundedSts = project.getBodyShoulderWidth() * project.getSwStsPerInch();
        }

        if (isStitchCountEvenBody(project)) {
            // Make sure totalStsWide is even
            totalStsWide = (int) roundToNearestEven(unroundedSts);
        } else {
            // Make sure totalStsWide is odd
            totalStsWide = (int) roundToNearestOdd(unroundedSts);
        }

        // Add the selvedge sts
        totalStsWide += project.getSwSelvedgeSts();

        return totalStsWide;
    }

    public int getShoulderStsWide(Project project, int totalStsWide) {
        // Remove the selvedge sts from the totalStsWide since the calculations are made on the
        // measurement, not including the selvedge sts
        int selvSts = project.getSwSelvedgeSts();
        int totalStsNoSelv = totalStsWide - selvSts;
        int shoulderStsWide;

        if (project.getProjType().equals("Dropped Shoulder")) {
            // The dropped shoulder shoulder width averages 30%, which is derived from KDW pg 94 -
            // "Because the bust width is wider than the cross-back width, a neck width based on the
            // bust width will range between 35% and 45% of the bust measurement, with an average of 40%"
            // Thus, the shoulders make up 60%, or 30% each.
            shoulderStsWide = ((int) Math.round((double) totalStsNoSelv * 0.30));
        } else {
            // We have a classic body where the neck makes up 50% and the shoulders make up 25% each
            shoulderStsWide = ((int) Math.round((double) totalStsNoSelv / 4.0));
        }

        // Calculate the shoulder sts wide based on the total width without the selvedge sts.
        // Since the selvedge sts are on the shoulders, we need to add half of them back here (half for each shoulder)
        shoulderStsWide += (selvSts / 2);

        return shoulderStsWide;
    }

    public int getNeckStsWide(int totalStsWide, int shoulderStsWide) {
        return (totalStsWide - (shoulderStsWide * 2));
    }

    public ArrayList<Integer> linearStitchDropOrder(int rowsToDropOver, int stsToDrop,
                                                    boolean distributeZeroes, boolean evenOutDistribution) {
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

        if (distributeZeroes) {
            // Distribute the initial zeros, half on front and half on back. This changes this
            // array [0,0,0,0,1,0,0,0,0,1] to [0,0,1,0,0,0,0,1,0,0] which is more even.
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
        }

        if (evenOutDistribution) {
            // We want the ones and zeros distributed evenly
            // First make sure we only have two distinct values here
            Set<Integer> uniqueValues = new HashSet<Integer>(stitchDrops);
            if (uniqueValues.size() == 2) {
                int countOfOnesAtEnd = 0;
                for (int i = 0; i < stitchDrops.size(); i++) {
                    if (stitchDrops.get(stitchDrops.size() - 1 - i) == 1) {
                        countOfOnesAtEnd += 1;
                    } else {
                        break;
                    }
                }
                if (stitchDrops.get(0) == 0 && stitchDrops.get(stitchDrops.size() - 1) == 1) {
                    // Put half of the ones at the front
                    for (int j = 0; j < (countOfOnesAtEnd / 2); j++) {
                        stitchDrops.add(0, 1);
                        stitchDrops.remove(stitchDrops.size() - 1);
                    }
                }
            }
        }

        return stitchDrops;
    }

    public void setLeftSideFinalColumn() {
        // Calculate the leftSideFinalColumn
        if (booleanGraphicArray.length % 2 == 0) {
            leftSideFinalColumn = (booleanGraphicArray.length / 2) - (numBlankCols / 2);
        } else {
            leftSideFinalColumn = (booleanGraphicArray.length / 2) - ((numBlankCols / 2) - 1);
        }
    }

    public void setTopEdgeOfGraphic(boolean[][] graphicArray) {
        int cols = graphicArray.length;
        int rows = graphicArray[0].length;

        int maxHeight = 1000;
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                // Find the first square that is true
                if (graphicArray[i][j]) {
                    if (j < maxHeight) {
                        maxHeight = j;
                    }
                    break;
                }
            }
        }
        if (maxHeight < 1000) {
            topRowOfGraphic = maxHeight;
        }
    }

    public boolean[][] removeBlankRows(boolean[][] graphicArray, boolean centerGraphic) {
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

        if (centerGraphic) {
            // Make sure graphics are centered horizontally
            return centerHorizontally(trimmedGraphicArray);
        } else {
            return trimmedGraphicArray;
        }
    }

    private boolean[][] centerHorizontally(boolean[][] graphicArray) {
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
            }
        } else {
            shiftedGraphicArray = graphicArray;
        }
        return shiftedGraphicArray;
    }

    public void setGraphicVisualValues(int colsToRemove, int selvedgeSts) {
        // Store colsToRemove value so we can display it in the center of the graphic where the columns were removed.
        removedMiddleCols = colsToRemove;
        // Set the left final column. This is used to determine the colors of the edges of the squares.
        setLeftSideFinalColumn();
        // Set the top edge of the graphic. This is used to determine the colors of the edges of the squares.
        setTopEdgeOfGraphic(booleanGraphicArray);
        // Set the selvedge sts for our label
        selvSts = selvedgeSts;

        // Make the row numbers sit outside of the graphic
        displayOutboard = false;
    }

    public boolean[][] centerGraphicArrayInNewArray(boolean[][] arrayToCenter, int newColumnCount) {
        // This method takes a 2d array and centers it inside of a new larger 2d array.
        if (arrayToCenter.length >= newColumnCount) {
            return arrayToCenter;
        } else {
            int totalRows = arrayToCenter[0].length;
            boolean[][] centeredGraphicArray = new boolean[newColumnCount][totalRows];
            int colsToAdd = newColumnCount - arrayToCenter.length;
            int colsLeftSide = colsToAdd / 2;

            for (int i = 0; i < arrayToCenter.length; i++) {
                centeredGraphicArray[i + colsLeftSide] = arrayToCenter[i];
            }
            return centeredGraphicArray;
        }
    }

    public boolean[][] generateWorkEvenSection(int rows, int cols) {
        // This method creates a 2d array of "true" values, thus creating a rectangle graphic (used as part of a graphic, like for a work even section).
        boolean[][] workEven = new boolean[cols][rows];
        for (int i = 0; i < cols; i++) {
            Arrays.fill(workEven[i], true);
        }

        return workEven;
    }

    public boolean[][] generateTaperSection(int rows, int colsAtTop, int colsAtBottom, boolean isSleeve) {
        // This method generates a linearly tapered 2d array.  It is used for the sleeve and for the single taper graphics.
        int actualColsAtTop = colsAtTop;
        int actualColsAtBottom = colsAtBottom;

        boolean invertWhenDone = actualColsAtTop > actualColsAtBottom;

        // sts to drop on each side
        int stsToDrop = Math.abs(actualColsAtTop - actualColsAtBottom);

        if ((stsToDrop > 2) && !isSleeve) {
            // Adjust taper section so the taper does not match the work even widths
            if (actualColsAtTop > actualColsAtBottom) {
                // We don't need to make the thinner side two stitches thicker because the linear stitch drop order will always end in 1, thus we have a drop at the end.
                // Make the thicker side two stitches thinner
                actualColsAtTop -= 2;
            } else {
                // We don't need to make the thinner side two stitches thicker because the linear stitch drop order will always end in 1, thus we have a drop at the end.
                // Make the thicker side two stitches thinner
                actualColsAtBottom -= 2;
            }
            // Remove 4 sts to drop
            stsToDrop -= 2;
        }

        // total columns
        int totalCols = Math.max(actualColsAtTop, actualColsAtBottom);

        // get sts drop order
        ArrayList<Integer> stsDrops = new ArrayList<>();
        try {
            stsDrops = linearStitchDropOrderVneckSleeve(stsToDrop, rows, false);
        } catch (Exception e) {
            Log.e("generateTaperSection", "Error with linearStitchDropOrderVneckSleeve: " + e.getMessage());
        }

        // Figure out how many center columns we have
        int centerCols;
        if (invertWhenDone) {
            centerCols = actualColsAtBottom;
        } else {
            centerCols = actualColsAtTop;
        }

        if (isSleeve) {
            boolean capIsWider = actualColsAtTop > actualColsAtBottom;
            boolean lastIsNotZero = false;
            int lastDrop = 0;
            if (stsDrops.size() > 0) {
                lastDrop = stsDrops.get(stsDrops.size() - 1);
                lastIsNotZero = lastDrop > 0;
            }
            if (capIsWider && lastIsNotZero) {
                // On 6/27/19 we removed the lower work even section, so we need to taper all the way down here, so we drop the middle cols to bring the graphic in a bit
                // We don't need to do the opposite for if the wrist is wider
                centerCols -= (2 * lastDrop);
                totalCols -= (2 * lastDrop);
            }
        }

        // Generate the graphic array
        // First, create the empty array
        boolean[][] taperGraphicArray = new boolean[totalCols][rows];

        // Next loop through the columns for the left part
        int hiddenSquares = rows;
        int colNum = 0;
        for (int i = 0; i < stsDrops.size(); i++) {
            hiddenSquares -= 2;
            for (int j = 0; j < stsDrops.get(i); j++) {
                graphicArrayColumn(taperGraphicArray, colNum, hiddenSquares, rows);
                colNum += 1;
            }
        }

        // Next loop through the columns for the middle part
        for (int i = 0; i < centerCols; i++) {
            graphicArrayColumn(taperGraphicArray, colNum, hiddenSquares, rows);
            colNum += 1;
        }

        // Next loop through the columns for the right part
        Collections.reverse(stsDrops);
        for (int k = 0; k < stsDrops.size(); k++) {
            for (int m = 0; m < stsDrops.get(k); m++) {
                graphicArrayColumn(taperGraphicArray, colNum, hiddenSquares, rows);
                colNum += 1;
            }
            hiddenSquares += 2;
        }

        // Invert if needed
        if (invertWhenDone) {
            taperGraphicArray = invertGraphicArrayOverHoriz(taperGraphicArray);
        }

        return taperGraphicArray;
    }

    public ArrayList<Integer> linearStitchDropOrderVneckSleeve(int stitchesToDrop,
                                                               int rowsToDropOver,
                                                               boolean distributeZeros) {
        // Returns an array of the sts drops for each side
        if (rowsToDropOver <= 0) {
            Log.e("Sleeve Error 2", "Error starting in Sweater.java, method linearStitchDropOrderVneckSleeve: Divide by zero.");
            // TODO - need to throw error to kick user back
        }

        ArrayList<Integer> stitchDrops = new ArrayList<>();

        // We can only drop sts every two rows
        int totalDropsPerSide = rowsToDropOver / 2;

        // And we drop half of the sts per side
        int totalStsDroppedPerSide = stitchesToDrop / 2;

        // This is the linear sts per drop
        double slope = (double) totalStsDroppedPerSide / (double) totalDropsPerSide;

        double stsHolder = 0.0;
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
                    stsHolder -= (double) ((int) stsHolder);
                } else {
                    stitchDrops.add(0);
                }
            }
        }

        if (distributeZeros) {
            // We want to distribute the zeros to the front and back
            if (slope < 1) {
                int zerosToMove = (int) (1 / slope / 2);
                for (int i = 0; i < zerosToMove; i++) {
                    // Pulls one from the front and adds it to the back
                    stitchDrops.add(stitchDrops.remove(0));
                }
            }
        }

        return stitchDrops;
    }

    public boolean[][] invertGraphicArrayOverHoriz(boolean[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < (array[i].length / 2); j++) {
                boolean temp = array[i][j];
                array[i][j] = array[i][array[i].length - j - 1];
                array[i][array[i].length - j - 1] = temp;
            }
        }
        return array;
    }

    public int getWidth() {
        return booleanGraphicArray.length;
    }

    public int getHeight() {
        return booleanGraphicArray[0].length;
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

    // This is used to regenerate the Sweater object. All Parcelables must have a CREATOR that
    // implements these two methods
    public static final Parcelable.Creator<Sweater> CREATOR = new Parcelable.Creator<Sweater>() {
        public Sweater createFromParcel(Parcel in) {
            return new Sweater(in);
        }

        public Sweater[] newArray(int size) {
            return new Sweater[size];
        }
    };

    // Constructor that takes a Parcel and gives you an object populated with it's values
    private Sweater(Parcel in) {
        int numberOfColumns = in.readInt();
        int numberOfRows = in.readInt();
        booleanGraphicArray = new boolean[numberOfColumns][numberOfRows];
        for (int i = 0; i < numberOfColumns; i++) {
            booleanGraphicArray[i] = in.createBooleanArray();
        }
        rowStartOffset = in.readInt();
    }
}
