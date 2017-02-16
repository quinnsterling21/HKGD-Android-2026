package com.shirleypaden.android.handknitgarmentdesign.domains;

/**
 * Created by johnkennedy on 10/19/16.
 */

public class BodyMeasurement {
    // measured in inches
    // Array values are {body measurement, ease}
    // Taken from chart on pg 16 of Design Master Class handout
    private Long bodyMeasurementId;
    private Long projectId;
    private double bodyShoulderWidth;
    private double bodyShoulderWidthEase;
    private double bodyChestBust;
    private double bodyChestBustEase;
    private double bodyArmholeDepth;
    private double bodyArmholeDepthEase;
    private double bodyRaglanDepth;
    private double bodyRaglanDepthEase;
    private double bodyWaist;
    private double bodyWaistEase;
    private double bodyHips;
    private double bodyHipsEase;
    private double bodyNeckWidth;
    private double bodyNeckWidthEase;
    private double bodyNeckDepth;
    private double bodyNeckDepthEase;
    private double bodyLenAtBack;
    private double bodyLenAtBackEase;
    private double bodyLenAtFront;
    private double bodyLenAtFrontEase;
    private double bodyLenArmholeToLowerFrontEdge;
    private double bodyLenArmholeToLowerFrontEdgeEase;
    private double bodySleeveLength;
    private double bodySleeveLengthEase;
    private double bodyUpperArm;
    private double bodyUpperArmEase;
    private double bodyWristBottom;
    private double bodyWristBottomEase;
    private double bodyLenWaistToUnderarm;
    private double bodyLenWaistToUnderarmEase;
    private double bodyLenShoulderToWaist;
    private double bodyLenShoulderToWaistEase;
    private double bodyLenWaistToHip;
    private double bodyLenWaistToHipEase;
    private double bodyLenWaistToBottomEdgeOfGarment;
    private double bodyLenWaistToBottomEdgeOfGarmentEase;
    private double bodyCircumferenceOfGarment;
    private double bodyCircumferenceOfGarmentEase;
    private double bodyNeckToWrist; // no ease on this one?

