package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.shirleypaden.android.handknitgarmentdesign.R;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Created by johnkennedy on 3/2/17.
 */

public class Sweater extends AppCompatActivity implements Parcelable {
    public ArrayList<View> visibleGraphicSquares = new ArrayList<>();
    public ArrayList<TextView> rowLabels =  new ArrayList<>();
    public ArrayList<TextView> columnLabels = new ArrayList<>();
    public boolean[][] booleanGraphicArray;

    // Set the number of columns in the middle of the graphic, separating the left and right sides. Must be even!
    public final int numBlankCols = 4;
    // In the double and single taper, we remove a lot of the middle columns. This is the count of those.
    public int removedMiddleCols;
    // This is the left inside edge of middle of the single and double taper graphic
    public int leftSideFinalColumn;
    // This is the value that lets us start the first row number higher up on the graphic, perhaps in row 4
    public int rowStartOffset;

    public static int square_test = R.drawable.square_test;
    public static int square_rrr = R.drawable.square_rrr;
    public static int square_rbr = R.drawable.square_rbr;
    public static int square_rbr_tt = R.drawable.square_rbr_thick_top;
    public static int square_rrb = R.drawable.square_rrb;
    public static int square_rrb_tr = R.drawable.square_rrb_thick_right;
    public static int square_rbb = R.drawable.square_rbb;
    public static int square_rbb_tb = R.drawable.square_rbb_thick_both;
    public static int square_rbb_tr = R.drawable.square_rbb_thick_right;
    public static int square_rbb_tt = R.drawable.square_rbb_thick_top;
    public static int square_0rr = R.drawable.square_0rr;
    public static int square_0rb = R.drawable.square_0rb;
    public static int square_0rb_tr = R.drawable.square_0rb_thick_right;
    public static int square_0br = R.drawable.square_0br;
    public static int square_0br_tt = R.drawable.square_0br_thick_top;
    public static int square_0bb = R.drawable.square_0bb;
    public static int square_0bb_tb = R.drawable.square_0bb_thick_both;
    public static int square_0bb_tr = R.drawable.square_0bb_thick_right;
    public static int square_0bb_tt = R.drawable.square_0bb_thick_top;
    public static int square_000 = R.drawable.square_000; // Added 7/24/18
    public static int square_00b = R.drawable.square_00b; // Added 7/24/18
    public static int square_00b_tr = R.drawable.square_00b_thick_right; // Added 7/24/18
    public static int square_00r = R.drawable.square_00r; // Added 7/24/18
    public static int square_0b0 = R.drawable.square_0b0; // Added 7/24/18
    public static int square_0b0_tt = R.drawable.square_0b0_thick_top; // Added 7/24/18
    public static int square_r0b = R.drawable.square_r0b; // Added 7/24/18
    public static int square_r0b_tr = R.drawable.square_r0b_thick_right; // Added 7/24/18
    public static int square_0brr = R.drawable.square_0brr; // Added 9/18/18
    public static int square_0brr_tt = R.drawable.square_0brr_tt; // Added 9/18/18
    public static int square_rbbr = R.drawable.square_rbbr; // Added 9/18/18
    public static int square_rbbr_tb = R.drawable.square_rbbr_tb; // Added 9/18/18
    public static int square_rbbr_tr = R.drawable.square_rbbr_tr; // Added 9/18/18
    public static int square_rbbr_tt = R.drawable.square_rbbr_tt; // Added 9/18/18
    public static int square_0b0r = R.drawable.square_0b0r; // Added 9/18/18
    public static int square_0bbr = R.drawable.square_0bbr; // Added 9/18/18
    public static int square_0bbr_tr = R.drawable.square_0bbr_tr; // Added 9/18/18

    public Sweater() {
        // Empty constructor
    }

