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

import com.shirleypaden.android.handknitgarmentdesign.R;

import java.util.ArrayList;
import java.util.Collections;

public class Sleeve extends Sweater {
    int centerCapStsWidth = 0;
    int centerCapStsHeight = 0;

    public Sleeve(Project project) {
        // We need the bottom of this graphic to be red
        bottomEdgeRed = true;

        boolean imperial = project.isUnitsImperial();

        boolean[][] centerCapArray;
        if (project.getProjType() == "Dropped Shoulder") {
            // We don't have a sleeve cap with the dropped shoulder, so we just need to calculate the width of what would have been the sleeve cap array and then make an empty array of that width
            double upperArmMeas = project.getBodyUpperArm() + project.getBodyUpperArmEase();
            if (project.getStsCountAutoManual() == 0) {
                // Auto, so do rounding based on what the upper arm regularly rounded tells us
                centerCapStsWidth = (int) roundRegular(upperArmMeas * project.getSwStsPerInch()) + project.getSwSelvedgeSts();
            } else {
                if (isStitchCountEvenSleeve(project)) {
                    // Make sure sts in sleeve is even
                    centerCapStsWidth = (int) roundToNearestEven(upperArmMeas * project.getSwStsPerInch()) + project.getSwSelvedgeSts();
                } else {
                    // Make sure sts in sleeve is odd
                    centerCapStsWidth = (int) roundToNearestOdd(upperArmMeas * project.getSwStsPerInch()) + project.getSwSelvedgeSts();
                }
            }
            centerCapArray = new boolean[centerCapStsWidth][1];
            centerCapStsHeight = 0;
        } else {
            // Get the sleeve cap
            centerCapArray = generateCenterCapArray(imperial, project);

            // Now calculate how wide the bottom of the sleeve cap is in sts
            centerCapStsWidth = centerCapArray.length;
            centerCapStsHeight = centerCapArray[0].length;
        }

        // And then generate the bottom of the sleeve
        boolean[][] lowerSleeveArray = generateLowerSleeveArray(imperial, project, centerCapStsWidth);

        // Now join both together
        booleanGraphicArray = joinSleeveGraphics(centerCapArray, lowerSleeveArray);

        // Set our default values
        setGraphicVisualValues(-1, project.getSwSelvedgeSts());
    }

    private boolean[][] joinSleeveGraphics(boolean[][] centerCapArray, boolean[][] lowerSleeveArray) {
        int totalRows = centerCapArray[0].length + lowerSleeveArray[0].length;
        int totalCols = Math.max(centerCapArray.length, lowerSleeveArray.length);

        boolean[][] centeredCenterCap = centerGraphicArrayInNewArray(centerCapArray, totalCols);
        boolean[][] centeredLowerSleeve = centerGraphicArrayInNewArray(lowerSleeveArray, totalCols);

        boolean[][] joinedSleeveGraphic = new boolean[totalCols][totalRows];
        int centerCapRows = centeredCenterCap[0].length;
        int lowerSleeveRows = centeredLowerSleeve[0].length;
        for (int i = 0; i < totalCols; i++) {
            // Add sleeve cap graphic
            for (int j = 0; j < centerCapRows; j++) {
                joinedSleeveGraphic[i][j] = centeredCenterCap[i][j];
            }
            // Add lower sleeve graphic
            for (int k = 0; k < lowerSleeveRows; k++) {
                joinedSleeveGraphic[i][centerCapRows + k] = centeredLowerSleeve[i][k];
            }
        }
        return joinedSleeveGraphic;
    }

