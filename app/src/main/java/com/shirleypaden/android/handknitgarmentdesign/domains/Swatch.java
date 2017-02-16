package com.shirleypaden.android.handknitgarmentdesign.domains;

/**
 * Created by johnkennedy on 2/15/17.
 */

public class Swatch {
    private Long swatchId;
    private int stsPerInch;
    private int rowsPerInch;
    private int selvedgeSts;
    private Long projectId;

    public Swatch(Long swatchId, int stsPerInch, int rowsPerInch, int selvedgeSts, Long projectId) {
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

    public int getStsPerInch() {
        return stsPerInch;
    }

    public void setStsPerInch(int stsPerInch) {
        this.stsPerInch = stsPerInch;
    }

    public int getRowsPerInch() {
        return rowsPerInch;
    }

    public void setRowsPerInch(int rowsPerInch) {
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
}
