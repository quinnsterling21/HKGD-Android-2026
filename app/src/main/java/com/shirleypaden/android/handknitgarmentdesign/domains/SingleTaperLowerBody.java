package com.shirleypaden.android.handknitgarmentdesign.domains;

public class SingleTaperLowerBody extends LowerBody {
    public SingleTaperLowerBody(Project project) {
        boolean imperial = project.isUnitsImperial();
        boolean stsEven = isStitchCountEvenBody(project);

        // This will help us with the graphic for the Single Taper lower body
        // Swatch
        double rpi = project.getSwRowsPerInch();
        double spi = project.getSwStsPerInch();
        int selvSts = project.getSwSelvedgeSts();

        // Horizontal measurements
        double measBustTotal = project.getBodyChestBust() + project.getBodyChestBustEase();
        double measWaistTotal = project.getBodyWaist() + project.getBodyWaistEase();
        double measHipsTotal = project.getBodyHips() + project.getBodyHipsEase();

        // Vertical measurements
        // Per Shirley's email on 2/12/18, use 2.5 inches for the bust work even measurement
        double measBustWorkEven;
        if (imperial) {
            measBustWorkEven = 2.5;
        } else {
            measBustWorkEven = 2.5 * 2.54;
        }

        // Per phone conversation with Shirley on 4/11/2019, use 1 inch for the lower work even
        double measBottomWorkEven;
        if (imperial) {
            measBottomWorkEven = 1.0;
        } else {
            measBottomWorkEven = 1.0 * 2.54;
        }

        // Per Craftsy class, work even for 3 inches from the bottom, then start decreasing
        // On 10/18/18 Shirley requested that we have the user pick this value (limited to
        // between 1” and 36”).
        double measHipHeight = project.getBodyHipHeight();

        // Per Shirley's email on 2/12/18, this is waist to bust measurement
        double measWaistToBust = project.getBodyLenWaistToUnderarm();
        double measWaistToHip = project.getBodyLenWaistToHip();

        // If we're cropped, we need to set zero for all of the associated values
        boolean cropped = project.getCropType().equals("Crop");
        if (cropped) {
            measHipHeight = 0.0;
            measWaistToHip = 0.0;
        }

        // If we have a hip to waist measurement, and we have hip height entered, use the hip height value for the lower work even
        if (measWaistToHip > 0.0 && !cropped) {
            // We don't need to do any metric conversion here since the user will enter this value in metric if needed.
            measBottomWorkEven = measHipHeight;
        }

        // Figure out the total height ([bust work even] + [waist to underarm - bust work even] + [waist to hip] + [waist work even]
        double taperHeight = 0.0;
        double upperWidth = measBustTotal;
        double lowerWidth = measWaistTotal;
        if (measWaistToHip > 0.0 && !cropped) {
            lowerWidth = measHipsTotal;
        }
        taperHeight = Math.max(0, measWaistToBust + measWaistToHip - measBustWorkEven - measBottomWorkEven);

        // Calculate stitches across each major measurement
        int stsUpper;
        int stsLower;
        if (stsEven) {
            // We already account for whether or not we are in Auto when calculating stsEven
            // We are even, so make the rest even
            stsUpper = (int) roundToNearestEven(((upperWidth / 2.0) * spi) + (double) selvSts);
            stsLower = (int) roundToNearestEven(((lowerWidth / 2.0) * spi) + (double) selvSts);
        } else {
            // We are odd, so make the rest odd
            stsUpper = (int) roundToNearestOdd(((upperWidth / 2.0) * spi) + (double) selvSts);
            stsLower = (int) roundToNearestOdd(((lowerWidth / 2.0) * spi) + (double) selvSts);
        }

        // And also figure out our narrowest columns
        int narrowestCols = Math.min(stsLower, stsUpper);

        // If narrowestCols is too small, throw error because it will make the graphic break
        if (narrowestCols < (numBlankCols + 2)) {
            // TODO - we need to throw an error here
        }

        // Figure out the stitch drop order
        // Create the graphic array
        boolean[][] stLowerBodyGraphicArray = generateSingleTaperArray(measBustWorkEven,
                measBottomWorkEven, taperHeight, stsUpper, stsLower, rpi);

        // Remove the 'extra' middle columns
        int colsToRemove = narrowestCols - 6;

        boolean[][] smallerBodyGraphicArray = removeMiddleCols(stLowerBodyGraphicArray, colsToRemove);

        booleanGraphicArray = smallerBodyGraphicArray;

        setGraphicVisualValues(colsToRemove, selvSts);
    }