    private boolean[][] generateLowerSleeveArray(boolean imperial, Project project, int centerCapStsWidth) {
        /* From a phone conversation with Shirley on 4/11/19:
         * The rest of the sleeve starts with a 2.5 inch work even section that is the width
         * of the bottom of the sleeve cap. Then taper in or out (or no taper is possible also
         * down the length of the arm to the wrist. Finally work even for 1 inch at the wrist.
         */

        // Make even/odd based on centerCapStsWidth being even or odd
        boolean even = centerCapStsWidth % 2 == 0;

        double sleeveLength;
        if (project.getProjType() == "Dropped Shoulder") {
            // From page 95 of KDW: "the sleeve length is determined by subtracting half of the planned garment width at the bust from the center-neck-to-wrist measurement." Since bust is a circumference measurement, and therefore the width is half of that, and we need half of that number, take the bust and divide by 4.
            sleeveLength = project.getBodyNeckToWrist() - ((project.getBodyChestBust() + project.getBodyChestBustEase()) / 4);
        } else {
            sleeveLength = project.getBodySleeveLength();
        }
        double wristMeas = project.getBodyWristBottom() + project.getBodyWristBottomEase();

        // Calculate rows in upper work even section (2.5 inches), and wrist work even section (0 inch), and the taper section
        int rowsInUpperWorkEven = 0;
        int rowsInTaperSection = 0;
        int rowsInLowerWorkEven = 0;
        double measUpperWorkEven = 0.0;
        if ((imperial && (sleeveLength > 4.0)) || (!imperial && (sleeveLength > (4.0 * 2.54)))) {
            measUpperWorkEven = 2.5;
        } else {
            // It's a short sleeve so we shorten the work even
            measUpperWorkEven = 0.75;
        }
        // Per email on June 20 2019 Shirley wanted to remove the lower work even from being 1" to 0"
        double measLowerWorkEven = 0.0;
        int rowsTotalSleeve = (int) roundToNearestEven(sleeveLength * project.getSwRowsPerInch());
        if (!imperial) {
            measUpperWorkEven *= 2.54;
            measLowerWorkEven *= 2.54;
        }
        double measTaper = sleeveLength - measUpperWorkEven - measLowerWorkEven;

        //rowsInUpperWorkEven = roundToNearestEven(startVal: measUpperWorkEven * project.rowsPerInch)
        rowsInTaperSection = (int) roundToNearestEven(measTaper * project.getSwRowsPerInch());
        rowsInLowerWorkEven = (int) roundToNearestEven(measLowerWorkEven * project.getSwRowsPerInch());
        rowsInUpperWorkEven = rowsTotalSleeve - rowsInTaperSection - rowsInLowerWorkEven;

        // Check that our sleeve length is long enough
        if (rowsInTaperSection <= 0) {
            // TODO - we need to throw an error here
        }

        // Sts in lower work even
        int colsInLowerWorkEven = 0;
        if (even) {
            colsInLowerWorkEven = (int) roundToNearestEven(wristMeas * project.getSwStsPerInch()) + project.getSwSelvedgeSts();
        } else {
            colsInLowerWorkEven = (int) roundToNearestOdd(wristMeas * project.getSwStsPerInch()) + project.getSwSelvedgeSts();
        }

        // We should only drop one stitch at a time on each side, so decrease the bust work even and increase the taper section if needed
        // Remove an extra sts drop since we automatically drop one initially
        int stsDropEachSide = Math.max(0, ((centerCapStsWidth - colsInLowerWorkEven) / 2) - 1);
        double slopeOfDrops = ((double) stsDropEachSide) / (((double) rowsInTaperSection) / 2.0);
        while (slopeOfDrops > 1 && rowsInUpperWorkEven > 3) {
            if (slopeOfDrops > 1) {
                // Decrease bust work even and increase the taper section
                rowsInTaperSection += 2;
                rowsInUpperWorkEven = rowsTotalSleeve - rowsInTaperSection - rowsInLowerWorkEven;
            }
            slopeOfDrops = ((double) stsDropEachSide) / (((double) rowsInTaperSection) / 2.0);
        }

        if (project.getProjType() != "Dropped Shoulder") {
            // Dropped shoulder does not have a cap, so we need to leave an even number of rows if we are doing the dropped shoulder.  If we are not, we need to make sure the upper work even section is odd (because there is one row on the bottom of the sleeve cap already, thus making it even)
            rowsInUpperWorkEven -= 1;
        }

        // Generate upper work even section
        boolean[][] upperWorkEvenGraphicArray = generateWorkEvenSection(rowsInUpperWorkEven, centerCapStsWidth);

        // Generate wrist work even section
        boolean[][] lowerWorkEvenGraphicArray = generateWorkEvenSection(rowsInLowerWorkEven, colsInLowerWorkEven);

        // Generate taper
        boolean[][] taperSectionGraphicArray = generateTaperSection(rowsInTaperSection, centerCapStsWidth, colsInLowerWorkEven, true);

        // Now put all three sections together
        int totalCols = Math.max(centerCapStsWidth, Math.max(taperSectionGraphicArray.length, colsInLowerWorkEven));
        int totalRows = upperWorkEvenGraphicArray[0].length + taperSectionGraphicArray[0].length + lowerWorkEvenGraphicArray[0].length;
        boolean[][] lowerSleeveGraphicArray = new boolean[totalCols][totalRows];
        // Upper
        int rowCounter = 0;
        boolean[][] centeredUpperWorkEvenGraphicArray = centerGraphicArrayInNewArray(upperWorkEvenGraphicArray, totalCols);
        for (int i = 0; i < centeredUpperWorkEvenGraphicArray.length; i++) {
            for (int j = 0; j < centeredUpperWorkEvenGraphicArray[0].length; j++) {
                lowerSleeveGraphicArray[i][j] = centeredUpperWorkEvenGraphicArray[i][j];
            }
        }
        // Taper
        rowCounter = centeredUpperWorkEvenGraphicArray[0].length;
        boolean[][] centeredTaperSectionGraphicArray = centerGraphicArrayInNewArray(taperSectionGraphicArray, totalCols);
        for (int i = 0; i < centeredTaperSectionGraphicArray.length; i++) {
            for (int j = 0; j < centeredTaperSectionGraphicArray[0].length; j++) {
                lowerSleeveGraphicArray[i][rowCounter + j] = centeredTaperSectionGraphicArray[i][j];
            }
        }
        // Lower
        rowCounter = centeredUpperWorkEvenGraphicArray[0].length + centeredTaperSectionGraphicArray[0].length;
        boolean[][] centeredLowerWorkEvenGraphicArray = centerGraphicArrayInNewArray(lowerWorkEvenGraphicArray, totalCols);
        for (int i = 0; i < centeredLowerWorkEvenGraphicArray.length; i++) {
            for (int j = 0; j < centeredLowerWorkEvenGraphicArray[0].length; j++) {
                lowerSleeveGraphicArray[i][rowCounter + j] = centeredLowerWorkEvenGraphicArray[i][j];
            }
        }

        return lowerSleeveGraphicArray;
    }

