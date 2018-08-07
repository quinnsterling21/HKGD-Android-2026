package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.util.Log;
import android.view.View;

import java.util.ArrayList;
import java.util.Collections;

public class SleeveCap extends SweaterOutline {
    private boolean[][] sleeveCapGraphicArray;

    public SleeveCap(Project project, int sqSizeInPixels, Context context, View rootView) {
        sleeveCapGraphicArray = sleeveCapArray(project);
        createGraphic(sleeveCapGraphicArray, sqSizeInPixels, context, rootView, 0);
    }

    public boolean[][] sleeveCapArray(Project project) {
        // Section 1: Armhole Bond-Off Match
        ArrayList<Integer> armholeStitchDrops = armholeStitchDropsArrayList(project);
        // Reverse it so the largest drop is first
        Collections.reverse(armholeStitchDrops);
        int firstDrop = armholeStitchDrops.get(0);

        // Section 4: Final Bind-Off
        // From pg 85 of KDW:
        // First divide the upper arm width by 4, then subtract 1/4" (6 mm) from this number.
        // Final bind off is even or odd based on whether or not the wrist stitch count is even or odd
        double upperArmMeasurement = project.getBodyUpperArm() + project.getBodyUpperArmEase();
        Log.d("SleeveCap", "upperArmMeasurement: " + upperArmMeasurement);
        Log.d("SleeveCap", "upperArmMeasurement (sts): " + (upperArmMeasurement * project.getSwStsPerInch()));
        double finalBindOffWidth = (upperArmMeasurement / 4.0) - 0.25;
        Log.d("SleeveCap", "finalBindOffWidth: " + finalBindOffWidth);
        // Multiply by stitch gauge to get the number of stitches in this width
        // We round up to the nearest even/odd (based on if the upper arm stitch count is even or odd (per email to Shirley on 4/11/17)
        int stsInFinalBindOff = (int) Math.ceil(finalBindOffWidth * project.getSwStsPerInch());
        // Add the selvedge stitches here (will push out everything else away from the center)
        stsInFinalBindOff += project.getSwSelvedgeSts();
        Log.d("SleeveCap", "stsInFinalBindOff (before rounding): " + stsInFinalBindOff);
        Log.d("Sleeve Cap", "isWristStitchCountEven: " + isWristStitchCountEven(project));
        if (isWristStitchCountEven(project)) {
            // Make sure stsInFinalBindOff is even, if not add one to make it so
            if (stsInFinalBindOff % 2 != 0) {
                stsInFinalBindOff++;
            }
        } else {
            // Make sure stsInFinalBindOff is odd, if not add one to make it so
            if (stsInFinalBindOff % 2 == 0) {
                stsInFinalBindOff++;
            }
        }
        Log.d("SleeveCap", "stsInFinalBindOff (after rounding): " + stsInFinalBindOff);

        // Section 3: Top Slope
        // From pg 86 of KDW
        // 2" of stitches (1" on each side) are bound off over this final 0.5" of rows
        // Use the rounded stitch and row gauges so we end up with an even number (so we can evenly split it for both sides.
        // Per Shirley email 7/28/18, we must round the stitch gauge to the nearest even number in this calculation.
        int stsToBeBoundOffInTopSlope = ((int) roundToNearestEven(project.getSwStsPerInch())) * 2;
        Log.d("SleeveCap", "stsToBeBoundOffInTopSlope: " + stsToBeBoundOffInTopSlope);
        // The bind-off must occur over an even number of rows
        int roundedRowsPerInch = (int) roundToNearestEven(project.getSwRowsPerInch());
        int rowsToWorkTheFinalBindOffs = roundedRowsPerInch / 2;
        Log.d("SleeveCap", "rowsToWorkTheFinalBindOffs (before rounding): " + rowsToWorkTheFinalBindOffs);
        if (rowsToWorkTheFinalBindOffs % 2 != 0) {
            rowsToWorkTheFinalBindOffs++;
        }
        Log.d("SleeveCap", "rowsToWorkTheFinalBindOffs (after rounding): " + rowsToWorkTheFinalBindOffs);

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
        if (bustMeasurement < 30) {
            estCapLen = 2.0;
        } else if (bustMeasurement >= 30 && bustMeasurement <= 48) {
            estCapLen = 3.0;
        } else {
            estCapLen = 4.0;
        }

        double armholeDepth = project.getBodyArmholeDepth() + project.getBodyArmholeDepthEase();
        double totalCapLen = armholeDepth - (estCapLen / 2.0) - halfOfFinalBindOffWidth;
        int totalRowsInCenterCap = (int) (Math.ceil(totalCapLen) * project.getSwRowsPerInch());

        int stsInUpperArm = (int) Math.round(upperArmMeasurement * project.getSwStsPerInch());
        int totalStitchesToDropInCenterCap = stsInUpperArm - (2 * firstDrop) - stsToBeBoundOffInTopSlope - stsInFinalBindOff + project.getSwSelvedgeSts();
        int totalRowsToDropOverCenterCap = totalRowsInCenterCap - 2 - rowsToWorkTheFinalBindOffs;

        ArrayList<Integer> centerCapStsDrops = shapingFormulaCenterCap(totalRowsToDropOverCenterCap, totalStitchesToDropInCenterCap);

        // **********************************
        // Create whole array of stitch drops
        // **********************************
        int centerCapArrayCols = (2 * firstDrop) + stsInFinalBindOff + stsToBeBoundOffInTopSlope + totalStitchesToDropInCenterCap + project.getSwSelvedgeSts();
        int centerCapArrayRows = 1 + 2 + 2 + (rowsToWorkTheFinalBindOffs) + (centerCapStsDrops.size());
        int colNum = 0;
        int hiddenSquares = centerCapArrayRows;

        boolean[][] centerCapGraphicArray = new boolean[centerCapArrayCols][centerCapArrayRows];

        // Left armhole bind-off match (#1)
        hiddenSquares = hiddenSquares - 2;
        for(int i = 0; i < firstDrop; i++) {
            graphicArrayColumn(centerCapGraphicArray, i, hiddenSquares, centerCapArrayRows);
            colNum++;
        }

        // Left half of center cap (#2)
        int halfSizeOfCenterCapStsDrops = centerCapStsDrops.size() / 2;
        for(int j = 0; j < halfSizeOfCenterCapStsDrops; j++) {
            hiddenSquares = hiddenSquares - 2;
            for(int k = 0; k < centerCapStsDrops.get(j); k++) {
                graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
                colNum++;
            }
        }

        // Left top slope (#3)
        for (int b = 0; b < topSlopeBindOffs.size(); b++) {
            hiddenSquares = hiddenSquares - 2;
            for (int m = 0; m < topSlopeBindOffs.get(b); m++) {
                graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
                colNum++;
            }
        }

        // Final bind-off (#4)
        hiddenSquares = hiddenSquares - 1;
        for(int n = 0; n < stsInFinalBindOff; n++) {
            graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
            colNum++;
        }

        // Right top slope (#3)
        Collections.reverse(topSlopeBindOffs);
        for (int c = 0; c < topSlopeBindOffs.size(); c++) {
            hiddenSquares = hiddenSquares + 2;
            for (int q = 0; q < topSlopeBindOffs.get(c); q++) {
                graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
                colNum++;
            }
        }

        // Right half of center cap (#2)
        for (int r = 0; r < halfSizeOfCenterCapStsDrops; r++) {
            hiddenSquares = hiddenSquares + 2;
            /* Use [halfSizeOfCenterCapStsDrops + r] here so we start in the middle of the array
             * and continue forward with the sts drops since we already mirrored this array. */
            for(int s = 0; s < centerCapStsDrops.get(halfSizeOfCenterCapStsDrops + r); s++) {
                graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
                colNum++;
            }
        }

        // Right armhole bind-off match (#1)
        hiddenSquares = hiddenSquares + 2;
        for(int i = 0; i < firstDrop; i++) {
            graphicArrayColumn(centerCapGraphicArray, colNum, hiddenSquares, centerCapArrayRows);
            colNum++;
        }

        //outputGraphicToLogcat(centerCapArrayRows, centerCapArrayCols, centerCapGraphicArray);

        return centerCapGraphicArray;
    }

