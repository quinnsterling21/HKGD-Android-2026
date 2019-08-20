package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

public class LowerBody extends Sweater {
    int removedCols = 0;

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
            boolean[][] smallerBodyGraphicArray = removeMiddleColsTapers(totalBodyGraphicArray, colsToRemove);

            // Store colsToRemove value
            removedCols = colsToRemove;

            // Set the top of the graphic
            setTopEdgeOfGraphic(smallerBodyGraphicArray);

            booleanGraphicArray = smallerBodyGraphicArray;

            // Set the left final column
            setLeftSideFinalColumn();
        } catch (Exception exception) {
            Log.w("WARNING", "Error in lower body: " + exception);
            // TODO - how do we handle this error? Need to kick back to measurements page with error message.
        }
    }

    @Override
    public void setRowStartOffset(boolean[][] graphicArray) {
        // No offset
        this.rowStartOffset = 1;
    }

    /*override func adjustDefaultLabels(project: Project) {
        // We don't want any shelf labels for this one.
        columnLabels.removeAll()

        // But we need to add the labels for the middle columns that were removed.
        addRemovedColLabels()

        let selvSts = Int(project.selvedgeSts)

        // Add a label at the bottom center of the graphic that says "Cast on 98 + 2 selv = 100 sts"
        // Calculate count of true on bottom of graphic
        var stsCount = 0
        let lastRow = totalGraphicRows - 1
        for i in 0..<totalGraphicCols {
            if booleanGraphicArray[i][lastRow] {
                stsCount = stsCount + 1
            }
        }
        let textToDisplay = "Cast on \(stsCount + removedCols - selvSts) + \(selvSts) selv = \(stsCount + removedCols) sts"
        addCastOnLabel(textToDisplay: textToDisplay)
    }*/

    /*private func addRemovedColLabels() {
        // Add shelf label that displays the count of columns that were removed from the graphic
        var labelFrame: CGRect
        let topRow = 5
        let middleRow = totalGraphicRows / 2
        let bottomRow = totalGraphicRows - 5

        if totalGraphicRows > 20 {
            // Add a TOP label
            labelFrame = CGRect(x: CGFloat(leftSideFinalColumnRemovedCols + 1) * graphicSquareSize, y: CGFloat(topRow) * graphicSquareSize, width: CGFloat(numBlankCols) * graphicSquareSize, height: graphicSquareSize * 3)
            columnLabels.append(getColumnLabel(labelFrame: labelFrame, textToDisplay: "Center \nSts \n- - \(removedCols) - -", numberOfLines: 3))

            // Add a BOTTOM label
            labelFrame = CGRect(x: CGFloat(leftSideFinalColumnRemovedCols + 1) * graphicSquareSize, y: CGFloat(bottomRow) * graphicSquareSize, width: CGFloat(numBlankCols) * graphicSquareSize, height: graphicSquareSize * 3)
            columnLabels.append(getColumnLabel(labelFrame: labelFrame, textToDisplay: "Center \nSts \n- - \(removedCols) - -", numberOfLines: 3))
        }

        // Always add the MIDDLE label
        labelFrame = CGRect(x: CGFloat(leftSideFinalColumnRemovedCols + 1) * graphicSquareSize, y: CGFloat(middleRow) * graphicSquareSize, width: CGFloat(numBlankCols) * graphicSquareSize, height: graphicSquareSize * 3)
        columnLabels.append(getColumnLabel(labelFrame: labelFrame, textToDisplay: "Center \nSts \n- - \(removedCols) - -", numberOfLines: 3))
    }*/

    /*override func getRowLabelFrame(row: Int, col: Int, squareSize: CGFloat) -> CGRect {
        // Returns the frame for the graphic square we need to create
        let evenCount = (booleanGraphicArray.count / 2) % 2 == 0
        let leftSide = col < (booleanGraphicArray.count / 2)
        var rightSide: Bool
        if evenCount {
            rightSide = col >= (booleanGraphicArray.count / 2)
        } else {
            rightSide = col > (booleanGraphicArray.count / 2)
        }

        if leftSide {
            // If we are on the left half of the graphic, we want the row label to be left of the square it is associated with
            return CGRect(x: (CGFloat(col) * squareSize) - squareSize, y: CGFloat(row) * squareSize, width: squareSize, height: squareSize)
        } else if rightSide {
            // Otherwise the row label should be right of the square is is associated with
            return CGRect(x: (CGFloat(col) * squareSize) + squareSize, y: CGFloat(row) * squareSize, width: squareSize, height: squareSize)
        } else {
            // Default case, add the row number frame right on top of the square it is associated with, just like the other graphics
            return CGRect(x: CGFloat(col) * squareSize, y: CGFloat(row) * squareSize, width: squareSize, height: squareSize)
        }
    }*/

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
    }
}