    private boolean[][] generateCenterCapArray(boolean imperial, Project project) {
        // Section 1: Armhole Bind-Off Match
        ArrayList<Integer> armholeStitchDrops = new ArrayList<>();
        try {
            armholeStitchDrops = armholeStitchDropsArrayList(project);
        } catch (Exception e) {
            Log.e("Sleeve Error 1", e.getMessage());
            // TODO - need to throw error to kick user back
        }

        // Reverse it so the largest drop is first
        Collections.reverse(armholeStitchDrops);
        int firstDrop = armholeStitchDrops.get(0);

        // Section 4: Final Bind-Off
        // From pg 85 of KDW:
        // First divide the upper arm width by 4, then subtract 1/4" (6 mm) from this number.
        double upperArmMeasurement = project.getBodyUpperArm() + project.getBodyUpperArmEase();
        double finalBindOffWidth;
        if (imperial) {
            finalBindOffWidth = (upperArmMeasurement / 4.0) - 0.25;
        } else {
            finalBindOffWidth = (upperArmMeasurement / 4.0) - (0.25 * 2.54);
        }

        // Multiply by stitch gauge to get the number of stitches in this width
        // OLD - We round up to the nearest even/odd (based on if the upper arm stitch count is even or odd (per email to Shirley on 4/11/17)
        // NEW - Round to the nearest even or odd depending on what the user selected for even/odd sts count
        int stsInFinalBindOff;
        if (project.getStsCountAutoManual() == 0) {
            // Auto, so do rounding based on what the upper arm regularly rounded tells us
            double upperArmStsDouble = upperArmMeasurement * project.getSwStsPerInch();
            if (roundRegular(upperArmStsDouble) % 2 == 0) {
                // Round to nearest even
                stsInFinalBindOff = (int) roundToNearestEven(finalBindOffWidth * project.getSwStsPerInch());
            } else {
                // Round to the nearest odd
                stsInFinalBindOff = (int) roundToNearestOdd(finalBindOffWidth * project.getSwStsPerInch());
            }
        } else {
            // Manual
            if (isStitchCountEvenSleeve(project)) {
                // Make sure stsInFinalBindOff is even
                stsInFinalBindOff = (int) roundToNearestEven(finalBindOffWidth * project.getSwStsPerInch());
            } else {
                // Make sure stsInFinalBindOff is odd
                stsInFinalBindOff = (int) roundToNearestOdd(finalBindOffWidth * project.getSwStsPerInch());
            }
        }

        // Section 3: Top Slope
        // From pg 86 of KDW
        // 2" of stitches (1" on each side) are bound off over this final 0.5" of rows
        // Use the rounded stitch and row gauges so we end up with an even number (so we can evenly split it for both sides.
        // Per Shirley email 7/28/18, we must round the stitch gauge to the nearest even number in this calculation.
        int stsToBeBoundOffInTopSlope;
        int rowsToWorkTheFinalBindOffs;
        if (imperial) {
            stsToBeBoundOffInTopSlope = (int) roundToNearestEven(project.getSwStsPerInch() * 2.0);
            // The bind-off must occur over an even number of rows (final 0.5" of rows)
            rowsToWorkTheFinalBindOffs = (int) roundToNearestEven(0.5 * project.getSwRowsPerInch());
        } else {
            stsToBeBoundOffInTopSlope = (int) roundToNearestEven(project.getSwStsPerInch() * 2.0 * 2.54);
            rowsToWorkTheFinalBindOffs = (int) roundToNearestEven(0.5 * 2.54 * project.getSwRowsPerInch());
        }

        if (rowsToWorkTheFinalBindOffs == 0) {
            Log.e("Sleeve Error 2", "Error starting in Sleeve.java, method generateCenterCapArray, rowsToWorkTheFinalBindOffs is 0: Divide by zero.");
            // TODO - need to throw error to kick user back
        }

        ArrayList<Integer> topSlopeBindOffs = new ArrayList<>();
        int stsBoundOffAlready = 0;
        int avgDrop = stsToBeBoundOffInTopSlope / rowsToWorkTheFinalBindOffs;
        for (int a = 0; a < (rowsToWorkTheFinalBindOffs / 2); a++) {
            if (a == ((rowsToWorkTheFinalBindOffs / 2) - 1)) {
                topSlopeBindOffs.add((stsToBeBoundOffInTopSlope / 2) - stsBoundOffAlready);
            } else {
                topSlopeBindOffs.add(avgDrop);
                stsBoundOffAlready = stsBoundOffAlready + avgDrop;
            }
        }

        // Section 2: Center Cap
        double halfOfFinalBindOffWidth = finalBindOffWidth / 2.0;
        double estCapLen;
        double bustMeasurement = project.getBodyChestBust() + project.getBodyChestBustEase();
        /* From pg 84 in KDW:
         * For a proper fit when the pieces are seamed, the cap must be a few inches shorter than the
         * armhole depth (underarm to shoulder).
         * In general, the difference between the length of the sleeve cap and the length of the
         * armhole is based on the bust/chest circumference.  Typically, for bust/chest circumferences
         * <= 30" (76 cm), the difference is 2" (5 cm);
         * between 30" and 48" (76 and 122 cm), the difference is 3" (7.5 cm);
         * > 48" (122 cm), the difference is 4" (10 cm); */
        if (imperial) {
            if (bustMeasurement < 30) {
                estCapLen = 2.0;
            } else if (bustMeasurement >= 30 && bustMeasurement <= 48) {
                estCapLen = 3.0;
            } else {
                estCapLen = 4.0;
            }
        } else {
            if (bustMeasurement < 30 * 2.54) {
                estCapLen = 2.0 * 2.54;
            } else if (bustMeasurement >= 30 * 2.54 && bustMeasurement <= 48 * 2.54) {
                estCapLen = 3.0 * 2.54;
            } else {
                estCapLen = 4.0 * 2.54;
            }
        }

        double armholeDepth = project.getBodyArmholeDepth() + project.getBodyArmholeDepthEase();
        double totalCapLen = armholeDepth - (estCapLen / 2.0) - halfOfFinalBindOffWidth;
        // Round to nearest even after multiplying totalCapLen and rows per inch together
        int totalRowsInCenterCap = (int) roundToNearestEven(totalCapLen * project.getSwRowsPerInch());

        // We need to make sure that the stsInUpperArm minus stsInFinalBindOff is an even number, so both need to be odd or both need to be even.
        int stsInUpperArm;
        if (stsInFinalBindOff % 2 == 0) {
            // We are using stsInFinalBindOff here because we figured out above whether or not this was even or odd already
            // Make sure stsInUpperArm is even
            stsInUpperArm = (int) roundToNearestEven(upperArmMeasurement * project.getSwStsPerInch()) + project.getSwSelvedgeSts();
        } else {
            // Make sure stsInUpperArm is odd
            stsInUpperArm = (int) roundToNearestOdd(upperArmMeasurement * project.getSwStsPerInch()) + project.getSwSelvedgeSts();
        }

        int totalStitchesToDropInCenterCap = stsInUpperArm - (2 * firstDrop) - stsToBeBoundOffInTopSlope - stsInFinalBindOff;
        int totalRowsToDropOverCenterCap = totalRowsInCenterCap - 2 - rowsToWorkTheFinalBindOffs;

        if (totalRowsToDropOverCenterCap < 0) {
            Log.e("Sleeve Error 3", "Error starting in Sleeve.java, method generateCenterCapArray, totalRowsToDropOverCenterCap is less than zero.");
            // TODO - need to throw error to kick user back
        }

        ArrayList<Integer> centerCapStsDrops = shapingFormulaCenterCap(totalRowsToDropOverCenterCap, totalStitchesToDropInCenterCap);

        // **********************************
        // Create whole array of stitch drops
        // **********************************
        int centerCapArrayCols = (2 * firstDrop) + stsInFinalBindOff + stsToBeBoundOffInTopSlope + totalStitchesToDropInCenterCap;
        int centerCapArrayRows = 1 + 2 + 2 + rowsToWorkTheFinalBindOffs + centerCapStsDrops.size();
        int colNum = 0;
        int hiddenSquares = centerCapArrayRows;

        boolean[][] centerCapGraphicArray = new boolean[centerCapArrayCols][centerCapArrayRows];

        // Left armhole bind-off match (#1)
        hiddenSquares = hiddenSquares - 2;
        for (int i = 0; i < firstDrop; i++) {
            graphicArrayColumn(centerCapGraphicArray, i, hiddenSquares, centerCapArrayRows);
            colNum += 1;
        }

        // Left half of center cap (#2)
        int halfSizeOfCenterCapStsDrops = centerCapStsDrops.size() / 2;
        for (int j = 0; j < halfSizeOfCenterCapStsDrops; j++) {
            hiddenSquares = hiddenSquares - 2;
            for (int k = 0; k < centerCapStsDrops.get(j); k++) {
                graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
                colNum += 1;
            }
        }

        // Left top slope (#3)
        for (int b = 0; b < topSlopeBindOffs.size(); b++) {
            hiddenSquares = hiddenSquares - 2;
            for (int m = 0; m < topSlopeBindOffs.get(b); m++) {
                graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
                colNum += 1;
            }
        }

        // Final bind-off (#4)
        hiddenSquares = hiddenSquares - 1;
        for (int n = 0; n < stsInFinalBindOff; n++) {
            graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
            colNum += 1;
        }

        // Right top slope (#3)
        Collections.reverse(topSlopeBindOffs);
        for (int c = 0; c < topSlopeBindOffs.size(); c++) {
            hiddenSquares = hiddenSquares + 2;
            for (int q = 0; q < topSlopeBindOffs.get(c); q++) {
                graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
                colNum += 1;
            }
        }

        // Right half of center cap (#2)
        for (int r = 0; r < halfSizeOfCenterCapStsDrops; r++) {
            hiddenSquares = hiddenSquares + 2;
            /* Use [halfSizeOfCenterCapStsDrops + r] here so we start in the middle of the array
             * and continue forward with the sts drops since we already mirrored this array. */
            for (int s = 0; s < centerCapStsDrops.get(halfSizeOfCenterCapStsDrops + r); s++) {
                graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
                colNum += 1;
            }
        }

        // Right armhole bind-off match (#1)
        hiddenSquares = hiddenSquares + 2;
        for (int i = 0; i < firstDrop; i++) {
            graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
            colNum += 1;
        }

        return centerCapGraphicArray;
    }

