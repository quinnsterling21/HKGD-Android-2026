package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Created by johnkennedy on 2/9/17.
 */

public class MeasurementDbHelper extends SQLiteOpenHelper {


    public MeasurementDbHelper(Context context) {
        super(context, MeasurementContract.DATABASE_NAME, null, MeasurementContract.DATABASE_VERSION);
    }
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(MeasurementContract.BodyMeasurements.SQL_CREATE_BODYMEASUREMENTS);
    }
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // This database is only a cache for online data, so its upgrade policy is
        // to simply to discard the data and start over
        db.execSQL(MeasurementContract.BodyMeasurements.SQL_DELETE_BODYMEASUREMENTS);
        onCreate(db);
    }
    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        onUpgrade(db, oldVersion, newVersion);
    }
    public void onOpen(SQLiteDatabase db) {

    }
}
