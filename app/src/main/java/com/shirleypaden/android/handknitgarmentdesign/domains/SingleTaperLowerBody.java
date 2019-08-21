package com.shirleypaden.android.handknitgarmentdesign.domains;

import java.util.ArrayList;
import java.util.Collections;

public class SingleTaperLowerBody extends LowerBody {
    public SingleTaperLowerBody(Project project) {
        bottomEdgeRed = true;

        // This will help us with the graphic for the Single Taper lower body
        // Swatch
        double rpi = project.getSwRowsPerInch();
        double spi = project.getSwStsPerInch();
        int selvSts = project.getSwSelvedgeSts();

        // Horizontal measurements
        double measBustTotal = project.getBodyChestBust() + project.getBodyChestBustEase();
        double measHipsTotal = project.getBodyHips() + project.getBodyHipsEase();

        boolean imperial = project.isUnitsImperial();

        // Vertical measurements
        // Per Shirley's email on 2/12/18, use 2.5 inches for this measurement
        double measBustWorkEven = 2.5;
        if (!imperial) {
            measBustWorkEven = measBustWorkEven * 2.54;
        }
        // Per Craftsy class, work even for 3 inches from the bottom, then start decreasing
        // On 10/18/18 Shirley requested that we have the user pick this value (limited to
        // between 1” and 36”).
        double measHipWorkEven = project.getBodyHipHeight();

        boolean cropped = project.getCropType().equals("Crop");
        // If we have a crop top, the lower work even doesn't exist so set it to zero
        if (cropped) {
            measHipWorkEven = 0.0;
        }

        // Per Shirley's email on 2/12/18, this is waist to bust measurement
        double measWaistToBust = project.getBodyLenWaistToUnderarm() + project.getBodyLenWaistToUnderarmEase();
        double measWaistToHip = project.getBodyLenWaistToHip();
        // Make sure hip to waist measurement is at least 1.5 inches
        if (imperial && (measWaistToHip < 1.5)) {
            measWaistToHip = 1.5;
        } else if (!imperial && (measWaistToHip < (1.5 * 2.54))) {
            measWaistToHip = 1.5 * 2.54;
        }

        // Calculate stitches across each major measurement
        boolean stsEven = isStitchCountEvenBody(project);
        int stsBust;
        int stsHips;
        if (project.getStsCountAutoManual() == 0) {
            // Auto, so round to even or odd based on what the front and back neck are doing
            if (stsEven) {
                // We are even, so make the rest even
                stsBust = (int) roundToNearestEven(((measBustTotal / 2.0) * spi) + selvSts);
                stsHips = (int) roundToNearestEven(((measHipsTotal / 2.0) * spi) + selvSts);
            } else {
                // We are odd, so make the rest odd
                stsBust = (int) roundToNearestOdd(((measBustTotal / 2.0) * spi) + selvSts);
                stsHips = (int) roundToNearestOdd(((measHipsTotal / 2.0) * spi) + selvSts);
            }
        } else {
            // Manual
            if (isStitchCountEvenBody(project)) {
                // Make sure sts counts are even
                stsBust = (int) roundToNearestEven(((measBustTotal / 2.0) * spi) + selvSts);
                stsHips = (int) roundToNearestEven(((measHipsTotal / 2.0) * spi) + selvSts);
            } else {
                // Make sure sts counts are odd
                stsBust = (int) roundToNearestOdd(((measBustTotal / 2.0) * spi) + selvSts);
                stsHips = (int) roundToNearestOdd(((measHipsTotal / 2.0) * spi) + selvSts);
            }
        }

        // Figure out widest stitch count
        int totalCols = stsHips;
        if (stsBust > totalCols) {
            totalCols = stsBust;
        }

        // And also figure out our narrowest columns
        int narrowestCols = stsHips;
        if (stsBust < narrowestCols) {
            narrowestCols = stsBust;
        }

        // Figure out the total rows
        double hipToUnderarm = measWaistToHip + measWaistToBust;
        int totalRows = (int) roundToNearestEven(rpi * hipToUnderarm);

        // Calculate rows between the major measurements
        // Rounding up or down here is according to pg 108 of Knitwear Design Workshop
        // 9/18/18 - Changed this to be just round to the nearest even instead of the round up/down to the nearest even as per pg 108
        int rowsBustWorkEven = (int) roundToNearestEven(rpi * measBustWorkEven);
        int rowsHipWorkEven;
        if (cropped) {
            // We need to add one (or two?) rows to the bottom (as the work even) or it will seem
            // like the first stitch drop disappeared
            rowsHipWorkEven = 2;
        } else {
            rowsHipWorkEven = (int) roundToNearestEven(rpi * measHipWorkEven);
        }
        // Whatever is left over goes into the shaping area
        int rowsShapingArea = totalRows - rowsBustWorkEven - rowsHipWorkEven;

        // Figure out stitch drop input values for lower shaping area
        int totalStsDroppedPerSide = (Math.abs(stsHips - stsBust) / 2);

        // Figure out the stitch drop order
        ArrayList<Integer> stShapingStsDrops = linearStitchDropOrder(rowsShapingArea,
                totalStsDroppedPerSide, true);

        // The graphic array
        booleanGraphicArray = new boolean[totalCols][totalRows];

        // Shaping Area
        if (stsBust < stsHips) {
            // This is a reverse single taper, where the hip measurement is wider than the bust
            stTaper(rowsHipWorkEven, rowsBustWorkEven, totalRows, stsBust, stShapingStsDrops,
                    booleanGraphicArray, false);
        } else if (stsBust > stsHips) {
            // This is a regular single taper
            stTaper(rowsBustWorkEven, rowsHipWorkEven, totalRows, stsHips, stShapingStsDrops,
                    booleanGraphicArray, true);
        } else {
            // No increase or decrease, just straight up
            stNoTaper(booleanGraphicArray, stsBust, totalRows);
        }

        // Remove the 'extra' middle columns
        int colsToRemove = narrowestCols - 6;

        booleanGraphicArray = removeMiddleCols(booleanGraphicArray, colsToRemove);

        setGraphicVisualValues(colsToRemove, project.getSwSelvedgeSts());
    }