    private ArrayList<Integer> shapingFormulaCenterCap(int divisor, int dividend) {
        // The divisor represents the rows to drop over
        // The dividend represents the stitches to drop over those rows

        if (divisor == 0) {
            Log.e("Sleeve Error 4", "Error starting in Sleeve.java, method shapingFormulaCenterCap, divisor is 0: Divide by zero.");
            // TODO - need to throw error to kick user back
        }

        int quotient = dividend / divisor;
        int remainder = dividend % divisor;
        ArrayList<Integer> stsList = new ArrayList<>();

        int stsCounter = 0;
        int safetyCounter = 0;

        if (divisor > 0) {
            // Make sure we have rows to drop over, otherwise return an empty arraylist
            if (remainder != 0 && quotient != 0) {
                int expandedRemainder = divisor - remainder;
                int expandedQuotient = quotient + 1;
                double remainderRatioFactorFraction = (double) remainder / (double) expandedRemainder;
                double expandedRemainderRatioFactorFraction = (double) expandedRemainder / (double) remainder;
                int remainderRatioFactor = (int) Math.round(remainderRatioFactorFraction);
                int expandedRemainderRatioFactor = (int) Math.round(expandedRemainderRatioFactorFraction);

                if (remainderRatioFactor == 0) {
                    remainderRatioFactor = 1;
                }
                if (expandedRemainderRatioFactor == 0) {
                    expandedRemainderRatioFactor = 1;
                }

                int quotientCounter = 0;
                int expandedQuotientCounter = 0;
                // Set up first half of the array
                while (stsCounter < (dividend / 2) && safetyCounter < 100) {
                    for (int i = 0; i < remainderRatioFactor; i++) {
                        if (((stsCounter + expandedQuotient) <= (dividend / 2)) && (expandedQuotientCounter < (remainder / 2))) {
                            stsList.add(expandedQuotient);
                            expandedQuotientCounter += 1;
                            stsCounter = stsCounter + expandedQuotient;
                        }
                    }
                    for (int j = 0; j < expandedRemainderRatioFactor; j++) {
                        if (((stsCounter + quotient) <= (dividend / 2)) && (quotientCounter < (expandedRemainder / 2))) {
                            stsList.add(quotient);
                            quotientCounter += 1;
                            stsCounter = stsCounter + quotient;
                        }
                    }
                    safetyCounter += 1;
                }
                // Now add the other half plus any left overs
                if ((stsCounter * 2) != dividend) {
                    // We have some leftover to add
                    int leftOvers = dividend - (stsCounter * 2);
                    int newStsCounter = 0;
                    int quotientCounterAlt = 0;
                    int expandedQuotientCounterAlt = 0;
                    while (newStsCounter < leftOvers && safetyCounter < 10) {
                        for (int i = 0; i < remainderRatioFactor; i++) {
                            if (((newStsCounter + expandedQuotient) <= leftOvers) && (((expandedQuotientCounter * 2) + expandedQuotientCounterAlt) < remainder)) {
                                stsList.add(expandedQuotient);
                                expandedQuotientCounterAlt += 1;
                                newStsCounter = newStsCounter + expandedQuotient;
                            }
                        }
                        for (int j = 0; j < expandedRemainderRatioFactor; j++) {
                            if (((newStsCounter + quotient) <= leftOvers) && (((quotientCounter * 2) + quotientCounterAlt) < expandedRemainder)) {
                                stsList.add(quotient);
                                quotientCounterAlt += 1;
                                stsCounter = stsCounter + quotient;
                            }
                        }
                        safetyCounter += 1;
                    }
                }
                // Now add the other half
                // First make a copy of the original array
                //noinspection unchecked
                ArrayList<Integer> stsListOtherHalf = (ArrayList<Integer>) stsList.clone();
                Collections.reverse(stsListOtherHalf);
                stsList.addAll(stsListOtherHalf);

            } else if (remainder == 0) {
                // This by definition will be mirrored about its center
                while (stsCounter < dividend && safetyCounter < 100) {
                    for (int j = 0; j < divisor; j++) {
                        if ((stsCounter + quotient) <= dividend) {
                            stsList.add(quotient);
                            stsCounter = stsCounter + quotient;
                        }
                    }
                    safetyCounter += 1;
                }
            } else {
                // We encounter this case whenever the totalStitchesToDropInCenterCap is less than the totalRowsToDropOverCenterCap
                /* First we need to figure out how many "extra" rows we will have by simply
                 * subtracting the stitches to drop from the rows to drop over. This will tell us how
                 * many zeros we will have to add to our arraylist. */
                int extraRows = divisor - dividend;
                // Divide the arraylist length by the number of zeros we need to put in so we know where to put them.
                int arrayListSectionLength = Math.round((float) remainder / extraRows);

                // Counters
                int countOfOne = 0;
                int countOfZero = 0;
                boolean insertZero;

                for (int i = 0; i < divisor; i++) {
                    /* Since the quotient will always be 0 in this case, the expanded quotient will always be 1.
                     * This means that we bind off 1 stitch [remainder] times, and insert zeros where they are
                     * needed so we get enough rows. */
                    // First test if it is time to add a zero.

                    if (arrayListSectionLength == 0) {
                        insertZero = false;
                    } else {
                        insertZero = (i + 1) % arrayListSectionLength == 0;
                    }

                    if (insertZero && countOfZero < extraRows) {
                        stsList.add(0);
                        countOfZero += 1;
                    } else if (countOfOne < remainder) {
                        stsList.add(1);
                        countOfOne += 1;
                    } else {
                        stsList.add(0);
                    }
                }
            }
        }
        return stsList;
    }