    public void createGraphics(int sqSizeInPixels, Context context) {
        setRowStartOffset(booleanGraphicArray);

        // Add main graphic squares
        addMainGraphicSquares(booleanGraphicArray, sqSizeInPixels, context);

        // Now add all the row value textviews with text on top of image
        //addRowCountTextviews(tvArray, relativeLayout);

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
        String squareCode;
        View square;
        int viewId;

        float displayDensity = context.getResources().getDisplayMetrics().density;

        // Figure out how to center the thick lines.  We don't want a thick line in the center, but offset 5 cols from the center
        int centerColumnOffset = (graphicArray.length / 2) - 5;
        centerColumnOffset = centerColumnOffset % 10;

        for (int col = 0; col < cols; col++) {
            leftMargin = col * sqSizeInPixels;
            for (int row = 0; row < rows; row++) {
                topMargin = row * sqSizeInPixels;
                // Calculate the row number starting at the bottom of the graphic (invert the number)
                invertedRowNum = rows - row - 1;
                // Add a NON-blank square since this is part of the graphic
                if (graphicArray[col][row]) {
                    squareCode = getSquareCode(graphicArray, col, row, invertedRowNum, centerColumnOffset);
                    square = getGraphicSquare(squareCode, context, sqSizeInPixels, displayDensity);
                    viewId = addSquare(square, leftMargin, topMargin, sqSizeInPixels);
                    // Add the row number if needed
                    addRowNumber(context, squareCode, invertedRowNum, col, cols, viewId);
                }
            }
        }
    }

    public String getSquareCode(boolean[][] graphicArray, int col, int row,
                                         int invertedRowNum, int centerColumnOffset) {
            String squareLabel = "";

            // Check left side
            if ((col - 1) < 0 || !graphicArray[col - 1][row]) {
                // left edge is red
                squareLabel += "r";
            } else if (graphicArray[col - 1][row]) {
                // left edge is 0 (nothing, i.e. blank)
                squareLabel += "0";
            }

            // Check top side
            if ((row - 1) < 0 || !graphicArray[col][row - 1]) {
                // top edge is red
                squareLabel += "r";
            } else if (graphicArray[col][row - 1]) {
                // top edge is black
                squareLabel += "b";
            }

            // Check right side
            if ((col + 1) > (graphicArray.length - 1) || !graphicArray[col + 1][row]) {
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
            } else if ((invertedRowNum + 1) % 10 == 0 && (squareLabel.equals("rbr") || squareLabel.equals("rbb")
                    || squareLabel.equals("0br") || squareLabel.equals("0bb"))) {
                // We need the top of this row to be thick
                squareLabel += "_tt";
            } else if (((col + 1) - centerColumnOffset) % 10 == 0 && (squareLabel.equals("rrb") || squareLabel.equals("rbb")
                    || squareLabel.equals("0rb") || squareLabel.equals("0bb"))) {
                // We need the right side to be thick
                squareLabel += "_tr";
            }


        return squareLabel;
    }

