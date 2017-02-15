package com.shirleypaden.android.handknitgarmentdesign.domains;

/**
 * Created by johnkennedy on 2/15/17.
 */

public class Swatch {
    private int stsPerInch;
    private int rowsPerInch;
    private int selvedgeSts;

    public Swatch(int stsPerInch, int rowsPerInch, int selvedgeSts) {
        this.stsPerInch = stsPerInch;
        this.rowsPerInch = rowsPerInch;
        this.selvedgeSts = selvedgeSts;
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

    /*private int stsPerInch = 5;
    private int rowsPerInch = 6;
    private int selvedgeSts = 2;*/
}
