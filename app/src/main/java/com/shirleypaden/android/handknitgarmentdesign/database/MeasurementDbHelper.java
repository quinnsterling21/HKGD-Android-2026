package com.shirleypaden.android.handknitgarmentdesign.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Created by johnkennedy on 2/9/17.
 */

public class MeasurementDbHelper extends SQLiteOpenHelper {
    private static MeasurementDbHelper myDbInstance;

    public static synchronized MeasurementDbHelper getInstance(Context context) {

        // Use the application context, which will ensure that you
        // don't accidentally leak an Activity's context.
        // See this article for more information: http://bit.ly/6LRzfx
        if (myDbInstance == null) {
            myDbInstance = new MeasurementDbHelper(context.getApplicationContext());
        }
        return myDbInstance;
    }

    private MeasurementDbHelper(Context context) {
        /**
         * Constructor should be private to prevent direct instantiation.
         * make call to static method "getInstance()" instead.
         */
        super(context, MeasurementContract.DATABASE_NAME, null, MeasurementContract.DATABASE_VERSION);
    }

    public void onCreate(SQLiteDatabase db) {
        db.execSQL(MeasurementContract.Projects.SQL_CREATE_PROJECTS_V6);
    }

    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        switch(oldVersion) {
            case 1:
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V1_TO_V2_1_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V1_TO_V2_2_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V1_TO_V2_3_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V1_TO_V2_4_OF_4);
                // we want all updates, so no break statement here...
            case 2:
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V2_TO_V3_1_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V2_TO_V3_2_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V2_TO_V3_3_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V2_TO_V3_4_OF_4);
                // we want all updates, so no break statement here...
            case 3:
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V3_TO_V4_1_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V3_TO_V4_2_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V3_TO_V4_3_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V3_TO_V4_4_OF_4);
                // we want all updates, so no break statement here...
            case 4:
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V4_TO_V5_1_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V4_TO_V5_2_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V4_TO_V5_3_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V4_TO_V5_4_OF_4);
                // we want all updates, so no break statement here...
            case 5:
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V5_TO_V6_1_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V5_TO_V6_2_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V5_TO_V6_3_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V5_TO_V6_4_OF_4);
                // we want all updates, so no break statement here...
            case 6:
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V6_TO_V7_1_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V6_TO_V7_2_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V6_TO_V7_3_OF_4);
                db.execSQL(MeasurementContract.Projects.SQL_UPGRADE_V6_TO_V7_4_OF_4);
                // we want all updates, so no break statement here...
            case 7:
                // the next item we need to update
        }
    }

    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        onUpgrade(db, oldVersion, newVersion);
    }

    public void onOpen(SQLiteDatabase db) {
    }
}
