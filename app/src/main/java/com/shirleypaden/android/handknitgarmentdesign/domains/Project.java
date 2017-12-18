package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.Date;

/**
 * Created by johnkennedy on 2/14/17.
 */

public class Project implements Parcelable {
    // measured in inches
    // Taken from chart on pg 16 of Design Master Class handout
    private Long projId;
    private String projName;
    private String projDetail;
    private String projType;
    private Long projCreated; // Unix time
    private Long projModified; // Unix time
    private double swStsPerInch;
    private double swRowsPerInch;
    private int swSelvedgeSts;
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
    private double bodyNeckToWrist; // no ease on this one

    public Project() {
        // Generic project for using on new project listings
        this.projId = -1L;
        this.projName = "New Project";
        this.projDetail = "Description";
        this.projType = "Classic";
        this.projCreated = getUnixTime();
        this.projModified = getUnixTime();
        this.swStsPerInch = 0d;
        this.swRowsPerInch = 0d;
        this.swSelvedgeSts = 0;
        this.bodyShoulderWidth = 0d;
        this.bodyShoulderWidthEase = 0d;
        this.bodyChestBust = 0d;
        this.bodyChestBustEase = 0d;
        this.bodyArmholeDepth = 0d;
        this.bodyArmholeDepthEase = 0d;
        this.bodyRaglanDepth = 0d;
        this.bodyRaglanDepthEase = 0d;
        this.bodyWaist = 0d;
        this.bodyWaistEase = 0d;
        this.bodyHips = 0d;
        this.bodyHipsEase = 0d;
        this.bodyNeckWidth = 0d;
        this.bodyNeckWidthEase = 0d;
        this.bodyNeckDepth = 0d;
        this.bodyNeckDepthEase = 0d;
        this.bodyLenAtBack = 0d;
        this.bodyLenAtBackEase = 0d;
        this.bodyLenAtFront = 0d;
        this.bodyLenAtFrontEase = 0d;
        this.bodyLenArmholeToLowerFrontEdge = 0d;
        this.bodyLenArmholeToLowerFrontEdgeEase = 0d;
        this.bodySleeveLength = 0d;
        this.bodySleeveLengthEase = 0d;
        this.bodyUpperArm = 0d;
        this.bodyUpperArmEase = 0d;
        this.bodyWristBottom = 0d;
        this.bodyWristBottomEase = 0d;
        this.bodyLenWaistToUnderarm = 0d;
        this.bodyLenWaistToUnderarmEase = 0d;
        this.bodyLenShoulderToWaist = 0d;
        this.bodyLenShoulderToWaistEase = 0d;
        this.bodyLenWaistToHip = 0d;
        this.bodyLenWaistToHipEase = 0d;
        this.bodyLenWaistToBottomEdgeOfGarment = 0d;
        this.bodyLenWaistToBottomEdgeOfGarmentEase = 0d;
        this.bodyCircumferenceOfGarment = 0d;
        this.bodyCircumferenceOfGarmentEase = 0d;
        this.bodyNeckToWrist = 0d;
    }

