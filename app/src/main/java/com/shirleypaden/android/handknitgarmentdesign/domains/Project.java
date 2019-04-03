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
    private int stsCountAutoManual;
    private int stsCountEvenBody;
    private int stsCountEvenSleeve;
    private String neckType;
    private String bodyShoulderType;
    private String cropType;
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
    private double bodyHipHeight; // no ease on this one
    private boolean unitsImperial;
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
        this.stsCountAutoManual = 0;
        this.stsCountEvenBody = 0;
        this.stsCountEvenSleeve = 0;
        this.neckType = "Round";
        this.bodyShoulderType = "Shaped";
        this.cropType = "Hourglass";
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
        this.bodyHipHeight = 3.0d;
        this.unitsImperial = true;
    }

    public Project(Long projId, String projName, String projDetail, String projType,
                   Long projCreated, Long projModified, double swStsPerInch, double swRowsPerInch,
                   int swSelvedgeSts, int stsCountAutoManual, int stsCountEvenBody, int stsCountEvenSleeve,
                   String neckType, String bodyShoulderType, String cropType,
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
                   double bodyNeckToWrist, double bodyHipHeight, boolean unitsImperial) {
        this.projId = projId;
        this.projName = projName;
        this.projDetail = projDetail;
        this.projType = projType;
        this.projCreated = projCreated;
        this.projModified = projModified;
        this.swStsPerInch = swStsPerInch;
        this.swRowsPerInch = swRowsPerInch;
        this.swSelvedgeSts = swSelvedgeSts;
        this.stsCountAutoManual = stsCountAutoManual;
        this.stsCountEvenBody = stsCountEvenBody;
        this.stsCountEvenSleeve = stsCountEvenSleeve;
        this.neckType = neckType;
        this.bodyShoulderType = bodyShoulderType;
        this.cropType = cropType;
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
        this.bodyHipHeight = bodyHipHeight;
        this.unitsImperial = unitsImperial;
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

    public int getStsCountAutoManual() {
        // Two option are 0 (auto) and 1 (manual)
        return stsCountAutoManual;
    }

    public void setStsCountAutoManual(int stsCountAutoManual) {
        // Two option are 0 (auto) and 1 (manual)
        this.stsCountAutoManual = stsCountAutoManual;
    }

    public int getStsCountEvenBody() {
        // Two option are 0 (even) and 1 (odd)
        return stsCountEvenBody;
    }

    public void setStsCountEvenBody(int stsCountEvenBody) {
        // Two option are 0 (even) and 1 (odd)
        this.stsCountEvenBody = stsCountEvenBody;
    }

    public int getStsCountEvenSleeve() {
        // Two option are 0 (even) and 1 (odd)
        return stsCountEvenSleeve;
    }

    public void setStsCountEvenSleeve(int stsCountEvenSleeve) {
        // Two option are 0 (even) and 1 (odd)
        this.stsCountEvenSleeve = stsCountEvenSleeve;
    }

    public String getNeckType() {
        // Two options are "Round" and "Vneck"
        return neckType;
    }

    public void setNeckType(String neckType) {
        // Two options are "Round" and "Vneck"
        this.neckType = neckType;
    }

    public String getBodyShoulderType() {
        // Two options are "Shaped" and "Straight"
        return bodyShoulderType;
    }

    public void setBodyShoulderType(String bodyShoulderType) {
        // Two options are "Shaped" and "Straight"
        this.bodyShoulderType = bodyShoulderType;
    }

    public String getCropType() {
        // Two options are "Hourglass" and "Crop"
        return cropType;
    }

    public void setCropType(String cropType) {
        // Two options are "Hourglass" and "Crop"
        this.cropType = cropType;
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
        // Shirley emailed on 8/29/18 to state that this is always 0.
        return 0.0;
    }

    public boolean setBodyShoulderWidthEase(double bodyShoulderWidthEase) {
        this.bodyShoulderWidthEase = bodyShoulderWidthEase;
        return true;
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
        this.bodyChestBustEase = bodyChestBustEase;
        return true;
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
        this.bodyArmholeDepthEase = bodyArmholeDepthEase;
        return true;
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
        this.bodyRaglanDepthEase = bodyRaglanDepthEase;
        return true;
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
        this.bodyWaistEase = bodyWaistEase;
        return true;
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
        this.bodyHipsEase = bodyHipsEase;
        return true;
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
        this.bodyNeckWidthEase = bodyNeckWidthEase;
        return true;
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
        // Shirley emailed on 8/29/18 to state that this is always 0.
        return 0.0;
    }

    public boolean setBodyNeckDepthEase(double bodyNeckDepthEase) {
        this.bodyNeckDepthEase = bodyNeckDepthEase;
        return true;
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
        this.bodyLenAtBackEase = bodyLenAtBackEase;
        return true;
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
        this.bodyLenAtFrontEase = bodyLenAtFrontEase;
        return true;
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
        this.bodyLenArmholeToLowerFrontEdgeEase = bodyLenArmholeToLowerFrontEdgeEase;
        return true;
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
        this.bodySleeveLengthEase = bodySleeveLengthEase;
        return true;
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
        this.bodyUpperArmEase = bodyUpperArmEase;
        return true;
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
        this.bodyWristBottomEase = bodyWristBottomEase;
        return true;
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
        this.bodyLenWaistToUnderarmEase = bodyLenWaistToUnderarmEase;
        return true;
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
        this.bodyLenShoulderToWaistEase = bodyLenShoulderToWaistEase;
        return true;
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
        this.bodyLenWaistToHipEase = bodyLenWaistToHipEase;
        return true;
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
        this.bodyLenWaistToBottomEdgeOfGarmentEase = bodyLenWaistToBottomEdgeOfGarmentEase;
        return true;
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
        this.bodyCircumferenceOfGarmentEase = bodyCircumferenceOfGarmentEase;
        return true;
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

    public double getBodyHipHeight() {
        return bodyHipHeight;
    }

    public boolean setBodyHipHeight(double bodyHipHeight) {
        if (bodyHipHeight >= 0d) {
            this.bodyHipHeight = bodyHipHeight;
            return true;
        } else {
            return false;
        }
    }

    public boolean isUnitsImperial() {
        return unitsImperial;
    }

    public void setUnitsImperial(boolean unitsImperial) {
        this.unitsImperial = unitsImperial;
    }

    public double convertItemToMetric(double item) {
        // Converts from inches to cm
        return (item * metricConversionFactor);
    }

    public double convertItemFromMetric(double item) {
        // Converts to inches from cm
        return (item / metricConversionFactor);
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
        this.bodyHipHeight = this.bodyHipHeight * metricConversionFactor;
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
        this.bodyHipHeight = this.bodyHipHeight / metricConversionFactor;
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
        stsCountAutoManual = in.readInt();
        stsCountEvenBody = in.readInt();
        stsCountEvenSleeve = in.readInt();
        neckType = in.readString();
        bodyShoulderType = in.readString();
        cropType = in.readString();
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
        bodyHipHeight = in.readDouble();
        unitsImperial = in.readByte() != 0;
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
        dest.writeInt(stsCountAutoManual);
        dest.writeInt(stsCountEvenBody);
        dest.writeInt(stsCountEvenSleeve);
        dest.writeString(neckType);
        dest.writeString(bodyShoulderType);
        dest.writeString(cropType);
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
        dest.writeDouble(bodyHipHeight);
        dest.writeByte((byte) (unitsImperial ? 1 : 0));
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
