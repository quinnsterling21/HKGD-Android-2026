package com.shirleypaden.android.handknitgarmentdesign.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.shirleypaden.android.handknitgarmentdesign.database.MeasurementContract;

/**
 * Created by johnkennedy on 2/9/17.
 */

public class MeasurementDbHelper extends SQLiteOpenHelper {


    public MeasurementDbHelper(Context context) {
        super(context, MeasurementContract.DATABASE_NAME, null, MeasurementContract.DATABASE_VERSION);
    }

    public void onCreate(SQLiteDatabase db) {
        // TODO - make sure we are creating all tables for database (still need bodyMeasurements and swatches
        //db.execSQL(MeasurementContract.BodyMeasurements.SQL_CREATE_BODYMEASUREMENTS);
        db.execSQL(MeasurementContract.Swatches.SQL_CREATE_SWATCHES);
        db.execSQL(MeasurementContract.Projects.SQL_CREATE_PROJECTS);
    }

    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // TODO - need to complete this section to do what is needed when the database is upgraded
        // Right now, we are just deleting and recreating the database from scratch with no data
        db.execSQL(MeasurementContract.BodyMeasurements.SQL_DELETE_BODYMEASUREMENTS);
        onCreate(db);
    }

    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        onUpgrade(db, oldVersion, newVersion);
    }

    public void onOpen(SQLiteDatabase db) {
    }
}
