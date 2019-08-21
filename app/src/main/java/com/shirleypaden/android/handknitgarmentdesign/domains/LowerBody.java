package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.widget.TextViewCompat;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class LowerBody extends Sweater {
    public LowerBody() {
        super();
    }

    public LowerBody(Project project) {
        // We need the bottom of this graphic to be red
        bottomEdgeRed = true;

        boolean cropped = false;

        // This will help us with the graphic for the No Taper lower body
        // Swatch
        double rpi = project.getSwRowsPerInch();
        double spi = project.getSwStsPerInch();
        int selvSts = project.getSwSelvedgeSts();

        // Horizontal measurements
        double measBustTotal = project.getBodyChestBust() + project.getBodyChestBustEase();

        // Vertical measurements
        double totalHeight = project.getBodyLenWaistToUnderarm() + project.getBodyLenWaistToHip();
        cropped = project.getCropType() == "Crop";
        // If we have a crop top, the lower work even doesn't exist so set it to zero
        if (!cropped) {
            totalHeight += project.getBodyHipHeight();
        }

        boolean stsEven = isStitchCountEvenBody(project);

        // Calculate stitches across each major measurement
        int stsBust;
        if (stsEven) {
            // We already account for whether or not we are in Auto when calculating stsEven
            // We are even, so make the rest even
            stsBust = (int) roundToNearestEven(((measBustTotal / 2.0) * spi) + (double) selvSts);
        } else {
            // We are odd, so make the rest odd
            stsBust = (int) roundToNearestOdd(((measBustTotal / 2.0) * spi) + (double) selvSts);
        }

        // Figure out widest stitch count
        int totalCols = stsBust;

        // And also figure out our narrowest columns
        int narrowestCols = stsBust;

        // Figure out total rows
        int rowsTotalMeasurement = (int) roundToNearestEven(rpi * totalHeight);
        rowsTotalMeasurement = Math.max(0, rowsTotalMeasurement);

        // If narrowestCols is too small, throw error because it will make the graphic break
        if (narrowestCols < (numBlankCols + 2)) {
            // TODO - how do we handle this error? Need to kick back to measurements page with error message.
        }

        try {
            if (stsBust < 8 || rowsTotalMeasurement < 2) {
                // TODO - how do we handle this error? Need to kick back to measurements page with error message.
                Log.w("WARNING", "Error in lower body: (stsBust < 8 || rowsTotalMeasurement < 2)");
            }

            // Two section arrays
            // [[Bool]](repeating: [Bool](repeating: false, count: ROWS), count: COLS)
            boolean[][] totalBodyGraphicArray = new boolean[totalCols][rowsTotalMeasurement];

            // No increase or decrease, just straight up
            lowerBodyNoTaper(totalBodyGraphicArray, stsBust, totalBodyGraphicArray[0].length);

            // Remove rows on the top and bottom that are all false
            totalBodyGraphicArray = removeBlankRows(totalBodyGraphicArray, true);

            // Remove the 'extra' middle columns
            int colsToRemove = narrowestCols - 6;
            booleanGraphicArray = removeMiddleCols(totalBodyGraphicArray, colsToRemove);

            setGraphicVisualValues(colsToRemove, project.getSwSelvedgeSts());
        } catch (Exception exception) {
            Log.w("WARNING", "Error in lower body: " + exception);
            // TODO - how do we handle this error? Need to kick back to measurements page with error message.
        }
    }

    public void setGraphicVisualValues(int colsToRemove, int selvedgeSts) {
        // Store colsToRemove value so we can display it in the center of the graphic where the columns were removed.
        removedMiddleCols = colsToRemove;
        // Set the left final column. This is used to determine the colors of the edges of the squares.
        setLeftSideFinalColumn();
        // Set the top edge of the graphic. This is used to determine the colors of the edges of the squares.
        setTopEdgeOfGraphic(booleanGraphicArray);
        // Make the row numbers sit outside of the graphic
        displayOutboard = true;
        // Set the selvedge sts for our label
        selvSts = selvedgeSts;
    }

    @Override
    public void setRowStartOffset(boolean[][] graphicArray) {
        // No offset
        this.rowStartOffset = 1;
    }

    private void lowerBodyNoTaper(boolean[][] graphicArray, int stsWidth, int totalRows) {
        int colNum = 0;
        for (int i = 0; i < stsWidth; i++) {
            graphicArrayColumn(graphicArray, colNum, 0, totalRows);
            if (colNum < (graphicArray.length - 1)) {
                // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                colNum += 1;
            }
        }
    }

    public  boolean[][] removeMiddleCols(boolean[][] fullBodyGraphicArray, int colsToRemove) {
        int colsEachSide = (fullBodyGraphicArray.length - colsToRemove) / 2;
        boolean[][] smallerGraphicArray =
                new boolean[fullBodyGraphicArray.length - colsToRemove + numBlankCols][fullBodyGraphicArray[0].length];

        // Left columns
        for (int i = 0; i < colsEachSide; i++) {
            smallerGraphicArray[i] = fullBodyGraphicArray[i];
        }

        // Middle blank columns
        for (int j = 0; j < numBlankCols; j++) {
            for (int k = 0; k < fullBodyGraphicArray[0].length; k++) {
                // Fill in the middle columns with blanks
                smallerGraphicArray[colsEachSide + j][k] = false;
            }
        }

        // Right columns
        for (int m = (colsEachSide + colsToRemove); m < fullBodyGraphicArray.length; m++) {
            smallerGraphicArray[numBlankCols + m - colsToRemove] = fullBodyGraphicArray[m];
        }

        return smallerGraphicArray;
    }

    @Override
    public void createStitchColumnCountTextviews(boolean[][] graphicArray, Context context, int sqSizeInPixels) {
        boolean emptyCol;
        int startCol = 0;
        int endCol = 0;

        // Find the start and end of the gap
        for (int i = 0; i < graphicArray.length; i++) {
            emptyCol = true;
            for (int j = 0; j < graphicArray[0].length; j++) {
                // Loop through every row in the column, and if we hit a true then set emptyCol to false and break out
                if (graphicArray[i][j]) {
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
        addShelfTextViewMiddleCols(context, sqSizeInPixels, startCol, endCol - startCol + 1,
                5, graphicArray[0].length, "" + removedMiddleCols);
        // In the middle
        //addShelfTextViewMiddleCols(context, relativeLayout, sqSizeInPixels, startCol, endCol - startCol + 1,
        //        graphicArray[0].length / 2 - 1, graphicArray[0].length, "- - -");
        addShelfTextViewMiddleCols(context, sqSizeInPixels, startCol, endCol - startCol + 1,
                graphicArray[0].length / 2, graphicArray[0].length, "" + removedMiddleCols);
        // At the bottom
        addShelfTextViewMiddleCols(context, sqSizeInPixels, startCol, endCol - startCol + 1,
                graphicArray[0].length - 5, graphicArray[0].length, "" + removedMiddleCols);

        // Add the cast on label at the bottom
        addCastOnLabel(context, sqSizeInPixels, graphicArray, graphicArray.length, graphicArray[0].length);
    }

    private void addShelfTextViewMiddleCols(Context context, int sqSizeInPixels, int leftSquareCount,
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
        tvparams.setMargins(leftMargin + sqSizeInPixels, topMargin, 0, bottomMargin); // The +sqSizeInPixels here is for the added padding column that we put on the left side of the graphic.
        tvparams.width = squaresWide * sqSizeInPixels;
        tvparams.height = sqSizeInPixels * 3;

        // This does auto-resizing of font size to fit the textview
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(textView, 1, 24, 1, TypedValue.COMPLEX_UNIT_DIP);

        textView.setLayoutParams(tvparams);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setGravity(Gravity.CENTER);
        textView.setPadding(5, 0, 5, 0);
        textView.setTypeface(textView.getTypeface(), Typeface.BOLD_ITALIC);
        textView.setLines(3);
        String fullText = "Center\nSts\n- - " + tvText + " - -";
        textView.setText(fullText);

        columnLabels.add(textView);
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
        out.writeInt(removedMiddleCols);
        out.writeInt(leftSideFinalColumn);
        out.writeInt(topRowOfGraphic);
        out.writeInt(bottomEdgeRed ? 1 : 0);
        out.writeInt(displayOutboard ? 1 : 0);
        out.writeInt(selvSts);
    }

    // This is used to regenerate the DoubleTaperLowerBody object. All Parcelables must have a CREATOR that
    // implements these two methods
    public static final Parcelable.Creator<LowerBody> CREATOR = new Parcelable.Creator<LowerBody>() {
        public LowerBody createFromParcel(Parcel in) {
            return new LowerBody(in);
        }

        public LowerBody[] newArray(int size) {
            return new LowerBody[size];
        }
    };

    // Constructor that takes a Parcel and gives you an object populated with it's values
    private LowerBody(Parcel in) {
        int numberOfColumns = in.readInt();
        int numberOfRows = in.readInt();
        booleanGraphicArray = new boolean[numberOfColumns][numberOfRows];
        for (int i = 0; i < numberOfColumns; i++) {
            booleanGraphicArray[i] = in.createBooleanArray();
        }
        rowStartOffset = in.readInt();
        removedMiddleCols = in.readInt();
        leftSideFinalColumn = in.readInt();
        topRowOfGraphic = in.readInt();
        bottomEdgeRed = in.readInt() == 1;
        displayOutboard = in.readInt() == 1;
        selvSts = in.readInt();
    }
}
