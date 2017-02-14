package com.shirleypaden.android.handknitgarmentdesign.domains;

/**
 * Created by johnkennedy on 10/19/16.
 */

public class BodyMeasurement {
    // measured in inches
    // Array values are {body measurement, ease}
    // Taken from chart on pg 16 of Design Master Class handout
    private double[] bodyShoulderWidth = new double[]{0.0, 0.0};
    private double[] bodyChestBust = new double[]{0.0, 0.0};
    private double[] bodyArmholeDepth = new double[]{0.0, 0.0};
    private double[] bodyRaglanDepth = new double[]{0.0, 0.0};
    private double[] bodyWaist = new double[]{0.0, 0.0};
    private double[] bodyHips = new double[]{0.0, 0.0};
    private double[] bodyNeckWidth = new double[]{0.0, 0.0};
    private double[] bodyNeckDepth = new double[]{0.0, 0.0};
    private double[] bodyLenAtBack = new double[]{0.0, 0.0};
    private double[] bodyLenAtFront = new double[]{0.0, 0.0};
    private double[] bodyLenArmholeToLowerFrontEdge = new double[]{0.0, 0.0};
    private double[] bodySleeveLength = new double[]{0.0, 0.0};
    private double[] bodyUpperArm = new double[]{0.0, 0.0};
    private double[] bodyWristBottom = new double[]{0.0, 0.0};
    private double[] bodyLenWaistToUnderarm = new double[]{0.0, 0.0};
    private double[] bodyLenShoulderToWaist = new double[]{0.0, 0.0};
    private double[] bodyLenWaistToHip = new double[]{0.0, 0.0};
    private double[] bodyLenWaistToBottomEdgeOfGarment = new double[]{0.0, 0.0};
    private double[] bodyCircumferenceOfGarment = new double[]{0.0, 0.0};
    private double[] bodyNeckToWrist = new double[]{0.0, 0.0}; // no ease on this one?

    // swatch gives us the following
    public int stsPerInch = 5;
    public int rowsPerInch = 6;
    public int selvedgeSts = 2;

    // (bust + ease) / 2; divide by 2 for front and back
    private double garmTotalWidth = 0.0;

    // shoulder width (crossback measurement)
    private double garmShoulderWidth = bodyShoulderWidth[0];

    private double garmNeckWidth = 0.0;
    private double garmHorizontalShoulderByNeck = 0.0;
    private double garmTotalLength = 0.0;

    // Shoulder shaping is raglan depth vs shoulder depth
    // (what is the latter? Email out to Shirley on 10/18)
    private double garmShoulderShapingDepth = 0.0;

    private double garmArmholeDepth = 0.0;
    private double garmNeckDepth = 0.0;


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

    public BodyMeasurement() {
        // TODO - if we need an empty constructor, fill in.  Otherwise remove this.
    }

    // TODO - need to build out parameter constructor
    //public BodyMeasurement() {}

    public double[] getBodyShoulderWidth() {
        return bodyShoulderWidth;
    }

    public void setBodyShoulderWidth(double[] bodyShoulderWidth) {
        this.bodyShoulderWidth = bodyShoulderWidth;
    }

    public double[] getBodyChestBust() {
        return bodyChestBust;
    }

    public void setBodyChestBust(double[] bodyChestBust) {
        this.bodyChestBust = bodyChestBust;
    }

    public double[] getBodyArmholeDepth() {
        return bodyArmholeDepth;
    }

    public void setBodyArmholeDepth(double[] bodyArmholeDepth) {
        this.bodyArmholeDepth = bodyArmholeDepth;
    }

    public double[] getBodyRaglanDepth() {
        return bodyRaglanDepth;
    }

    public void setBodyRaglanDepth(double[] bodyRaglanDepth) {
        this.bodyRaglanDepth = bodyRaglanDepth;
    }

    public double[] getBodyWaist() {
        return bodyWaist;
    }