    @Override
    public void createStitchColumnCountTextviewsAdder(Context context, int sqSizeInPixels) {
        // Add the cast on label at the bottom
        addCastOnLabel(context, sqSizeInPixels, booleanGraphicArray, booleanGraphicArray.length, booleanGraphicArray[0].length);

        // Add the sleeve cap width label
        addSleeveCapWidthLabel(context, sqSizeInPixels);
    }

    private void addSleeveCapWidthLabel(Context context, int sqSizeInPixels) {
        // First make sure there is enough room to add this label
        if (centerCapStsWidth > 15) {
            int desiredLabelWidthColumns = 8;
            // Make sure label is in middle of cap
            int xStart = (booleanGraphicArray.length / 2) - (desiredLabelWidthColumns / 2) + 1; // +1 here is for the padding column on the left of the graphic
            int yStart = centerCapStsHeight;
            if (yStart == 0) {
                // This is the dropped shoulder, and we want to drop the label down a bit
                yStart += 3;
            }

            // Add a label in the middle of the graphic that says "107 + 2 selv = 109 sts"
            int leftMargin = xStart * sqSizeInPixels;
            int topMargin = yStart * sqSizeInPixels - (sqSizeInPixels / 2);
            int labelWidth = desiredLabelWidthColumns * sqSizeInPixels;
            int labelHeight = sqSizeInPixels * 2;
            String textToDisplay = (centerCapStsWidth - selvSts) + " + " + selvSts + " selv = " + centerCapStsWidth + " sts";
            columnLabels.add(getSleeveCapWidthLabel(context, leftMargin, topMargin,
                    labelWidth, labelHeight, textToDisplay));
        }
    }