    private View getGraphicSquare(String squareLabel, Context context, int sqSizeInPixels, float displayDensity) {
        Square square;

        // Create the Paint and set its options
        // Thin black line
        Paint paintBlack = new Paint();
        paintBlack.setColor(Color.BLACK);
        paintBlack.setStyle(Paint.Style.STROKE);
        paintBlack.setStrokeWidth(displayDensity * 2);
        // Thin red line
        Paint paintRed = new Paint();
        paintRed.setColor(Color.RED);
        paintRed.setStyle(Paint.Style.STROKE);
        paintRed.setStrokeWidth(displayDensity * 2);
        // Thick black line
        Paint paintBlackThick = new Paint();
        paintBlackThick.setColor(Color.BLACK);
        paintBlackThick.setStyle(Paint.Style.STROKE);
        paintBlackThick.setStrokeWidth(displayDensity * 4);

        switch (squareLabel) {
            case "000":
                square = new Square(context, sqSizeInPixels, null, null, null, null);
                break;
            case "0b0":
                square = new Square(context, sqSizeInPixels, null, paintBlack, null, null);
                break;
            case "0b0_tt":
                square = new Square(context, sqSizeInPixels, null, paintBlackThick, null, null);
                break;
            case "0b0r":
                square = new Square(context, sqSizeInPixels, null, paintBlack, null, paintRed);
                break;
            case "0bb":
                square = new Square(context, sqSizeInPixels, null, paintBlack, paintBlack, null);
                break;
            case "0bbr":
                square = new Square(context, sqSizeInPixels, null, paintBlack, paintBlack, paintRed);
                break;
            case "0bbr_tr":
                square = new Square(context, sqSizeInPixels, null, paintBlack, paintBlackThick, paintRed);
                break;
            case "0br":
                square = new Square(context, sqSizeInPixels, null, paintBlack, paintRed, null);
                break;
            case "0brr":
                square = new Square(context, sqSizeInPixels, null, paintBlack, paintRed, paintRed);
                break;
            case "0brr_tt":
                square = new Square(context, sqSizeInPixels, null, paintBlackThick, paintRed, paintRed);
                break;
            case "0rb":
                square = new Square(context, sqSizeInPixels, null, paintRed, paintBlack, null);
                break;
            case "0rr":
                square = new Square(context, sqSizeInPixels, null, paintRed, paintRed, null);
                break;
            case "rbb":
                square = new Square(context, sqSizeInPixels, paintRed, paintBlack, paintBlack, null);
                break;
            case "rbr":
                square = new Square(context, sqSizeInPixels, paintRed, paintBlack, paintRed, null);
                break;
            case "rrb":
                square = new Square(context, sqSizeInPixels, paintRed, paintRed, paintBlack, null);
                break;
            case "rrr":
                square = new Square(context, sqSizeInPixels, paintRed, paintRed, paintRed, null);
                break;
            case "00b":
                square = new Square(context, sqSizeInPixels, null, null, paintBlack, null);
                break;
            case "00b_tr":
                square = new Square(context, sqSizeInPixels, null, null, paintBlackThick, null);
                break;
            case "00r":
                square = new Square(context, sqSizeInPixels, null, null, paintRed, null);
                break;
            case "r0b":
                square = new Square(context, sqSizeInPixels, paintRed, null, paintBlack, null);
                break;
            case "rbbr":
                square = new Square(context, sqSizeInPixels, paintRed, paintBlack, paintBlack, paintRed);
                break;
            case "rbbr_tb":
                square = new Square(context, sqSizeInPixels, paintRed, paintBlackThick, paintBlackThick, paintRed);
                break;
            case "rbbr_tr":
                square = new Square(context, sqSizeInPixels, paintRed, paintBlack, paintBlackThick, paintRed);
                break;
            case "rbbr_tt":
                square = new Square(context, sqSizeInPixels, paintRed, paintBlackThick, paintBlack, paintRed);
                break;
            case "rbb_tb":
                square = new Square(context, sqSizeInPixels, paintRed, paintBlackThick, paintBlackThick, null);
                break;
            case "0bb_tb":
                square = new Square(context, sqSizeInPixels, null, paintBlackThick, paintBlackThick, null);
                break;
            case "rbr_tt":
                square = new Square(context, sqSizeInPixels, paintRed, paintBlackThick, paintRed, null);
                break;
            case "rbb_tt":
                square = new Square(context, sqSizeInPixels, paintRed, paintBlackThick, paintBlack, null);
                break;
            case "0br_tt":
                square = new Square(context, sqSizeInPixels, null, paintBlackThick, paintRed, null);
                break;
            case "0bb_tt":
                square = new Square(context, sqSizeInPixels, null, paintBlackThick, paintBlack, null);
                break;
            case "rrb_tr":
                square = new Square(context, sqSizeInPixels, paintRed, paintRed, paintBlackThick, null);
                break;
            case "rbb_tr":
                square = new Square(context, sqSizeInPixels, paintRed, paintBlack, paintBlackThick, null);
                break;
            case "0rb_tr":
                square = new Square(context, sqSizeInPixels, null, paintRed, paintBlackThick, null);
                break;
            case "r0b_tr":
                square = new Square(context, sqSizeInPixels, paintRed, null, paintBlackThick, null);
                break;
            case "0bb_tr":
                square = new Square(context, sqSizeInPixels, null, paintBlack, paintBlackThick, null);
                break;
            default:
                // set the default case to 0bb so we can see it
                Log.d("squareLabel", "This square label is missing.  Please add it: " + squareLabel);
                square = new Square(context, sqSizeInPixels, null, paintBlack, paintBlack, null);
                break;
        }

        return square;
    }