    public void setBodyWaist(double[] bodyWaist) {
        this.bodyWaist = bodyWaist;
    }

    public double[] getBodyHips() {
        return bodyHips;
    }

    public void setBodyHips(double[] bodyHips) {
        this.bodyHips = bodyHips;
    }

    public double[] getBodyNeckWidth() {
        return bodyNeckWidth;
    }

    public void setBodyNeckWidth(double[] bodyNeckWidth) {
        this.bodyNeckWidth = bodyNeckWidth;
    }

    public double[] getBodyNeckDepth() {
        return bodyNeckDepth;
    }

    public void setBodyNeckDepth(double[] bodyNeckDepth) {
        this.bodyNeckDepth = bodyNeckDepth;
    }

    public double[] getBodyLenAtBack() {
        return bodyLenAtBack;
    }

    public void setBodyLenAtBack(double[] bodyLenAtBack) {
        this.bodyLenAtBack = bodyLenAtBack;
    }

    public double[] getBodyLenAtFront() {
        return bodyLenAtFront;
    }

    public void setBodyLenAtFront(double[] bodyLenAtFront) {
        this.bodyLenAtFront = bodyLenAtFront;
    }

    public double[] getBodyLenArmholeToLowerFrontEdge() {
        return bodyLenArmholeToLowerFrontEdge;
    }

    public void setBodyLenArmholeToLowerFrontEdge(double[] bodyLenArmholeToLowerFrontEdge) {
        this.bodyLenArmholeToLowerFrontEdge = bodyLenArmholeToLowerFrontEdge;
    }

    public double[] getBodySleeveLength() {
        return bodySleeveLength;
    }

    public void setBodySleeveLength(double[] bodySleeveLength) {
        this.bodySleeveLength = bodySleeveLength;
    }

    public double[] getBodyUpperArm() {
        return bodyUpperArm;
    }

    public void setBodyUpperArm(double[] bodyUpperArm) {
        this.bodyUpperArm = bodyUpperArm;
    }

    public double[] getBodyWristBottom() {
        return bodyWristBottom;
    }

    public void setBodyWristBottom(double[] bodyWristBottom) {
        this.bodyWristBottom = bodyWristBottom;
    }

    public double[] getBodyLenWaistToUnderarm() {
        return bodyLenWaistToUnderarm;
    }

    public void setBodyLenWaistToUnderarm(double[] bodyLenWaistToUnderarm) {
        this.bodyLenWaistToUnderarm = bodyLenWaistToUnderarm;
    }

    public double[] getBodyLenShoulderToWaist() {
        return bodyLenShoulderToWaist;
    }

    public void setBodyLenShoulderToWaist(double[] bodyLenShoulderToWaist) {
        this.bodyLenShoulderToWaist = bodyLenShoulderToWaist;
    }

    public double[] getBodyLenWaistToHip() {
        return bodyLenWaistToHip;
    }

    public void setBodyLenWaistToHip(double[] bodyLenWaistToHip) {
        this.bodyLenWaistToHip = bodyLenWaistToHip;
    }

    public double[] getBodyLenWaistToBottomEdgeOfGarment() {
        return bodyLenWaistToBottomEdgeOfGarment;
    }

    public void setBodyLenWaistToBottomEdgeOfGarment(double[] bodyLenWaistToBottomEdgeOfGarment) {
        this.bodyLenWaistToBottomEdgeOfGarment = bodyLenWaistToBottomEdgeOfGarment;
    }

    public double[] getBodyCircumferenceOfGarment() {
        return bodyCircumferenceOfGarment;
    }

    public void setBodyCircumferenceOfGarment(double[] bodyCircumferenceOfGarment) {
        this.bodyCircumferenceOfGarment = bodyCircumferenceOfGarment;
    }

    public double[] getBodyNeckToWrist() {
        return bodyNeckToWrist;
    }

    public void setBodyNeckToWrist(double[] bodyNeckToWrist) {
        this.bodyNeckToWrist = bodyNeckToWrist;
    }
}
