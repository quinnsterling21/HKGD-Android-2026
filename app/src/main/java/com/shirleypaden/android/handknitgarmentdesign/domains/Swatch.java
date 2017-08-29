package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.os.Parcel;
import android.os.Parcelable;

/**
 * Created by johnkennedy on 2/15/17.
 */

public class Swatch implements Parcelable {
    private Long swatchId;
    private double stsPerInch;
    private double rowsPerInch;
    private int selvedgeSts;
    private Long projectId;

    public Swatch(Long swatchId, double stsPerInch, double rowsPerInch, int selvedgeSts, Long projectId) {
        this.swatchId = swatchId;
        this.stsPerInch = stsPerInch;
        this.rowsPerInch = rowsPerInch;
        this.selvedgeSts = selvedgeSts;
        this.projectId = projectId;
    }

    public Long getSwatchId() {
        return swatchId;
    }

    public void setSwatchId(Long swatchId) {
        this.swatchId = swatchId;
    }

    public double getStsPerInch() {
        return stsPerInch;
    }

    public void setStsPerInch(double stsPerInch) {
        this.stsPerInch = stsPerInch;
    }

    public double getRowsPerInch() {
        return rowsPerInch;
    }

    public void setRowsPerInch(double rowsPerInch) {
        this.rowsPerInch = rowsPerInch;
    }

    public int getSelvedgeSts() {
        return selvedgeSts;
    }

    public void setSelvedgeSts(int selvedgeSts) {
        this.selvedgeSts = selvedgeSts;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    /*private int stsPerInch = 5;
    private int rowsPerInch = 6;
    private int selvedgeSts = 2;*/

    // Parcelling part
    protected Swatch(Parcel in) {
        swatchId = in.readByte() == 0x00 ? null : in.readLong();
        stsPerInch = in.readDouble();
        rowsPerInch = in.readDouble();
        selvedgeSts = in.readInt();
        projectId = in.readByte() == 0x00 ? null : in.readLong();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        if (swatchId == null) {
            dest.writeByte((byte) (0x00));
        } else {
            dest.writeByte((byte) (0x01));
            dest.writeLong(swatchId);
        }
        dest.writeDouble(stsPerInch);
        dest.writeDouble(rowsPerInch);
        dest.writeInt(selvedgeSts);
        if (projectId == null) {
            dest.writeByte((byte) (0x00));
        } else {
            dest.writeByte((byte) (0x01));
            dest.writeLong(projectId);
        }
    }

    //@SuppressWarnings("unused")
    public static final Parcelable.Creator<Swatch> CREATOR = new Parcelable.Creator<Swatch>() {
        @Override
        public Swatch createFromParcel(Parcel in) {
            return new Swatch(in);
        }

        @Override
        public Swatch[] newArray(int size) {
            return new Swatch[size];
        }
    };
}