    private ArrayList<Integer> shapingFormulaCenterCap(int divisor, int dividend) {
        // The divisor represents the rows to drop over
        // The dividend represents the stitches to drop over those rows

        //Log.i("Counts", "Sts: " + dividend);
        //Log.i("Counts", "Rows: " + divisor);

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
                int remainderRatioFactor = remainder / expandedRemainder;
                int expandedRemainderRatioFactor = expandedRemainder / remainder;

                if (remainderRatioFactor == 0) {
                    remainderRatioFactor = 1;
                }
                if (expandedRemainderRatioFactor == 0) {
                    expandedRemainderRatioFactor = 1;
                }

                while (stsCounter < dividend && safetyCounter < 100) {
                    for (int i = 0; i < remainderRatioFactor; i++) {
                        if ((stsCounter + expandedQuotient) <= dividend) {
                            stsList.add(expandedQuotient);
                            stsCounter = stsCounter + expandedQuotient;
                        }
                    }
                    for (int j = 0; j < expandedRemainderRatioFactor; j++) {
                        if ((stsCounter + quotient) <= dividend) {
                            stsList.add(quotient);
                            stsCounter = stsCounter + quotient;
                        }
                    }
                    safetyCounter++;
                }
            } else if (remainder == 0) {
                // This by definition will be mirrored about its center
                while (stsCounter < dividend && safetyCounter < 100) {
                    for (int j = 0; j < divisor; j++) {
                        if ((stsCounter + quotient) <= dividend) {
                            stsList.add(quotient);
                            stsCounter = stsCounter + quotient;
                        }
                    }
                    safetyCounter++;
                }
            } else {
                // We encounter this case whenever the totalStitchesToDropInCenterCap is less than the totalRowsToDropOverCenterCap
                /* First we need to figure out how many "extra" rows we will have by simply
                 * subtracting the stitches to drop from the rows to drop over. This will tell us how
                 * many zeroes we will have to add to our arraylist. */
                int extraRows = divisor - dividend;
                // Divide the arraylist length by the number of zeroes we need to put in so we know where to put them.
                int arrayListSectionLength = Math.round((float) remainder / extraRows);

                // Counters
                int countOfOne = 0;
                int countOfZero = 0;
                boolean insertZero;

                for (int i = 0; i < divisor; i++) {
                    /* Since the quotient will always be 0 in this case, the expanded quotient will always be 1.
                     * This means that we bind off 1 stitch [remainder] times, and insert zeroes where they are
                     * needed so we get enough rows. */
                    // First test if it is time to add a zero.
                    try {
                        insertZero = (i + 1) % arrayListSectionLength == 0;
                    } catch (Exception exception) {
                        Log.d("SLEEVECAP", "arrayListSectionLength is zero: " + exception);
                        insertZero = false;
                    }

                    if (insertZero && countOfZero < extraRows) {
                        stsList.add(0);
                        countOfZero++;
                    } else if (countOfOne < remainder) {
                        stsList.add(1);
                        countOfOne++;
                    } else {
                        stsList.add(0);
                    }
                }
            }
            stsList = mirrorCenterCapArraylist(stsList);
        }
        return stsList;
    }

    private ArrayList<Integer> mirrorCenterCapArraylist(ArrayList<Integer> arrayList) {
        /* If the arraylist size is odd, take the last item and split it into two,
         * and insert one of the new halves right in the middle (for symmetry),
         * unless it is a 1 in which case we should take the first item and split it in two at the front.
         */
        if (arrayList.size() % 2 == 1) {
            int itemToSplit = arrayList.get(arrayList.size() - 1);
            int middlePosition = arrayList.size() / 2;
            int newStsDrop1;
            int newStsDrop2;

            if (itemToSplit == 1) {
                // We should instead take the first item
                itemToSplit = arrayList.get(0);
                newStsDrop1 = itemToSplit / 2;
                newStsDrop2 = itemToSplit - newStsDrop1;
                arrayList.set(0, newStsDrop1);
                arrayList.add(middlePosition, newStsDrop2);
            } else {
                newStsDrop1 = itemToSplit / 2;
                newStsDrop2 = itemToSplit - newStsDrop1;
                arrayList.set(arrayList.size() - 1, newStsDrop1);
                arrayList.add(middlePosition, newStsDrop2);
            }
        }

        // If the arraylist is even, let's make sure it mirrors over its center
        if (arrayList.size() % 2 == 0) {
            ArrayList<Integer> stsListHalf = new ArrayList<>();
            for (int i = 0; i < (arrayList.size() / 2); i++) {
                // Get the left half of the arraylist
                stsListHalf.add(arrayList.get(i));
            }
            // Clear the current stsList
            arrayList.clear();
            // Add the left half
            arrayList.addAll(stsListHalf);
            // Add the right (mirrored) half
            Collections.reverse(stsListHalf);
            arrayList.addAll(stsListHalf);
        }

        return arrayList;
    }

    private boolean isUpperArmStitchCountEven(Project project) {
        int upperArmStitchCount = (int) (Math.round((project.getBodyUpperArm()
                + project.getBodyUpperArmEase()) * project.getSwStsPerInch()));
        return upperArmStitchCount % 2 == 0;
    }

    private boolean isWristStitchCountEven(Project project) {
        Log.d("SleeveCap", "getBodyWristBottom: " + project.getBodyWristBottom());
        Log.d("SleeveCap", "getBodyWristBottomEase: " + project.getBodyWristBottomEase());

        int wristStitchCount = (int) (Math.round((project.getBodyWristBottom()
                + project.getBodyWristBottomEase()) * project.getSwStsPerInch()));
        Log.d("SleeveCap", "Wrist even? " + (wristStitchCount % 2 == 0));

        return wristStitchCount % 2 == 0;
    }
}