    private void stTaper(int rowsLowerWorkEven, int rowsUpperWorkEven, int totalRows, int stsMiddleCols,
                         ArrayList<Integer> stsDrops, boolean[][] graphicArray, boolean flip) {
        // Lower work even and lower shaping area
        int shownSquares = rowsLowerWorkEven;
        int colNum = 0;
        int lastIndex = stsDrops.size();

        if (flip) {
            Collections.reverse(stsDrops);
        }

        // Left side
        // Lower shaping area increases
        for (int i = 0; i < stsDrops.size(); i++) {
            for (int j = 0; j < stsDrops.get(i); j++) {
                graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                if (colNum < (graphicArray.length - 1)) {
                    // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                    colNum++;
                }
            }
            if (i < lastIndex) {
                // Each drop happens over 2 rows
                shownSquares = shownSquares + 2;
            }
        }

        // Middle section
        // Since we are including the waist rows add them here
        shownSquares = shownSquares + rowsUpperWorkEven;

        for (int i = 0; i < stsMiddleCols; i++) {
            graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
            if (colNum < (graphicArray.length - 1)) {
                // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                colNum++;
            }
        }

        // Remove the upper work even rows
        shownSquares = shownSquares - rowsUpperWorkEven;

        // Right section
        // First reverse the stitch drops
        Collections.reverse(stsDrops);
        // Lower shaping area increases
        for (int i = 0; i < stsDrops.size(); i++) {
            if (i < lastIndex) {
                shownSquares = shownSquares - 2;
            }
            for (int j = 0; j < stsDrops.get(i); j++) {
                graphicArrayColumn(graphicArray, colNum, totalRows - shownSquares, totalRows);
                if (colNum < (graphicArray.length - 1)) {
                    // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                    colNum++;
                }
            }
        }

        if (flip) {
            flipGraphic(graphicArray);
        }
    }

    private void stNoTaper(boolean[][] graphicArray, int stsWidth, int totalRows) {
        int colNum = 0;
        for (int i = 0; i < stsWidth; i++) {
            graphicArrayColumn(graphicArray, colNum, 0, totalRows);
            if (colNum < (graphicArray.length - 1)) {
                // Only add column if it fits in graphicArray.  This will help us handle cases where the hips and waist are the same measurement
                colNum++;
            }
        }
    }

    private void flipGraphic(boolean[][] graphicArray) {
        int totalCols = graphicArray.length;
        int totalRows = graphicArray[0].length;
        boolean[][] tempGraphicArray = graphicArray;

        // Make a fresh array
        booleanGraphicArray = new boolean[totalCols][totalRows];

        for (int i = 0; i < totalRows; i++) {
            for (int j = 0; j < totalCols; j++) {
                booleanGraphicArray[j][i] = tempGraphicArray[j][totalRows - 1 - i];
            }
        }
    }

    /*@Override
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

    // This is used to regenerate the SingleTaperLowerBody object. All Parcelables must have a CREATOR that
    // implements these two methods
    public static final Parcelable.Creator<SingleTaperLowerBody> CREATOR = new Parcelable.Creator<SingleTaperLowerBody>() {
        public SingleTaperLowerBody createFromParcel(Parcel in) {
            return new SingleTaperLowerBody(in);
        }

        public SingleTaperLowerBody[] newArray(int size) {
            return new SingleTaperLowerBody[size];
        }
    };

    // Constructor that takes a Parcel and gives you an object populated with it's values
    private SingleTaperLowerBody(Parcel in) {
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
    } */
}