    private TextView getSleeveCapWidthLabel(Context context, int leftMargin, int topMargin,
                                            int labelWidth, int labelHeight, String textToDisplay){
        TextView textView = new TextView(context);
        RelativeLayout.LayoutParams tvparams = new RelativeLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        tvparams.setMargins(leftMargin, topMargin, 0, 0);
        tvparams.width = labelWidth;
        tvparams.height = labelHeight;

        // This does auto-resizing of font size to fit the textview
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(textView, 1, 24, 1, TypedValue.COMPLEX_UNIT_DIP);

        textView.setLayoutParams(tvparams);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setGravity(Gravity.CENTER);
        textView.setPadding(5, 0, 5, 0);
        textView.setTypeface(textView.getTypeface(), Typeface.BOLD);
        textView.setLines(1);
        textView.setBackgroundColor(context.getResources().getColor(R.color.sp_background));
        textView.setText(textToDisplay);
        return textView;
    }

    @Override
    public void setRowStartOffset(boolean[][] graphicArray) {
        this.rowStartOffset = 1;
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
        out.writeInt(bottomEdgeRed ? 1 : 0);
        out.writeInt(selvSts);
        out.writeInt(centerCapStsWidth);
        out.writeInt(centerCapStsHeight);
    }

    // This is used to regenerate the SleeveCap object. All Parcelables must have a CREATOR that
    // implements these two methods
    public static final Parcelable.Creator<Sleeve> CREATOR = new Parcelable.Creator<Sleeve>() {
        public Sleeve createFromParcel(Parcel in) {
            return new Sleeve(in);
        }

        public Sleeve[] newArray(int size) {
            return new Sleeve[size];
        }
    };

    // Constructor that takes a Parcel and gives you an object populated with it's values
    private Sleeve(Parcel in) {
        int numberOfColumns = in.readInt();
        int numberOfRows = in.readInt();
        booleanGraphicArray = new boolean[numberOfColumns][numberOfRows];
        for (int i = 0; i < numberOfColumns; i++) {
            booleanGraphicArray[i] = in.createBooleanArray();
        }
        rowStartOffset = in.readInt();
        bottomEdgeRed = in.readInt() == 1;
        selvSts = in.readInt();
        centerCapStsWidth = in.readInt();
        centerCapStsHeight = in.readInt();
    }
}
