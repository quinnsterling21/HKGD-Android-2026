package com.shirleypaden.android.handknitgarmentdesign.domains;

public class Taper_not_used extends Sweater {
    /*@Override
    public String getSquareCode(boolean[][] graphicArray, int col, int row,
                                int invertedRowNum, int centerColumnOffset) {
        String squareLabel = "";

        // Check left side
        if (col > (graphicArray.length / 2)) {
            // We are past the middle, so we want the left edge to be blank (0)
            squareLabel += "0";
        } else if ((col - 1) < 0 || !graphicArray[col - 1][row]) {
            // left edge is red
            squareLabel += "r";
        } else if (graphicArray[col - 1][row]) {
            // left edge is 0 (nothing, i.e. blank)
            squareLabel += "0";
        }

        // Check top side
        if ((row - 1) < 0) {
            // top edge is blank (0)
            squareLabel += "0";
        } else if (!graphicArray[col][row - 1]) {
            // top edge is red
            squareLabel += "r";
        } else if (graphicArray[col][row - 1]) {
            // top edge is black
            squareLabel += "b";
        }

        // Check right side
        if ((col + 1) == leftSideFinalColumn) {
            // right side should be blank
            squareLabel += "0";
        } else if ((col + 1) > (graphicArray.length - 1) || !graphicArray[col + 1][row]) {
            // right edge is red
            squareLabel += "r";
        } else if (graphicArray[col + 1][row]) {
            // right edge is black
            squareLabel += "b";
        }

        // Check if we need a red bottom
        if ((row + 1) == graphicArray[0].length) {
            // If we are at the bottom of the graphic we also want a red bottom
            squareLabel += "r";
        } else if ((row < graphicArray[0].length) && graphicArray[col][row] && !graphicArray[col][row + 1]) {
            // We need a red bottom
            squareLabel += "r";
        }

        // Use (col + 1) here since col starts at 0 and we want to consider the first column as 1
        if (((invertedRowNum + 1) % 10 == 0 && ((col + 1) - centerColumnOffset) % 10 == 0)
                && (squareLabel.equals("rbb") || squareLabel.equals("0bb") || squareLabel.equals("rbbr"))) {
            // We need the top of this row to be thick, and the right side to be thick
            squareLabel += "_tb";
        } else if ((invertedRowNum + 1) % 10 == 0 && (squareLabel.equals("rbr") || squareLabel.equals("rbb")
                || squareLabel.equals("0br") || squareLabel.equals("0bb") || squareLabel.equals("0brr")
                || squareLabel.equals("rbbr") || squareLabel.equals("0b0"))) {
            // We need the top of this row to be thick
            squareLabel += "_tt";
        } else if (((col + 1) - centerColumnOffset) % 10 == 0 && (squareLabel.equals("rrb") || squareLabel.equals("rbb")
                || squareLabel.equals("0rb") || squareLabel.equals("0bb") || squareLabel.equals("00b")
                || squareLabel.equals("0bbr") || squareLabel.equals("rbbr"))) {
            // We need the right side to be thick
            squareLabel += "_tr";
        }

        return squareLabel;
    } */
}
