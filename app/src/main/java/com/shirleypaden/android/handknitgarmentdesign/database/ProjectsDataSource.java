package com.shirleypaden.android.handknitgarmentdesign.database;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.shirleypaden.android.handknitgarmentdesign.domains.MeasurementContract;
import com.shirleypaden.android.handknitgarmentdesign.domains.MeasurementDbHelper;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by johnkennedy on 2/14/17.
 */

public class ProjectsDataSource {
    // Database fields
    private SQLiteDatabase database;
    private MeasurementDbHelper dbHelper;
    private String[] allColumns = {
            MeasurementContract.Projects.COLUMN_PROJNAME,
            MeasurementContract.Projects.COLUMN_PROJDETAIL,
            MeasurementContract.Projects.COLUMN_PROJCREATED,
            MeasurementContract.Projects.COLUMN_PROJMODIFIED};

    public ProjectsDataSource(Context context) {
        dbHelper = new MeasurementDbHelper(context);
    }

    public void openReadableDb() throws SQLException {
        database = dbHelper.getReadableDatabase();
    }

    public void openWriteableDb() throws SQLException {
        database = dbHelper.getWritableDatabase();
    }

    public void close() {
        dbHelper.close();
    }

    public List<Project> getAllProjects() {
        List<Project> projects = new ArrayList<Project>();

        // TODO - should we add a sort here, to put most recent modified on top?
        Cursor cursor = database.query(MeasurementContract.Projects.TABLE_NAME,
                allColumns, null, null, null, null, null);

        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            Project project = cursorToProject(cursor);
            projects.add(project);
            cursor.moveToNext();
        }
        // make sure to close the cursor
        cursor.close();
        return projects;
    }

    private Project cursorToProject(Cursor cursor) {
        Project project = new Project(cursor.getString(0), cursor.getString(1), cursor.getLong(2), cursor.getLong(3));
        //project.setId(cursor.getLong(0));
        //project.setComment(cursor.getString(1));
        return project;
    }
}