    public Project(Long projId, String projName, String projDetail, String projType,
                   Long projCreated, Long projModified, double swStsPerInch, double swRowsPerInch, int swSelvedgeSts,
                   double bodyShoulderWidth, double bodyShoulderWidthEase,
                   double bodyChestBust, double bodyChestBustEase, double bodyArmholeDepth,
                   double bodyArmholeDepthEase, double bodyRaglanDepth, double bodyRaglanDepthEase,
                   double bodyWaist, double bodyWaistEase, double bodyHips,
                   double bodyHipsEase, double bodyNeckWidth, double bodyNeckWidthEase,
                   double bodyNeckDepth, double bodyNeckDepthEase, double bodyLenAtBack,
                   double bodyLenAtBackEase, double bodyLenAtFront, double bodyLenAtFrontEase,
                   double bodyLenArmholeToLowerFrontEdge, double bodyLenArmholeToLowerFrontEdgeEase,
                   double bodySleeveLength, double bodySleeveLengthEase, double bodyUpperArm,
                   double bodyUpperArmEase, double bodyWristBottom, double bodyWristBottomEase,
                   double bodyLenWaistToUnderarm, double bodyLenWaistToUnderarmEase,
                   double bodyLenShoulderToWaist, double bodyLenShoulderToWaistEase,
                   double bodyLenWaistToHip, double bodyLenWaistToHipEase,
                   double bodyLenWaistToBottomEdgeOfGarment, double bodyLenWaistToBottomEdgeOfGarmentEase,
                   double bodyCircumferenceOfGarment, double bodyCircumferenceOfGarmentEase,
                   double bodyNeckToWrist) {
        this.projId = projId;
        this.projName = projName;
        this.projDetail = projDetail;
        this.projType = projType;
        this.projCreated = projCreated;
        this.projModified = projModified;
        this.swStsPerInch = swStsPerInch;
        this.swRowsPerInch = swRowsPerInch;
        this.swSelvedgeSts = swSelvedgeSts;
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

    private Long getUnixTime() {
        Date dateTime = new Date();
        return dateTime.getTime() / 1000;
    }

    @Override
    public String toString() {
        return this.projName + " | " + this.projDetail + " | " + this.projType;
    }

    public Long getProjId() {
        return projId;
    }

    public void setProjId(Long projId) {
        this.projId = projId;
    }

    public String getProjName() {
        return projName;
    }

    public void setProjName(String projName) {
        this.projName = projName;
    }

    public String getProjDetail() {
        return projDetail;
    }

    public void setProjDetail(String projDetail) {
        this.projDetail = projDetail;
    }

    public String getProjType() {
        return projType;
    }

    public void setProjType(String projType) {
        this.projType = projType;
    }

    public Long getProjCreated() {
        return projCreated;
    }

    public void setProjCreated(Long projCreated) {
        this.projCreated = projCreated;
    }

    public Long getProjModified() {
        return projModified;
    }

    public void setProjModified(Long projModified) {
        this.projModified = projModified;
    }

    public double getSwStsPerInch() {
        return swStsPerInch;
    }

    public void setSwStsPerInch(double swStsPerInch) {
        this.swStsPerInch = swStsPerInch;
    }

    public double getSwRowsPerInch() {
        return swRowsPerInch;
    }

    public void setSwRowsPerInch(double swRowsPerInch) {
        this.swRowsPerInch = swRowsPerInch;
    }

    public int getSwSelvedgeSts() {
        return swSelvedgeSts;
    }

    public void setSwSelvedgeSts(int swSelvedgeSts) {
        this.swSelvedgeSts = swSelvedgeSts;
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

    // Parcelling part
    protected Project(Parcel in) {
        projId = in.readByte() == 0x00 ? null : in.readLong();
        projName = in.readString();
        projDetail = in.readString();
        projType = in.readString();
        projCreated = in.readLong();
        projModified = in.readLong();
        swStsPerInch = in.readDouble();
        swRowsPerInch = in.readDouble();
        swSelvedgeSts = in.readInt();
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
        // TODO - start here
        if (projId == null) {
            dest.writeByte((byte) (0x00));
        } else {
            dest.writeByte((byte) (0x01));
            dest.writeLong(projId);
        }
        dest.writeString(projName);
        dest.writeString(projDetail);
        dest.writeString(projType);
        dest.writeLong(projCreated);
        dest.writeLong(projModified);
        dest.writeDouble(swStsPerInch);
        dest.writeDouble(swRowsPerInch);
        dest.writeInt(swSelvedgeSts);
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
    public static final Parcelable.Creator<Project> CREATOR = new Parcelable.Creator<Project>() {
        @Override
        public Project createFromParcel(Parcel in) {
            return new Project(in);
        }

        @Override
        public Project[] newArray(int size) {
            return new Project[size];
        }
    };
}