    public int addSquare(View square, int leftMargin, int topMargin, int sqSizeInPixels) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(leftMargin, topMargin, 0, 0);
        square.setLayoutParams(layoutParams);

        square.getLayoutParams().height = sqSizeInPixels;
        square.getLayoutParams().width = sqSizeInPixels;

        int viewId = square.generateViewId();
        square.setId(viewId);

        visibleGraphicSquares.add(square);

        return viewId;
    }

    /*private void getGraphicSquare(String squareLabel, Context context, int leftMargin,
                                     int topMargin, int totalCols, int invertedRowNum, int col) {
        switch (squareLabel) {
            case "000":
                addSquare(context, square_000, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0b0":
                addSquare(context, square_0b0, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0b0_tt":
                addSquare(context, square_0b0_tt, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0b0r":
                addSquare(context, square_0b0r, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0bb":
                addSquare(context, square_0bb, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0bbr":
                addSquare(context, square_0bbr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0bbr_tr":
                addSquare(context, square_0bbr_tr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0br":
                addSquare(context, square_0br, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0brr":
                addSquare(context, square_0brr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0brr_tt":
                addSquare(context, square_0brr_tt, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0rb":
                addSquare(context, square_0rb, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0rr":
                addSquare(context, square_0rr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rbb":
                addSquare(context, square_rbb, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rbr":
                addSquare(context, square_rbr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rrb":
                addSquare(context, square_rrb, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rrr":
                addSquare(context, square_rrr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "00b":
                addSquare(context, square_00b, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "00b_tr":
                addSquare(context, square_00b_tr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "00r":
                addSquare(context, square_00r, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "r0b":
                addSquare(context, square_r0b, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rbbr":
                addSquare(context, square_rbbr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rbbr_tb":
                addSquare(context, square_rbbr_tb, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rbbr_tr":
                addSquare(context, square_rbbr_tr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rbbr_tt":
                addSquare(context, square_rbbr_tt, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rbb_tb":
                addSquare(context, square_rbb_tb, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0bb_tb":
                addSquare(context, square_0bb_tb, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rbr_tt":
                addSquare(context, square_rbr_tt, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rbb_tt":
                addSquare(context, square_rbb_tt, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0br_tt":
                addSquare(context, square_0br_tt, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0bb_tt":
                addSquare(context, square_0bb_tt, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rrb_tr":
                addSquare(context, square_rrb_tr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "rbb_tr":
                addSquare(context, square_rbb_tr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0rb_tr":
                addSquare(context, square_0rb_tr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "r0b_tr":
                addSquare(context, square_r0b_tr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            case "0bb_tr":
                addSquare(context, square_0bb_tr, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
            default:
                // set the default case to 0bb so we can see it
                Log.d("squareLabel", squareLabel);
                addSquare(context, square_000, invertedRowNum, col, totalCols, leftMargin, topMargin);
                break;
        }
    } */

    /*public void addSquare(Context context, int imgResource, int rowNum, int colNum, int totalCols,
                                  int leftMargin, int topMargin) {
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

        visibleGraphicSquares.add(image);

        // Add the row number if needed
        addRowNumber(context, imgResource, rowNum, colNum, totalCols, viewId);
    } */

    private void addRowNumber(Context context, String squareCode, int rowNum, int colNum, int totalCols, int viewId) {
        // Now add the row number containing textview where appropriate
        /* NOTE:
         * Odd numbered row numbers are on the right side, and even row numbers are on the left side
         */
        // Flag to tell if we are on the left half of the graphic image or not
        boolean leftSide = totalCols / 2 > colNum;
        int actualRowNum = rowNum - (rowStartOffset - 2);
        if ((squareCode.equals("rbb") ||
                squareCode.equals("r0b") ||
                squareCode.equals("r0b_tr") ||
                squareCode.equals("rbb_tt") ||
                squareCode.equals("rbb_tr") ||
                squareCode.equals("rbb_tb") ||
                squareCode.equals("rrb") ||
                squareCode.equals("rrb_tr") ||
                squareCode.equals("rbbr") ||
                squareCode.equals("rbbr_tt") ||
                squareCode.equals("rbbr_tr") ||
                squareCode.equals("rbbr_tb")) &&
                leftSide &&
                actualRowNum % 2 == 0 &&
                actualRowNum > 0) {
            // We have a square that we want the number to align its left edge to (a left side row number to display)
            TextView textView = new TextView(context);
            RelativeLayout.LayoutParams tvparams = new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            tvparams.addRule(RelativeLayout.ALIGN_LEFT, viewId);
            tvparams.addRule(RelativeLayout.ALIGN_BOTTOM, viewId);
            tvparams.setMargins(4, 0, 0, 1);
            textView.setLayoutParams(tvparams);
            textView.setTextSize(12);
            textView.setPadding(5, 0, 5, 0);
            textView.setTypeface(textView.getTypeface(), Typeface.BOLD_ITALIC);
            textView.setTextColor(context.getResources().getColor(R.color.bright_white));
            textView.setBackground(context.getResources().getDrawable(R.drawable.img_row_num_circle));
            textView.setIncludeFontPadding(false);
            textView.setText(Integer.toString(actualRowNum));

            // Add it to the arraylist so we can add it on later
            rowLabels.add(textView);
        } else if ((squareCode.equals("0br") ||
                squareCode.equals("0br_tt") ||
                squareCode.equals("00r") ||
                squareCode.equals("0rr") ||
                squareCode.equals("0brr") ||
                squareCode.equals("0brr_tt")) &&
                !leftSide &&
                actualRowNum % 2 == 1 &&
                actualRowNum > 0) {
            // We have a square that we want the number to align its right edge to (a right side row number)
            TextView textView = new TextView(context);
            RelativeLayout.LayoutParams tvparams = new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            tvparams.addRule(RelativeLayout.ALIGN_RIGHT, viewId);
            tvparams.addRule(RelativeLayout.ALIGN_BOTTOM, viewId);
            tvparams.setMargins(0, 0, 4, 1);
            textView.setLayoutParams(tvparams);
            textView.setTextSize(12);
            textView.setPadding(5, 0, 5, 0);
            textView.setTypeface(textView.getTypeface(), Typeface.BOLD_ITALIC);
            textView.setTextColor(context.getResources().getColor(R.color.bright_white));
            textView.setBackground(context.getResources().getDrawable(R.drawable.img_row_num_circle));
            textView.setIncludeFontPadding(false);
            textView.setText(Integer.toString(rowNum - (rowStartOffset - 2)));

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
        int[] topOfGraphic = new int[cols];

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

    public void addRowCountTextviews(ArrayList<ViewAndPosition> tvArray, RelativeLayout relativeLayout) {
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

    public void addShelfTextView(Context context, int sqSizeInPixels, int leftSquareCount,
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

        columnLabels.add(textView);
    }

    public void outputGraphicToLogcat() {
        int arrayRows = booleanGraphicArray[0].length;
        int arrayCols = booleanGraphicArray.length;

        StringBuilder testOutput = new StringBuilder();
        for (int i = 0; i < arrayRows; i++) {
            for (int j = 0; j < arrayCols; j++) {
                if (booleanGraphicArray[j][i]) {
                    testOutput.append("0 ");
                } else {
                    testOutput.append("  ");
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

        double bustMeasurement = project.getBodyChestBust() + project.getBodyChestBustEase();
        int initialBindOff;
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
        if (armholeHeight > 3.5) {
            // We need to shorten the armhole height
            int rowsToShorten = (int) Math.ceil((armholeHeight - 3.5) * project.getSwRowsPerInch());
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
        } else if (armholeHeight <= 1.0) {
            // We need to split the drops into more drops
            int safetyCounter = 0;
            int stsToMove;
            int tempHolder;
            while ((armholeHeight <= 1.0) && (safetyCounter < stitchDrops.size())) {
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
                                                    boolean distributeZeroes) {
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
