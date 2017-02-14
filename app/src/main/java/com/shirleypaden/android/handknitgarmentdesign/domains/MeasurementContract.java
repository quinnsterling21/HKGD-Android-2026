package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.provider.BaseColumns;

/**
 * Created by johnkennedy on 2/9/17.
 */

public final class MeasurementContract {
    // If you change the database schema, you must increment the database version.
    public static final int DATABASE_VERSION       = 1;
    public static final String DATABASE_NAME       = "Measurements.db";
    private static final String TEXT_TYPE          = " TEXT";
    private static final String COMMA_SEP          = ",";

    // To prevent someone from accidentally instantiating the contract class,
    // make the constructor private and give it an empty constructor.
    private MeasurementContract() {}

    /* Inner class that defines the BodyMeasurements table contents */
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
}