    public BodyMeasurement(Long bodyMeasurementId, Long projectId,
                           double bodyShoulderWidth, double bodyShoulderWidthEase,
                           double bodyChestBust, double bodyChestBustEase,
                           double bodyArmholeDepth, double bodyArmholeDepthEase,
                           double bodyRaglanDepth, double bodyRaglanDepthEase,
                           double bodyWaist, double bodyWaistEase,
                           double bodyHips, double bodyHipsEase,
                           double bodyNeckWidth, double bodyNeckWidthEase,
                           double bodyNeckDepth, double bodyNeckDepthEase,
                           double bodyLenAtBack, double bodyLenAtBackEase,
                           double bodyLenAtFront, double bodyLenAtFrontEase,
                           double bodyLenArmholeToLowerFrontEdge,
                           double bodyLenArmholeToLowerFrontEdgeEase,
                           double bodySleeveLength, double bodySleeveLengthEase,
                           double bodyUpperArm, double bodyUpperArmEase,
                           double bodyWristBottom, double bodyWristBottomEase,
                           double bodyLenWaistToUnderarm, double bodyLenWaistToUnderarmEase,
                           double bodyLenShoulderToWaist, double bodyLenShoulderToWaistEase,
                           double bodyLenWaistToHip, double bodyLenWaistToHipEase,
                           double bodyLenWaistToBottomEdgeOfGarment, double bodyLenWaistToBottomEdgeOfGarmentEase,
                           double bodyCircumferenceOfGarment, double bodyCircumferenceOfGarmentEase,
                           double bodyNeckToWrist) {
        this.bodyMeasurementId = bodyMeasurementId;
        this.projectId = projectId;
        this.bodyShoulderWidth = bodyShoulderWidth;
        this.bodyShoulderWidthEase = bodyShoulderWidthEase;
        this.bodyChestBust = bodyChestBust;
        this.bodyChestBustEase = bodyChestBustEase;
        this.bodyArmholeDepth = bodyArmholeDepth;
        this.bodyArmholeDepthEase = bodyArmholeDepthEase;
        this.bodyRaglanDepth = bodyRaglanDepth;
        this.bodyRaglanDepthEase = bodyRaglanDepthEase;
        this.bodyWaist = bodyWaist;
        this.bodyWaistEase = bodyWaistEase;
        this.bodyHips = bodyHips;
        this.bodyHipsEase = bodyHipsEase;
        this.bodyNeckWidth = bodyNeckWidth;
        this.bodyNeckWidthEase = bodyNeckWidthEase;
        this.bodyNeckDepth = bodyNeckDepth;
        this.bodyNeckDepthEase = bodyNeckDepthEase;
        this.bodyLenAtBack = bodyLenAtBack;
        this.bodyLenAtBackEase = bodyLenAtBackEase;
        this.bodyLenAtFront = bodyLenAtFront;
        this.bodyLenAtFrontEase = bodyLenAtFrontEase;
        this.bodyLenArmholeToLowerFrontEdge = bodyLenArmholeToLowerFrontEdge;
        this.bodyLenArmholeToLowerFrontEdgeEase = bodyLenArmholeToLowerFrontEdgeEase;
        this.bodySleeveLength = bodySleeveLength;
        this.bodySleeveLengthEase = bodySleeveLengthEase;
        this.bodyUpperArm = bodyUpperArm;
        this.bodyUpperArmEase = bodyUpperArmEase;
        this.bodyWristBottom = bodyWristBottom;
        this.bodyWristBottomEase = bodyWristBottomEase;
        this.bodyLenWaistToUnderarm = bodyLenWaistToUnderarm;
        this.bodyLenWaistToUnderarmEase = bodyLenWaistToUnderarmEase;
        this.bodyLenShoulderToWaist = bodyLenShoulderToWaist;
        this.bodyLenShoulderToWaistEase = bodyLenShoulderToWaistEase;
        this.bodyLenWaistToHip = bodyLenWaistToHip;
        this.bodyLenWaistToHipEase = bodyLenWaistToHipEase;
        this.bodyLenWaistToBottomEdgeOfGarment = bodyLenWaistToBottomEdgeOfGarment;
        this.bodyLenWaistToBottomEdgeOfGarmentEase = bodyLenWaistToBottomEdgeOfGarmentEase;
        this.bodyCircumferenceOfGarment = bodyCircumferenceOfGarment;
        this.bodyCircumferenceOfGarmentEase = bodyCircumferenceOfGarmentEase;
        this.bodyNeckToWrist = bodyNeckToWrist;
    }

    // (bust + ease) / 2; divide by 2 for front and back
    private double garmTotalWidth = 0.0;

    // shoulder width (crossback measurement)
    private double garmShoulderWidth = bodyShoulderWidth;

    private double garmNeckWidth = 0.0;
    private double garmHorizontalShoulderByNeck = 0.0;
    private double garmTotalLength = 0.0;

    // Shoulder shaping is raglan depth vs shoulder depth
    // (what is the latter? Email out to Shirley on 10/18)
    private double garmShoulderShapingDepth = 0.0;

    private double garmArmholeDepth = 0.0;
    private double garmNeckDepth = 0.0;


    public void initializeVarsForTesting() {
        bodyShoulderWidth = 13.5;
        bodyChestBust = 33.0;
        bodyChestBustEase = 2.0;
        bodyArmholeDepth = 8.25;
        bodyLenAtBack = 22.25;
        bodyNeckDepth = 1.0;
        bodyNeckWidth = 6.75;

        // Bottom dimension of basic chart
        garmTotalWidth = (bodyChestBust + bodyChestBustEase) / 2;

        // Shirley's example uses 50% of Shoulder Width
        garmNeckWidth = 0.50 * bodyShoulderWidth;

        garmHorizontalShoulderByNeck = ((bodyShoulderWidth + bodyShoulderWidthEase)
                - garmNeckWidth) / 2;
        garmTotalLength = bodyLenAtBack + bodyLenAtBackEase;

        // Example uses 1"
        // Todo - add formula here once Shirley clarifies
        garmShoulderShapingDepth = 1.0;

        garmArmholeDepth = bodyArmholeDepth + bodyArmholeDepthEase;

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
        classicBodyDimens[5] = bodyShoulderWidth + bodyShoulderWidthEase;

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
