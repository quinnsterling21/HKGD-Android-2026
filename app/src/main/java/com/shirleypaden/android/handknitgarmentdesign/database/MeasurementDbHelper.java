package com.shirleypaden.android.handknitgarmentdesign.database;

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
        db.execSQL(MeasurementContract.Projects.SQL_CREATE_PROJECTS);
    }

    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // TODO - need to complete this section to do what is needed when the database is upgraded

        //onCreate(db);
    }

    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        onUpgrade(db, oldVersion, newVersion);
    }

    public void onOpen(SQLiteDatabase db) {
    }
}