    private boolean[][] generateSingleTaperArray(double bustMeasurement, double bottomMeasurement,
                                                 double taperMeasurement, int stsUpper,
                                                 int stsLower, double rpi) {

        // Calculate rows in upper work even section (2.5 inches), and bottom work even section (1 inch), and the taper section
        int rowsInUpperWorkEven = 0;
        int rowsInTaperSection = 0;
        int rowsInLowerWorkEven = 0;

        double totalMeasurement = bustMeasurement + taperMeasurement + bottomMeasurement;
        int totalMeasuredRows = (int) roundToNearestEven(totalMeasurement * rpi);

        rowsInUpperWorkEven = (int) roundToNearestEven(bustMeasurement * rpi);
        rowsInLowerWorkEven = (int) roundToNearestEven(bottomMeasurement * rpi);
        rowsInTaperSection = totalMeasuredRows - rowsInUpperWorkEven - rowsInLowerWorkEven;

        // Check that our taper length is long enough
        if (rowsInTaperSection <= 0) {
            // TODO - we need to throw an error here
        }

        // Generate upper work even section
        boolean[][] upperWorkEvenGraphicArray = generateWorkEvenSection(rowsInUpperWorkEven, stsUpper);

        // Generate bottom work even section
        boolean[][] lowerWorkEvenGraphicArray = generateWorkEvenSection(rowsInLowerWorkEven, stsLower);

        // Generate taper
        boolean[][] taperSectionGraphicArray = generateTaperSection(rowsInTaperSection, stsUpper, stsLower, false);

        // Now put all three sections together
        int totalCols = Math.max(stsUpper, Math.max(taperSectionGraphicArray.length, stsLower));
        int totalRows = upperWorkEvenGraphicArray[0].length + taperSectionGraphicArray[0].length + lowerWorkEvenGraphicArray[0].length;
        boolean[][] singleTaperGraphicArray = new boolean[totalCols][totalRows];
        // Upper
        int rowCounter = 0;
        boolean[][] centeredUpperWorkEvenGraphicArray = centerGraphicArrayInNewArray(upperWorkEvenGraphicArray, totalCols);
        for (int i = 0; i < centeredUpperWorkEvenGraphicArray.length; i++) {
            for (int j = 0; j < centeredUpperWorkEvenGraphicArray[0].length; j++) {
                singleTaperGraphicArray[i][j] = centeredUpperWorkEvenGraphicArray[i][j];
            }
        }
        // Taper
        rowCounter = centeredUpperWorkEvenGraphicArray[0].length;
        boolean[][] centeredTaperSectionGraphicArray = centerGraphicArrayInNewArray(taperSectionGraphicArray, totalCols);
        for (int i = 0; i < centeredTaperSectionGraphicArray.length; i++) {
            for (int j = 0; j < centeredTaperSectionGraphicArray[0].length; j++) {
                singleTaperGraphicArray[i][rowCounter + j] = centeredTaperSectionGraphicArray[i][j];
            }
        }
        // Lower
        rowCounter = centeredUpperWorkEvenGraphicArray[0].length + centeredTaperSectionGraphicArray[0].length;
        boolean[][] centeredLowerWorkEvenGraphicArray = centerGraphicArrayInNewArray(lowerWorkEvenGraphicArray, totalCols);
        for (int i = 0; i < centeredLowerWorkEvenGraphicArray.length; i++) {
            for (int j = 0; j < centeredLowerWorkEvenGraphicArray[0].length; j++) {
                singleTaperGraphicArray[i][rowCounter + j] = centeredLowerWorkEvenGraphicArray[i][j];
            }
        }

        return singleTaperGraphicArray;
    }
}
