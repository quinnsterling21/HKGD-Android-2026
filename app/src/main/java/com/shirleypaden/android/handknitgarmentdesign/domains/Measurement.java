package com.shirleypaden.android.handknitgarmentdesign.domains;

/**
 * Created by johnkennedy on 10/19/16.
 */

public class Measurement {
    // measured in inches
    // Array values are {body measurement, ease}
    // Taken from chart on pg 16 of Design Master Class handout
    public double[] bodyShoulderWidth = new double[]{0.0, 0.0};
    public double[] bodyChestBust = new double[]{0.0, 0.0};
    public double[] bodyArmholeDepth = new double[]{0.0, 0.0};
    public double[] bodyRaglanDepth = new double[]{0.0, 0.0};
    public double[] bodyWaist = new double[]{0.0, 0.0};
    public double[] bodyHips = new double[]{0.0, 0.0};
    public double[] bodyNeckWidth = new double[]{0.0, 0.0};
    public double[] bodyNeckDepth = new double[]{0.0, 0.0};
    public double[] bodyLenAtBack = new double[]{0.0, 0.0};
    public double[] bodyLenAtFront = new double[]{0.0, 0.0};
    public double[] bodyLenArmholeToLowerFrontEdge = new double[]{0.0, 0.0};
    public double[] bodySleeveLength = new double[]{0.0, 0.0};
    public double[] bodyUpperArm = new double[]{0.0, 0.0};
    public double[] bodyWristBottom = new double[]{0.0, 0.0};
    public double[] bodyLenWaistToUnderarm = new double[]{0.0, 0.0};
    public double[] bodyLenShoulderToWaist = new double[]{0.0, 0.0};
    public double[] bodyLenWaistToHip = new double[]{0.0, 0.0};
    public double[] bodyLenWaistToBottomEdgeOfGarment = new double[]{0.0, 0.0};
    public double[] bodyCircumferenceOfGarment = new double[]{0.0, 0.0};
    public double[] bodyNeckToWrist = new double[]{0.0, 0.0}; // no ease on this one?

    // swatch gives us the following
    public int stsPerInch = 5;
    public int rowsPerInch = 6;
    public int selvedgeSts = 2;

    // (bust + ease) / 2; divide by 2 for front and back
    public double garmTotalWidth = 0.0;

    // shoulder width (crossback measurement)
    public double garmShoulderWidth = bodyShoulderWidth[0];

    public double garmNeckWidth = 0.0;
    public double garmHorizontalShoulderByNeck = 0.0;
    public double garmTotalLength = 0.0;

    // Shoulder shaping is raglan depth vs shoulder depth
    // (what is the latter? Email out to Shirley on 10/18)
    public double garmShoulderShapingDepth = 0.0;

    public double garmArmholeDepth = 0.0;
    public double garmNeckDepth = 0.0;


    public void initializeVarsForTesting() {
        bodyShoulderWidth[0] = 13.5;
        bodyChestBust[0] = 33.0;
        bodyChestBust[1] = 2.0;
        bodyArmholeDepth[0] = 8.25;
        bodyLenAtBack[0] = 22.25;
        bodyNeckDepth[0] = 1.0;
        bodyNeckWidth[0] = 6.75;

        // Bottom dimension of basic chart
        garmTotalWidth = (bodyChestBust[0] + bodyChestBust[1]) / 2;

        // Shirley's example uses 50% of Shoulder Width
        garmNeckWidth = 0.50 * bodyShoulderWidth[0];

        garmHorizontalShoulderByNeck = ((bodyShoulderWidth[0] + bodyShoulderWidth[1])
                - garmNeckWidth) / 2;
        garmTotalLength = bodyLenAtBack[0] + bodyLenAtBack[1];

        // Example uses 1"
        // Todo - add formula here once Shirley clarifies
        garmShoulderShapingDepth = 1.0;

        garmArmholeDepth = bodyArmholeDepth[0] + bodyArmholeDepth[1];

        // TODO - is there a formula for this or is it entered by the user?  Need to ask!
        garmNeckDepth = 2.5;
    }

    public double[] getDimensClassicBody() {
        double[] classicBodyDimens = new double[11];

        // left side of chart
        classicBodyDimens[0] = garmTotalLength;
        classicBodyDimens[1] = garmShoulderShapingDepth;
        classicBodyDimens[2] = garmTotalLength - garmShoulderShapingDepth;

        // top of chart
        classicBodyDimens[3] = garmNeckWidth;
        classicBodyDimens[4] = garmHorizontalShoulderByNeck;
        classicBodyDimens[5] = bodyShoulderWidth[0] + bodyShoulderWidth[1];

        // right side of chart
        classicBodyDimens[6] = garmArmholeDepth;
        classicBodyDimens[7] = garmNeckDepth;
        classicBodyDimens[8] = garmArmholeDepth - garmNeckDepth;
        classicBodyDimens[9] = garmTotalLength - (garmShoulderShapingDepth + garmArmholeDepth);

        // bottom of chart
        classicBodyDimens[10] = garmTotalWidth;

        return classicBodyDimens;
    }

}
