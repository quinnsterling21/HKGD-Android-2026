package com.shirleypaden.android.handknitgarmentdesign.database;

import android.provider.BaseColumns;

/**
 * Created by johnkennedy on 2/9/17.
 */

public final class MeasurementContract {
    // If you change the database schema, you must increment the database version.
    public static final int DATABASE_VERSION       = 1;
    public static final String DATABASE_NAME       = "Measurements.db";
    private static final String TEXT_TYPE          = " TEXT";
    private static final String BIGINT_TYPE        = " BIGINT";
    private static final String INT_TYPE           = " INTEGER";
    private static final String COMMA_SEP          = ", ";

    // To prevent someone from accidentally instantiating the contract class,
    // make the constructor private and give it an empty constructor.
    private MeasurementContract() {}

    /* Inner class that defines the Projects table contents.
     * This table will hold details on the project, which will contain one
     * body measurement and one swatch */
    public static final class Projects implements BaseColumns {
        public static final String TABLE_NAME          = "projects";
        public static final String COLUMN_PROJNAME     = "projName";
        public static final String COLUMN_PROJDETAIL   = "projDetail";
        public static final String COLUMN_PROJCREATED  = "projCreated";
        public static final String COLUMN_PROJMODIFIED = "projModified";

        public static final String SQL_CREATE_PROJECTS = "CREATE TABLE " +
                TABLE_NAME + " (" +
                _ID + " INTEGER PRIMARY KEY" + COMMA_SEP +
                COLUMN_PROJNAME + TEXT_TYPE + COMMA_SEP +
                COLUMN_PROJDETAIL + TEXT_TYPE + COMMA_SEP +
                COLUMN_PROJCREATED + BIGINT_TYPE + COMMA_SEP +
                COLUMN_PROJMODIFIED + BIGINT_TYPE +
                " )";
        public static final String SQL_DELETE_PROJECTS = "DROP TABLE IF EXISTS " + TABLE_NAME;
    }

    /* Inner class that defines the BodyMeasurements table contents. These are the measurements
     * taken of the person the project is for, and will be linked to one project. */
    public static final class BodyMeasurements implements BaseColumns {
        public static final String TABLE_NAME       = "bodyMeasurements";
        // TODO - add all of our column names to the BodyMeasurements table contract
        public static final String COLUMN_ID = "_id";
        public static final String COLUMN_NAME_COL2 = "column2";
        public static final String COLUMN_NAME_COL3 = "column3";


        public static final String SQL_CREATE_BODYMEASUREMENTS = "CREATE TABLE " +
                TABLE_NAME + " (" +
                _ID + " INTEGER PRIMARY KEY," +
                COLUMN_ID + TEXT_TYPE + COMMA_SEP +
                COLUMN_NAME_COL2 + TEXT_TYPE + COMMA_SEP +
                COLUMN_NAME_COL3 + TEXT_TYPE + " )";
        public static final String SQL_DELETE_BODYMEASUREMENTS = "DROP TABLE IF EXISTS " + TABLE_NAME;
    }

    /* Inner class that defines the Swatches table contents.
     * This table will hold details on the swatch, which will be linked to a single project. */
    public static final class Swatches implements BaseColumns {
        public static final String TABLE_NAME       = "swatches";
        public static final String COLUMN_STS       = "stsPerInch";
        public static final String COLUMN_ROWS      = "rowsPerInch";
        public static final String COLUMN_SELV      = "selvedgeSts";
        public static final String COLUMN_PROJID    = "projectId";

        public static final String SQL_CREATE_SWATCHES = "CREATE TABLE " +
                TABLE_NAME + " (" +
                _ID + " INTEGER PRIMARY KEY," +
                COLUMN_STS + INT_TYPE + COMMA_SEP +
                COLUMN_ROWS + INT_TYPE + COMMA_SEP +
                COLUMN_SELV + INT_TYPE + COMMA_SEP +
                COLUMN_PROJID + INT_TYPE +
                " )";
        public static final String SQL_DELETE_SWATCHES = "DROP TABLE IF EXISTS " + TABLE_NAME;
    }
}
