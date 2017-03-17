package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.os.Parcel;
import android.os.Parcelable;

/**
 * Created by johnkennedy on 10/19/16.
 */

// TODO - rename everything to exclude use of "body".  Var names are too long, and it is so redundant

public class BodyMeasurement implements Parcelable {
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

    public Long getBodyMeasurementId() {
        return bodyMeasurementId;
    }

    public void setBodyMeasurementId(Long bodyMeasurementId) {
        this.bodyMeasurementId = bodyMeasurementId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public double getBodyShoulderWidth() {
        return bodyShoulderWidth;
    }

    public void setBodyShoulderWidth(double bodyShoulderWidth) {
        this.bodyShoulderWidth = bodyShoulderWidth;
    }

    public double getBodyShoulderWidthEase() {
        return bodyShoulderWidthEase;
    }

    public void setBodyShoulderWidthEase(double bodyShoulderWidthEase) {
        this.bodyShoulderWidthEase = bodyShoulderWidthEase;
    }

    public double getBodyChestBust() {
        return bodyChestBust;
    }

    public void setBodyChestBust(double bodyChestBust) {
        this.bodyChestBust = bodyChestBust;
    }

    public double getBodyChestBustEase() {
        return bodyChestBustEase;
    }

    public void setBodyChestBustEase(double bodyChestBustEase) {
        this.bodyChestBustEase = bodyChestBustEase;
    }

    public double getBodyArmholeDepth() {
        return bodyArmholeDepth;
    }

    public void setBodyArmholeDepth(double bodyArmholeDepth) {
        this.bodyArmholeDepth = bodyArmholeDepth;
    }

    public double getBodyArmholeDepthEase() {
        return bodyArmholeDepthEase;
    }

    public void setBodyArmholeDepthEase(double bodyArmholeDepthEase) {
        this.bodyArmholeDepthEase = bodyArmholeDepthEase;
    }

    public double getBodyRaglanDepth() {
        return bodyRaglanDepth;
    }

    public void setBodyRaglanDepth(double bodyRaglanDepth) {
        this.bodyRaglanDepth = bodyRaglanDepth;
    }

    public double getBodyRaglanDepthEase() {
        return bodyRaglanDepthEase;
    }

    public void setBodyRaglanDepthEase(double bodyRaglanDepthEase) {
        this.bodyRaglanDepthEase = bodyRaglanDepthEase;
    }

    public double getBodyWaist() {
        return bodyWaist;
    }

    public void setBodyWaist(double bodyWaist) {
        this.bodyWaist = bodyWaist;
    }

    public double getBodyWaistEase() {
        return bodyWaistEase;
    }

    public void setBodyWaistEase(double bodyWaistEase) {
        this.bodyWaistEase = bodyWaistEase;
    }

    public double getBodyHips() {
        return bodyHips;
    }

    public void setBodyHips(double bodyHips) {
        this.bodyHips = bodyHips;
    }

    public double getBodyHipsEase() {
        return bodyHipsEase;
    }

    public void setBodyHipsEase(double bodyHipsEase) {
        this.bodyHipsEase = bodyHipsEase;
    }

    public double getBodyNeckWidth() {
        return bodyNeckWidth;
    }

    public void setBodyNeckWidth(double bodyNeckWidth) {
        this.bodyNeckWidth = bodyNeckWidth;
    }

    public double getBodyNeckWidthEase() {
        return bodyNeckWidthEase;
    }

    public void setBodyNeckWidthEase(double bodyNeckWidthEase) {
        this.bodyNeckWidthEase = bodyNeckWidthEase;
    }

    public double getBodyNeckDepth() {
        return bodyNeckDepth;
    }

    public void setBodyNeckDepth(double bodyNeckDepth) {
        this.bodyNeckDepth = bodyNeckDepth;
    }

    public double getBodyNeckDepthEase() {
        return bodyNeckDepthEase;
    }

    public void setBodyNeckDepthEase(double bodyNeckDepthEase) {
        this.bodyNeckDepthEase = bodyNeckDepthEase;
    }

    public double getBodyLenAtBack() {
        return bodyLenAtBack;
    }

    public void setBodyLenAtBack(double bodyLenAtBack) {
        this.bodyLenAtBack = bodyLenAtBack;
    }

    public double getBodyLenAtBackEase() {
        return bodyLenAtBackEase;
    }

    public void setBodyLenAtBackEase(double bodyLenAtBackEase) {
        this.bodyLenAtBackEase = bodyLenAtBackEase;
    }

    public double getBodyLenAtFront() {
        return bodyLenAtFront;
    }

    public void setBodyLenAtFront(double bodyLenAtFront) {
        this.bodyLenAtFront = bodyLenAtFront;
    }

    public double getBodyLenAtFrontEase() {
        return bodyLenAtFrontEase;
    }

    public void setBodyLenAtFrontEase(double bodyLenAtFrontEase) {
        this.bodyLenAtFrontEase = bodyLenAtFrontEase;
    }

    public double getBodyLenArmholeToLowerFrontEdge() {
        return bodyLenArmholeToLowerFrontEdge;
    }

    public void setBodyLenArmholeToLowerFrontEdge(double bodyLenArmholeToLowerFrontEdge) {
        this.bodyLenArmholeToLowerFrontEdge = bodyLenArmholeToLowerFrontEdge;
    }

    public double getBodyLenArmholeToLowerFrontEdgeEase() {
        return bodyLenArmholeToLowerFrontEdgeEase;
    }

    public void setBodyLenArmholeToLowerFrontEdgeEase(double bodyLenArmholeToLowerFrontEdgeEase) {
        this.bodyLenArmholeToLowerFrontEdgeEase = bodyLenArmholeToLowerFrontEdgeEase;
    }

    public double getBodySleeveLength() {
        return bodySleeveLength;
    }

    public void setBodySleeveLength(double bodySleeveLength) {
        this.bodySleeveLength = bodySleeveLength;
    }

    public double getBodySleeveLengthEase() {
        return bodySleeveLengthEase;
    }

    public void setBodySleeveLengthEase(double bodySleeveLengthEase) {
        this.bodySleeveLengthEase = bodySleeveLengthEase;
    }

    public double getBodyUpperArm() {
        return bodyUpperArm;
    }

    public void setBodyUpperArm(double bodyUpperArm) {
        this.bodyUpperArm = bodyUpperArm;
    }

    public double getBodyUpperArmEase() {
        return bodyUpperArmEase;
    }

    public void setBodyUpperArmEase(double bodyUpperArmEase) {
        this.bodyUpperArmEase = bodyUpperArmEase;
    }

    public double getBodyWristBottom() {
        return bodyWristBottom;
    }

    public void setBodyWristBottom(double bodyWristBottom) {
        this.bodyWristBottom = bodyWristBottom;
    }

    public double getBodyWristBottomEase() {
        return bodyWristBottomEase;
    }

    public void setBodyWristBottomEase(double bodyWristBottomEase) {
        this.bodyWristBottomEase = bodyWristBottomEase;
    }

    public double getBodyLenWaistToUnderarm() {
        return bodyLenWaistToUnderarm;
    }

    public void setBodyLenWaistToUnderarm(double bodyLenWaistToUnderarm) {
        this.bodyLenWaistToUnderarm = bodyLenWaistToUnderarm;
    }

    public double getBodyLenWaistToUnderarmEase() {
        return bodyLenWaistToUnderarmEase;
    }

    public void setBodyLenWaistToUnderarmEase(double bodyLenWaistToUnderarmEase) {
        this.bodyLenWaistToUnderarmEase = bodyLenWaistToUnderarmEase;
    }

    public double getBodyLenShoulderToWaist() {
        return bodyLenShoulderToWaist;
    }

    public void setBodyLenShoulderToWaist(double bodyLenShoulderToWaist) {
        this.bodyLenShoulderToWaist = bodyLenShoulderToWaist;
    }

    public double getBodyLenShoulderToWaistEase() {
        return bodyLenShoulderToWaistEase;
    }

    public void setBodyLenShoulderToWaistEase(double bodyLenShoulderToWaistEase) {
        this.bodyLenShoulderToWaistEase = bodyLenShoulderToWaistEase;
    }

    public double getBodyLenWaistToHip() {
        return bodyLenWaistToHip;
    }

    public void setBodyLenWaistToHip(double bodyLenWaistToHip) {
        this.bodyLenWaistToHip = bodyLenWaistToHip;
    }

    public double getBodyLenWaistToHipEase() {
        return bodyLenWaistToHipEase;
    }

    public void setBodyLenWaistToHipEase(double bodyLenWaistToHipEase) {
        this.bodyLenWaistToHipEase = bodyLenWaistToHipEase;
    }

    public double getBodyLenWaistToBottomEdgeOfGarment() {
        return bodyLenWaistToBottomEdgeOfGarment;
    }

    public void setBodyLenWaistToBottomEdgeOfGarment(double bodyLenWaistToBottomEdgeOfGarment) {
        this.bodyLenWaistToBottomEdgeOfGarment = bodyLenWaistToBottomEdgeOfGarment;
    }

    public double getBodyLenWaistToBottomEdgeOfGarmentEase() {
        return bodyLenWaistToBottomEdgeOfGarmentEase;
    }

    public void setBodyLenWaistToBottomEdgeOfGarmentEase(double bodyLenWaistToBottomEdgeOfGarmentEase) {
        this.bodyLenWaistToBottomEdgeOfGarmentEase = bodyLenWaistToBottomEdgeOfGarmentEase;
    }

    public double getBodyCircumferenceOfGarment() {
        return bodyCircumferenceOfGarment;
    }

    public void setBodyCircumferenceOfGarment(double bodyCircumferenceOfGarment) {
        this.bodyCircumferenceOfGarment = bodyCircumferenceOfGarment;
    }

    public double getBodyCircumferenceOfGarmentEase() {
        return bodyCircumferenceOfGarmentEase;
    }

    public void setBodyCircumferenceOfGarmentEase(double bodyCircumferenceOfGarmentEase) {
        this.bodyCircumferenceOfGarmentEase = bodyCircumferenceOfGarmentEase;
    }

    public double getBodyNeckToWrist() {
        return bodyNeckToWrist;
    }

    public void setBodyNeckToWrist(double bodyNeckToWrist) {
        this.bodyNeckToWrist = bodyNeckToWrist;
    }

    public double getGarmTotalWidth() {
        return garmTotalWidth;
    }

    public void setGarmTotalWidth(double garmTotalWidth) {
        this.garmTotalWidth = garmTotalWidth;
    }

    public double getGarmShoulderWidth() {
        return garmShoulderWidth;
    }

    public void setGarmShoulderWidth(double garmShoulderWidth) {
        this.garmShoulderWidth = garmShoulderWidth;
    }

    public double getGarmNeckWidth() {
        return garmNeckWidth;
    }

    public void setGarmNeckWidth(double garmNeckWidth) {
        this.garmNeckWidth = garmNeckWidth;
    }

    public double getGarmHorizontalShoulderByNeck() {
        return garmHorizontalShoulderByNeck;
    }

    public void setGarmHorizontalShoulderByNeck(double garmHorizontalShoulderByNeck) {
        this.garmHorizontalShoulderByNeck = garmHorizontalShoulderByNeck;
    }

    public double getGarmTotalLength() {
        return garmTotalLength;
    }

    public void setGarmTotalLength(double garmTotalLength) {
        this.garmTotalLength = garmTotalLength;
    }

    public double getGarmShoulderShapingDepth() {
        return garmShoulderShapingDepth;
    }

    public void setGarmShoulderShapingDepth(double garmShoulderShapingDepth) {
        this.garmShoulderShapingDepth = garmShoulderShapingDepth;
    }

    public double getGarmArmholeDepth() {
        return garmArmholeDepth;
    }

    public void setGarmArmholeDepth(double garmArmholeDepth) {
        this.garmArmholeDepth = garmArmholeDepth;
    }

    public double getGarmNeckDepth() {
        return garmNeckDepth;
    }

    public void setGarmNeckDepth(double garmNeckDepth) {
        this.garmNeckDepth = garmNeckDepth;
    }

    // Parcelling part
    protected BodyMeasurement(Parcel in) {
        bodyMeasurementId = in.readByte() == 0x00 ? null : in.readLong();
        projectId = in.readByte() == 0x00 ? null : in.readLong();
        bodyShoulderWidth = in.readDouble();
        bodyShoulderWidthEase = in.readDouble();
        bodyChestBust = in.readDouble();
        bodyChestBustEase = in.readDouble();
        bodyArmholeDepth = in.readDouble();
        bodyArmholeDepthEase = in.readDouble();
        bodyRaglanDepth = in.readDouble();
        bodyRaglanDepthEase = in.readDouble();
        bodyWaist = in.readDouble();
        bodyWaistEase = in.readDouble();
        bodyHips = in.readDouble();
        bodyHipsEase = in.readDouble();
        bodyNeckWidth = in.readDouble();
        bodyNeckWidthEase = in.readDouble();
        bodyNeckDepth = in.readDouble();
        bodyNeckDepthEase = in.readDouble();
        bodyLenAtBack = in.readDouble();
        bodyLenAtBackEase = in.readDouble();
        bodyLenAtFront = in.readDouble();
        bodyLenAtFrontEase = in.readDouble();
        bodyLenArmholeToLowerFrontEdge = in.readDouble();
        bodyLenArmholeToLowerFrontEdgeEase = in.readDouble();
        bodySleeveLength = in.readDouble();
        bodySleeveLengthEase = in.readDouble();
        bodyUpperArm = in.readDouble();
        bodyUpperArmEase = in.readDouble();
        bodyWristBottom = in.readDouble();
        bodyWristBottomEase = in.readDouble();
        bodyLenWaistToUnderarm = in.readDouble();
        bodyLenWaistToUnderarmEase = in.readDouble();
        bodyLenShoulderToWaist = in.readDouble();
        bodyLenShoulderToWaistEase = in.readDouble();
        bodyLenWaistToHip = in.readDouble();
        bodyLenWaistToHipEase = in.readDouble();
        bodyLenWaistToBottomEdgeOfGarment = in.readDouble();
        bodyLenWaistToBottomEdgeOfGarmentEase = in.readDouble();
        bodyCircumferenceOfGarment = in.readDouble();
        bodyCircumferenceOfGarmentEase = in.readDouble();
        bodyNeckToWrist = in.readDouble();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        if (bodyMeasurementId == null) {
            dest.writeByte((byte) (0x00));
        } else {
            dest.writeByte((byte) (0x01));
            dest.writeLong(bodyMeasurementId);
        }
        if (projectId == null) {
            dest.writeByte((byte) (0x00));
        } else {
            dest.writeByte((byte) (0x01));
            dest.writeLong(projectId);
        }
        dest.writeDouble(bodyShoulderWidth);
        dest.writeDouble(bodyShoulderWidthEase);
        dest.writeDouble(bodyChestBust);
        dest.writeDouble(bodyChestBustEase);
        dest.writeDouble(bodyArmholeDepth);
        dest.writeDouble(bodyArmholeDepthEase);
        dest.writeDouble(bodyRaglanDepth);
        dest.writeDouble(bodyRaglanDepthEase);
        dest.writeDouble(bodyWaist);
        dest.writeDouble(bodyWaistEase);
        dest.writeDouble(bodyHips);
        dest.writeDouble(bodyHipsEase);
        dest.writeDouble(bodyNeckWidth);
        dest.writeDouble(bodyNeckWidthEase);
        dest.writeDouble(bodyNeckDepth);
        dest.writeDouble(bodyNeckDepthEase);
        dest.writeDouble(bodyLenAtBack);
        dest.writeDouble(bodyLenAtBackEase);
        dest.writeDouble(bodyLenAtFront);
        dest.writeDouble(bodyLenAtFrontEase);
        dest.writeDouble(bodyLenArmholeToLowerFrontEdge);
        dest.writeDouble(bodyLenArmholeToLowerFrontEdgeEase);
        dest.writeDouble(bodySleeveLength);
        dest.writeDouble(bodySleeveLengthEase);
        dest.writeDouble(bodyUpperArm);
        dest.writeDouble(bodyUpperArmEase);
        dest.writeDouble(bodyWristBottom);
        dest.writeDouble(bodyWristBottomEase);
        dest.writeDouble(bodyLenWaistToUnderarm);
        dest.writeDouble(bodyLenWaistToUnderarmEase);
        dest.writeDouble(bodyLenShoulderToWaist);
        dest.writeDouble(bodyLenShoulderToWaistEase);
        dest.writeDouble(bodyLenWaistToHip);
        dest.writeDouble(bodyLenWaistToHipEase);
        dest.writeDouble(bodyLenWaistToBottomEdgeOfGarment);
        dest.writeDouble(bodyLenWaistToBottomEdgeOfGarmentEase);
        dest.writeDouble(bodyCircumferenceOfGarment);
        dest.writeDouble(bodyCircumferenceOfGarmentEase);
        dest.writeDouble(bodyNeckToWrist);
    }

    //@SuppressWarnings("unused")
    public static final Parcelable.Creator<BodyMeasurement> CREATOR = new Parcelable.Creator<BodyMeasurement>() {
        @Override
        public BodyMeasurement createFromParcel(Parcel in) {
            return new BodyMeasurement(in);
        }

        @Override
        public BodyMeasurement[] newArray(int size) {
            return new BodyMeasurement[size];
        }
    };
}
