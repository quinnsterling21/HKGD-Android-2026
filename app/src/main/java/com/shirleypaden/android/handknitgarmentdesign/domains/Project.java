package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.Date;

/**
 * Created by johnkennedy on 2/14/17.
 */

public class Project implements Parcelable {
    // NOTE: Measurements are always stored in inches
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
    private double metricConversionFactor = 2.54d;

    public Project() {
        // Generic project for using on new project listings
        this.projId = -1L;
        this.projName = "";
        this.projDetail = "";
        this.projType = "";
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

    public boolean setSwStsPerInch(double swStsPerInch) {
        if (swStsPerInch > 0d) {
            this.swStsPerInch = swStsPerInch;
            return true;
        } else {
            return false;
        }
    }

    public double getSwRowsPerInch() {
        return swRowsPerInch;
    }

    public boolean setSwRowsPerInch(double swRowsPerInch) {
        if (swRowsPerInch > 0) {
            this.swRowsPerInch = swRowsPerInch;
            return true;
        } else {
            return false;
        }
    }

    public int getSwSelvedgeSts() {
        return swSelvedgeSts;
    }

    public boolean setSwSelvedgeSts(int swSelvedgeSts) {
        if (swSelvedgeSts >= 0) {
            this.swSelvedgeSts = swSelvedgeSts;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyShoulderWidth() {
        return bodyShoulderWidth;
    }

    public boolean setBodyShoulderWidth(double bodyShoulderWidth) {
        if (bodyShoulderWidth >= 0d) {
            this.bodyShoulderWidth = bodyShoulderWidth;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyShoulderWidthEase() {
        return bodyShoulderWidthEase;
    }

    public boolean setBodyShoulderWidthEase(double bodyShoulderWidthEase) {
        if (bodyShoulderWidthEase >= 0d) {
            this.bodyShoulderWidthEase = bodyShoulderWidthEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyChestBust() {
        return bodyChestBust;
    }

    public boolean setBodyChestBust(double bodyChestBust) {
        if (bodyChestBust >= 0d) {
            this.bodyChestBust = bodyChestBust;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyChestBustEase() {
        return bodyChestBustEase;
    }

    public boolean setBodyChestBustEase(double bodyChestBustEase) {
        if (bodyChestBustEase >= 0d) {
            this.bodyChestBustEase = bodyChestBustEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyArmholeDepth() {
        return bodyArmholeDepth;
    }

    public boolean setBodyArmholeDepth(double bodyArmholeDepth) {
        if (bodyArmholeDepth >= 0d) {
            this.bodyArmholeDepth = bodyArmholeDepth;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyArmholeDepthEase() {
        return bodyArmholeDepthEase;
    }

    public boolean setBodyArmholeDepthEase(double bodyArmholeDepthEase) {
        if (bodyArmholeDepthEase >= 0d) {
            this.bodyArmholeDepthEase = bodyArmholeDepthEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyRaglanDepth() {
        return bodyRaglanDepth;
    }

    public boolean setBodyRaglanDepth(double bodyRaglanDepth) {
        if (bodyRaglanDepth >= 0d) {
            this.bodyRaglanDepth = bodyRaglanDepth;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyRaglanDepthEase() {
        return bodyRaglanDepthEase;
    }

    public boolean setBodyRaglanDepthEase(double bodyRaglanDepthEase) {
        if (bodyRaglanDepthEase >= 0d) {
            this.bodyRaglanDepthEase = bodyRaglanDepthEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyWaist() {
        return bodyWaist;
    }

    public boolean setBodyWaist(double bodyWaist) {
        if (bodyWaist >= 0d) {
            this.bodyWaist = bodyWaist;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyWaistEase() {
        return bodyWaistEase;
    }

    public boolean setBodyWaistEase(double bodyWaistEase) {
        if (bodyWaistEase >= 0d) {
            this.bodyWaistEase = bodyWaistEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyHips() {
        return bodyHips;
    }

    public boolean setBodyHips(double bodyHips) {
        if (bodyHips >= 0d) {
            this.bodyHips = bodyHips;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyHipsEase() {
        return bodyHipsEase;
    }

    public boolean setBodyHipsEase(double bodyHipsEase) {
        if (bodyHipsEase >= 0d) {
            this.bodyHipsEase = bodyHipsEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyNeckWidth() {
        return bodyNeckWidth;
    }

    public boolean setBodyNeckWidth(double bodyNeckWidth) {
        if (bodyNeckWidth >= 0d) {
            this.bodyNeckWidth = bodyNeckWidth;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyNeckWidthEase() {
        return bodyNeckWidthEase;
    }

    public boolean setBodyNeckWidthEase(double bodyNeckWidthEase) {
        if (bodyNeckWidthEase >= 0d) {
            this.bodyNeckWidthEase = bodyNeckWidthEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyNeckDepth() {
        return bodyNeckDepth;
    }

    public boolean setBodyNeckDepth(double bodyNeckDepth) {
        if (bodyNeckDepth >= 0d) {
            this.bodyNeckDepth = bodyNeckDepth;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyNeckDepthEase() {
        return bodyNeckDepthEase;
    }

    public boolean setBodyNeckDepthEase(double bodyNeckDepthEase) {
        if (bodyNeckDepthEase >= 0d) {
            this.bodyNeckDepthEase = bodyNeckDepthEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenAtBack() {
        return bodyLenAtBack;
    }

    public boolean setBodyLenAtBack(double bodyLenAtBack) {
        if (bodyLenAtBack >= 0d) {
            this.bodyLenAtBack = bodyLenAtBack;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenAtBackEase() {
        return bodyLenAtBackEase;
    }

    public boolean setBodyLenAtBackEase(double bodyLenAtBackEase) {
        if (bodyLenAtBackEase >= 0d) {
            this.bodyLenAtBackEase = bodyLenAtBackEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenAtFront() {
        return bodyLenAtFront;
    }

    public boolean setBodyLenAtFront(double bodyLenAtFront) {
        if (bodyLenAtFront >= 0d) {
            this.bodyLenAtFront = bodyLenAtFront;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenAtFrontEase() {
        return bodyLenAtFrontEase;
    }

    public boolean setBodyLenAtFrontEase(double bodyLenAtFrontEase) {
        if (bodyLenAtFrontEase >= 0d) {
            this.bodyLenAtFrontEase = bodyLenAtFrontEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenArmholeToLowerFrontEdge() {
        return bodyLenArmholeToLowerFrontEdge;
    }

    public boolean setBodyLenArmholeToLowerFrontEdge(double bodyLenArmholeToLowerFrontEdge) {
        if (bodyLenArmholeToLowerFrontEdge >= 0d) {
            this.bodyLenArmholeToLowerFrontEdge = bodyLenArmholeToLowerFrontEdge;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenArmholeToLowerFrontEdgeEase() {
        return bodyLenArmholeToLowerFrontEdgeEase;
    }

    public boolean setBodyLenArmholeToLowerFrontEdgeEase(double bodyLenArmholeToLowerFrontEdgeEase) {
        if (bodyLenArmholeToLowerFrontEdgeEase >= 0d) {
            this.bodyLenArmholeToLowerFrontEdgeEase = bodyLenArmholeToLowerFrontEdgeEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodySleeveLength() {
        return bodySleeveLength;
    }

    public boolean setBodySleeveLength(double bodySleeveLength) {
        if (bodySleeveLength >= 0d) {
            this.bodySleeveLength = bodySleeveLength;
            return true;
        } else {
            return false;
        }
    }

    public double getBodySleeveLengthEase() {
        return bodySleeveLengthEase;
    }

    public boolean setBodySleeveLengthEase(double bodySleeveLengthEase) {
        if (bodySleeveLengthEase >= 0d) {
            this.bodySleeveLengthEase = bodySleeveLengthEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyUpperArm() {
        return bodyUpperArm;
    }

    public boolean setBodyUpperArm(double bodyUpperArm) {
        if (bodyUpperArm >= 0d) {
            this.bodyUpperArm = bodyUpperArm;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyUpperArmEase() {
        return bodyUpperArmEase;
    }

    public boolean setBodyUpperArmEase(double bodyUpperArmEase) {
        if (bodyUpperArmEase >= 0d) {
            this.bodyUpperArmEase = bodyUpperArmEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyWristBottom() {
        return bodyWristBottom;
    }

    public boolean setBodyWristBottom(double bodyWristBottom) {
        if (bodyWristBottom >= 0d) {
            this.bodyWristBottom = bodyWristBottom;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyWristBottomEase() {
        return bodyWristBottomEase;
    }

    public boolean setBodyWristBottomEase(double bodyWristBottomEase) {
        if (bodyWristBottomEase >= 0d) {
            this.bodyWristBottomEase = bodyWristBottomEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenWaistToUnderarm() {
        return bodyLenWaistToUnderarm;
    }

    public boolean setBodyLenWaistToUnderarm(double bodyLenWaistToUnderarm) {
        if (bodyLenWaistToUnderarm >= 0d) {
            this.bodyLenWaistToUnderarm = bodyLenWaistToUnderarm;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenWaistToUnderarmEase() {
        return bodyLenWaistToUnderarmEase;
    }

    public boolean setBodyLenWaistToUnderarmEase(double bodyLenWaistToUnderarmEase) {
        if (bodyLenWaistToUnderarmEase >= 0d) {
            this.bodyLenWaistToUnderarmEase = bodyLenWaistToUnderarmEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenShoulderToWaist() {
        return bodyLenShoulderToWaist;
    }

    public boolean setBodyLenShoulderToWaist(double bodyLenShoulderToWaist) {
        if (bodyLenShoulderToWaist >= 0d) {
            this.bodyLenShoulderToWaist = bodyLenShoulderToWaist;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenShoulderToWaistEase() {
        return bodyLenShoulderToWaistEase;
    }

    public boolean setBodyLenShoulderToWaistEase(double bodyLenShoulderToWaistEase) {
        if (bodyLenShoulderToWaistEase >= 0d) {
            this.bodyLenShoulderToWaistEase = bodyLenShoulderToWaistEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenWaistToHip() {
        return bodyLenWaistToHip;
    }

    public boolean setBodyLenWaistToHip(double bodyLenWaistToHip) {
        if (bodyLenWaistToHip >= 0d) {
            this.bodyLenWaistToHip = bodyLenWaistToHip;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenWaistToHipEase() {
        return bodyLenWaistToHipEase;
    }

    public boolean setBodyLenWaistToHipEase(double bodyLenWaistToHipEase) {
        if (bodyLenWaistToHipEase >= 0d) {
            this.bodyLenWaistToHipEase = bodyLenWaistToHipEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenWaistToBottomEdgeOfGarment() {
        return bodyLenWaistToBottomEdgeOfGarment;
    }

    public boolean setBodyLenWaistToBottomEdgeOfGarment(double bodyLenWaistToBottomEdgeOfGarment) {
        if (bodyLenWaistToBottomEdgeOfGarment >= 0d) {
            this.bodyLenWaistToBottomEdgeOfGarment = bodyLenWaistToBottomEdgeOfGarment;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyLenWaistToBottomEdgeOfGarmentEase() {
        return bodyLenWaistToBottomEdgeOfGarmentEase;
    }

    public boolean setBodyLenWaistToBottomEdgeOfGarmentEase(double bodyLenWaistToBottomEdgeOfGarmentEase) {
        if (bodyLenWaistToBottomEdgeOfGarmentEase >= 0d) {
            this.bodyLenWaistToBottomEdgeOfGarmentEase = bodyLenWaistToBottomEdgeOfGarmentEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyCircumferenceOfGarment() {
        return bodyCircumferenceOfGarment;
    }

    public boolean setBodyCircumferenceOfGarment(double bodyCircumferenceOfGarment) {
        if (bodyCircumferenceOfGarment >= 0d) {
            this.bodyCircumferenceOfGarment = bodyCircumferenceOfGarment;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyCircumferenceOfGarmentEase() {
        return bodyCircumferenceOfGarmentEase;
    }

    public boolean setBodyCircumferenceOfGarmentEase(double bodyCircumferenceOfGarmentEase) {
        if (bodyCircumferenceOfGarmentEase >= 0d) {
            this.bodyCircumferenceOfGarmentEase = bodyCircumferenceOfGarmentEase;
            return true;
        } else {
            return false;
        }
    }

    public double getBodyNeckToWrist() {
        return bodyNeckToWrist;
    }

    public boolean setBodyNeckToWrist(double bodyNeckToWrist) {
        if (bodyNeckToWrist >= 0d) {
            this.bodyNeckToWrist = bodyNeckToWrist;
            return true;
        } else {
            return false;
        }
    }

    public boolean convertToMetric() {
        this.swStsPerInch = this.swStsPerInch / metricConversionFactor;
        this.swRowsPerInch = this.swRowsPerInch / metricConversionFactor;
        this.bodyShoulderWidth = this.bodyShoulderWidth * metricConversionFactor;
        this.bodyShoulderWidthEase = this.bodyShoulderWidthEase * metricConversionFactor;
        this.bodyChestBust = this.bodyChestBust * metricConversionFactor;
        this.bodyChestBustEase = this.bodyChestBustEase * metricConversionFactor;
        this.bodyArmholeDepth = this.bodyArmholeDepth * metricConversionFactor;
        this.bodyArmholeDepthEase = this.bodyArmholeDepthEase * metricConversionFactor;
        this.bodyRaglanDepth = this.bodyRaglanDepth * metricConversionFactor;
        this.bodyRaglanDepthEase = this.bodyRaglanDepthEase * metricConversionFactor;
        this.bodyWaist = this.bodyWaist * metricConversionFactor;
        this.bodyWaistEase = this.bodyWaistEase * metricConversionFactor;
        this.bodyHips = this.bodyHips * metricConversionFactor;
        this.bodyHipsEase = this.bodyHipsEase * metricConversionFactor;
        this.bodyNeckWidth = this.bodyNeckWidth * metricConversionFactor;
        this.bodyNeckWidthEase = this.bodyNeckWidthEase * metricConversionFactor;
        this.bodyNeckDepth = this.bodyNeckDepth * metricConversionFactor;
        this.bodyNeckDepthEase = this.bodyNeckDepthEase * metricConversionFactor;
        this.bodyLenAtBack = this.bodyLenAtBack * metricConversionFactor;
        this.bodyLenAtBackEase = this.bodyLenAtBackEase * metricConversionFactor;
        this.bodyLenAtFront = this.bodyLenAtFront * metricConversionFactor;
        this.bodyLenAtFrontEase = this.bodyLenAtFrontEase * metricConversionFactor;
        this.bodyLenArmholeToLowerFrontEdge = this.bodyLenArmholeToLowerFrontEdge * metricConversionFactor;
        this.bodyLenArmholeToLowerFrontEdgeEase = this.bodyLenArmholeToLowerFrontEdgeEase * metricConversionFactor;
        this.bodySleeveLength = this.bodySleeveLength * metricConversionFactor;
        this.bodySleeveLengthEase = this.bodySleeveLengthEase * metricConversionFactor;
        this.bodyUpperArm = this.bodyUpperArm * metricConversionFactor;
        this.bodyUpperArmEase = this.bodyUpperArmEase * metricConversionFactor;
        this.bodyWristBottom = this.bodyWristBottom * metricConversionFactor;
        this.bodyWristBottomEase = this.bodyWristBottomEase * metricConversionFactor;
        this.bodyLenWaistToUnderarm = this.bodyLenWaistToUnderarm * metricConversionFactor;
        this.bodyLenWaistToUnderarmEase = this.bodyLenWaistToUnderarmEase * metricConversionFactor;
        this.bodyLenShoulderToWaist = this.bodyLenShoulderToWaist * metricConversionFactor;
        this.bodyLenShoulderToWaistEase = this.bodyLenShoulderToWaistEase * metricConversionFactor;
        this.bodyLenWaistToHip = this.bodyLenWaistToHip * metricConversionFactor;
        this.bodyLenWaistToHipEase = this.bodyLenWaistToHipEase * metricConversionFactor;
        this.bodyLenWaistToBottomEdgeOfGarment = this.bodyLenWaistToBottomEdgeOfGarment * metricConversionFactor;
        this.bodyLenWaistToBottomEdgeOfGarmentEase = this.bodyLenWaistToBottomEdgeOfGarmentEase * metricConversionFactor;
        this.bodyCircumferenceOfGarment = this.bodyCircumferenceOfGarment * metricConversionFactor;
        this.bodyCircumferenceOfGarmentEase = this.bodyCircumferenceOfGarmentEase * metricConversionFactor;
        this.bodyNeckToWrist = this.bodyNeckToWrist * metricConversionFactor;
        return true;
    }

    public boolean convertFromMetric() {
        this.swStsPerInch = this.swStsPerInch * metricConversionFactor;
        this.swRowsPerInch = this.swRowsPerInch * metricConversionFactor;
        this.bodyShoulderWidth = this.bodyShoulderWidth / metricConversionFactor;
        this.bodyShoulderWidthEase = this.bodyShoulderWidthEase / metricConversionFactor;
        this.bodyChestBust = this.bodyChestBust / metricConversionFactor;
        this.bodyChestBustEase = this.bodyChestBustEase / metricConversionFactor;
        this.bodyArmholeDepth = this.bodyArmholeDepth / metricConversionFactor;
        this.bodyArmholeDepthEase = this.bodyArmholeDepthEase / metricConversionFactor;
        this.bodyRaglanDepth = this.bodyRaglanDepth / metricConversionFactor;
        this.bodyRaglanDepthEase = this.bodyRaglanDepthEase / metricConversionFactor;
        this.bodyWaist = this.bodyWaist / metricConversionFactor;
        this.bodyWaistEase = this.bodyWaistEase / metricConversionFactor;
        this.bodyHips = this.bodyHips / metricConversionFactor;
        this.bodyHipsEase = this.bodyHipsEase / metricConversionFactor;
        this.bodyNeckWidth = this.bodyNeckWidth / metricConversionFactor;
        this.bodyNeckWidthEase = this.bodyNeckWidthEase / metricConversionFactor;
        this.bodyNeckDepth = this.bodyNeckDepth / metricConversionFactor;
        this.bodyNeckDepthEase = this.bodyNeckDepthEase / metricConversionFactor;
        this.bodyLenAtBack = this.bodyLenAtBack / metricConversionFactor;
        this.bodyLenAtBackEase = this.bodyLenAtBackEase / metricConversionFactor;
        this.bodyLenAtFront = this.bodyLenAtFront / metricConversionFactor;
        this.bodyLenAtFrontEase = this.bodyLenAtFrontEase / metricConversionFactor;
        this.bodyLenArmholeToLowerFrontEdge = this.bodyLenArmholeToLowerFrontEdge / metricConversionFactor;
        this.bodyLenArmholeToLowerFrontEdgeEase = this.bodyLenArmholeToLowerFrontEdgeEase / metricConversionFactor;
        this.bodySleeveLength = this.bodySleeveLength / metricConversionFactor;
        this.bodySleeveLengthEase = this.bodySleeveLengthEase / metricConversionFactor;
        this.bodyUpperArm = this.bodyUpperArm / metricConversionFactor;
        this.bodyUpperArmEase = this.bodyUpperArmEase / metricConversionFactor;
        this.bodyWristBottom = this.bodyWristBottom / metricConversionFactor;
        this.bodyWristBottomEase = this.bodyWristBottomEase / metricConversionFactor;
        this.bodyLenWaistToUnderarm = this.bodyLenWaistToUnderarm / metricConversionFactor;
        this.bodyLenWaistToUnderarmEase = this.bodyLenWaistToUnderarmEase / metricConversionFactor;
        this.bodyLenShoulderToWaist = this.bodyLenShoulderToWaist / metricConversionFactor;
        this.bodyLenShoulderToWaistEase = this.bodyLenShoulderToWaistEase / metricConversionFactor;
        this.bodyLenWaistToHip = this.bodyLenWaistToHip / metricConversionFactor;
        this.bodyLenWaistToHipEase = this.bodyLenWaistToHipEase / metricConversionFactor;
        this.bodyLenWaistToBottomEdgeOfGarment = this.bodyLenWaistToBottomEdgeOfGarment / metricConversionFactor;
        this.bodyLenWaistToBottomEdgeOfGarmentEase = this.bodyLenWaistToBottomEdgeOfGarmentEase / metricConversionFactor;
        this.bodyCircumferenceOfGarment = this.bodyCircumferenceOfGarment / metricConversionFactor;
        this.bodyCircumferenceOfGarmentEase = this.bodyCircumferenceOfGarmentEase / metricConversionFactor;
        this.bodyNeckToWrist = this.bodyNeckToWrist / metricConversionFactor;
        return true;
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
