package com.shirleypaden.android.handknitgarmentdesign.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.AsyncTask;
import android.util.Log;

import com.shirleypaden.android.handknitgarmentdesign.domains.BodyMeasurement;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;
import com.shirleypaden.android.handknitgarmentdesign.domains.Swatch;

import java.util.ArrayList;
import java.util.Date;

/**
 * Created by johnkennedy on 2/14/17.
 */

public class ProjectsDataSource {
    // Database fields
    private SQLiteDatabase database;
    private MeasurementDbHelper dbHelper;
    private String[] allProjectColumns = {
            "_id",
            MeasurementContract.Projects.COLUMN_PROJNAME,
            MeasurementContract.Projects.COLUMN_PROJDETAIL,
            MeasurementContract.Projects.COLUMN_PROJTYPE,
            MeasurementContract.Projects.COLUMN_PROJCREATED,
            MeasurementContract.Projects.COLUMN_PROJMODIFIED
    };
    private String[] allSwatchColumns = {
            "_id",
            MeasurementContract.Swatches.COLUMN_STS,
            MeasurementContract.Swatches.COLUMN_ROWS,
            MeasurementContract.Swatches.COLUMN_SELV,
            MeasurementContract.Swatches.COLUMN_PROJID
    };
    private String[] allBodyMeasurementColumns = {
            "_id",
            MeasurementContract.BodyMeasurements.COLUMN_PROJECTID,
            MeasurementContract.BodyMeasurements.COLUMN_BODYSHOULDERWIDTH,
            MeasurementContract.BodyMeasurements.COLUMN_BODYSHOULDERWIDTHEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYCHESTBUST,
            MeasurementContract.BodyMeasurements.COLUMN_BODYCHESTBUSTEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYARMHOLEDEPTH,
            MeasurementContract.BodyMeasurements.COLUMN_BODYARMHOLEDEPTHEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYRAGLANDEPTH,
            MeasurementContract.BodyMeasurements.COLUMN_BODYRAGLANDEPTHEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYWAIST,
            MeasurementContract.BodyMeasurements.COLUMN_BODYWAISTEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYHIPS,
            MeasurementContract.BodyMeasurements.COLUMN_BODYHIPSEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYNECKWIDTH,
            MeasurementContract.BodyMeasurements.COLUMN_BODYNECKWIDTHEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYNECKDEPTH,
            MeasurementContract.BodyMeasurements.COLUMN_BODYNECKDEPTHEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENATBACK,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENATBACKEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENATFRONT,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENATFRONTEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYSLEEVELENGTH,
            MeasurementContract.BodyMeasurements.COLUMN_BODYSLEEVELENGTHEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYUPPERARM,
            MeasurementContract.BodyMeasurements.COLUMN_BODYUPPERARMEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYWRISTBOTTOM,
            MeasurementContract.BodyMeasurements.COLUMN_BODYWRISTBOTTOMEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOUNDERARM,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOUNDERARMEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENSHOULDERTOWAIST,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENSHOULDERTOWAISTEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOHIP,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOHIPEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT,
            MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYCIRCUMFERENCEOFGARMENT,
            MeasurementContract.BodyMeasurements.COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE,
            MeasurementContract.BodyMeasurements.COLUMN_BODYNECKTOWRIST
    };

    public ProjectsDataSource(Context context) {
        dbHelper = new MeasurementDbHelper(context);
    }

    public void openReadableDb() throws SQLException {
        //AsyncReadableDB task = new AsyncReadableDB();
        //task.execute(dbHelper);
        //database = dbHelper.getReadableDatabase();
    }

    public void openWriteableDb() throws SQLException {
        // Use Async here (except when setting up for testing)
        AsyncWritableDB task = new AsyncWritableDB();
        task.execute(dbHelper);
        //database = dbHelper.getWritableDatabase();
    }

    public void close() {
        dbHelper.close();
    }

    public void deleteWholeProject(Long projectId) {
        // This method will be the one used to delete all records in all tables related to the project
        deleteSwatch(projectId);
        deleteBodyMeasurement(projectId);
        deleteProject(projectId);
    }

    public Project createProject(String projName, String projDetail, String projType) {
        ContentValues values = new ContentValues();
        values.put(MeasurementContract.Projects.COLUMN_PROJNAME, projName);
        values.put(MeasurementContract.Projects.COLUMN_PROJDETAIL, projDetail);
        values.put(MeasurementContract.Projects.COLUMN_PROJTYPE, projType);
        values.put(MeasurementContract.Projects.COLUMN_PROJCREATED, getUnixTime());
        values.put(MeasurementContract.Projects.COLUMN_PROJMODIFIED, getUnixTime());
        long insertId = database.insert(MeasurementContract.Projects.TABLE_NAME, null, values);
        Log.d("INSERT RESULT", "ID: " + insertId);
        Cursor cursor = database.query(MeasurementContract.Projects.TABLE_NAME,
                allProjectColumns, "_id = " + insertId, null, null, null, null);
        cursor.moveToFirst();
        Project newProject = cursorToProject(cursor);
        cursor.close();
        return newProject;
        // TODO - do we create child (i.e. BodyMeasurement and Swatch tables table entries here also?
    }

    private void deleteProject(Long projectId) {
        database.delete(MeasurementContract.Projects.TABLE_NAME, "_id = " + projectId, null);
    }

    public Swatch createSwatch(double stsPerInch, double rowsPerInch, int selvedgeSts, Long projectId) {
        ContentValues values = new ContentValues();
        values.put(MeasurementContract.Swatches.COLUMN_STS, stsPerInch);
        values.put(MeasurementContract.Swatches.COLUMN_ROWS, rowsPerInch);
        values.put(MeasurementContract.Swatches.COLUMN_SELV, selvedgeSts);
        values.put(MeasurementContract.Swatches.COLUMN_PROJID, projectId);
        long insertId = database.insert(MeasurementContract.Swatches.TABLE_NAME, null, values);
        Cursor cursor = database.query(MeasurementContract.Swatches.TABLE_NAME, allSwatchColumns,
                "_id = " + insertId, null, null, null, null);
        cursor.moveToFirst();
        Swatch newSwatch = cursorToSwatch(cursor);
        cursor.close();
        return newSwatch;
    }

    private void deleteSwatch(Long projectId) {
        database.delete(MeasurementContract.Swatches.TABLE_NAME, "projectId = " + projectId, null);
    }

    public BodyMeasurement createBodyMeasurement(
            Long projectId, double bodyShoulderWidth, double bodyShoulderWidthEase,
            double bodyChestBust, double bodyChestBustEase, double bodyArmholeDepth,
            double bodyArmholeDepthEase, double bodyRaglanDepth, double bodyRaglanDepthEase,
            double bodyWaist, double bodyWaistEase, double bodyHips,
            double bodyHipsEase, double bodyNeckWidth, double bodyNeckWidthEase,
            double bodyNeckDepth, double bodyNeckDepthEase, double bodyLenAtBack,
            double bodyLenAtBackEase, double bodyLenAtFront, double bodyLenAtFrontEase,
            double bodyLenArmholeToLowerFrontEdge, double bodyLenArmholeToLowerFrontEdgeEase,
            double bodySleeveLength, double bodySleeveLengthEase, double bodyUpperArm,
            double bodyUpperArmEase, double bodyWristBottom, double bodyWristBottomEase,
            double bodyLenWaistToUnderarm, double bodyLenWaistToUnderarmEase,
            double bodyLenShoulderToWaist, double bodyLenShoulderToWaistEase,
            double bodyLenWaistToHip, double bodyLenWaistToHipEase,
            double bodyLenWaistToBottomEdgeOfGarment, double bodyLenWaistToBottomEdgeOfGarmentEase,
            double bodyCircumferenceOfGarment, double bodyCircumferenceOfGarmentEase,
            double bodyNeckToWrist) {
        ContentValues values = new ContentValues();
        values.put(MeasurementContract.BodyMeasurements.COLUMN_PROJECTID, projectId);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYSHOULDERWIDTH, bodyShoulderWidth);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYSHOULDERWIDTHEASE, bodyShoulderWidthEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYCHESTBUST, bodyChestBust);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYCHESTBUSTEASE, bodyChestBustEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYARMHOLEDEPTH, bodyArmholeDepth);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYARMHOLEDEPTHEASE, bodyArmholeDepthEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYRAGLANDEPTH, bodyRaglanDepth);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYRAGLANDEPTHEASE, bodyRaglanDepthEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYWAIST, bodyWaist);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYWAISTEASE, bodyWaistEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYHIPS, bodyHips);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYHIPSEASE, bodyHipsEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYNECKWIDTH, bodyNeckWidth);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYNECKWIDTHEASE, bodyNeckWidthEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYNECKDEPTH, bodyNeckDepth);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYNECKDEPTHEASE, bodyNeckDepthEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENATBACK, bodyLenAtBack);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENATBACKEASE, bodyLenAtBackEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENATFRONT, bodyLenAtFront);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENATFRONTEASE, bodyLenAtFrontEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE, bodyLenArmholeToLowerFrontEdge);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE, bodyLenArmholeToLowerFrontEdgeEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYSLEEVELENGTH, bodySleeveLength);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYSLEEVELENGTHEASE, bodySleeveLengthEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYUPPERARM, bodyUpperArm);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYUPPERARMEASE, bodyUpperArmEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYWRISTBOTTOM, bodyWristBottom);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYWRISTBOTTOMEASE, bodyWristBottomEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOUNDERARM, bodyLenWaistToUnderarm);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOUNDERARMEASE, bodyLenWaistToUnderarmEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENSHOULDERTOWAIST, bodyLenShoulderToWaist);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENSHOULDERTOWAISTEASE, bodyLenShoulderToWaistEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOHIP, bodyLenWaistToHip);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOHIPEASE, bodyLenWaistToHipEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT, bodyLenWaistToBottomEdgeOfGarment);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE, bodyLenWaistToBottomEdgeOfGarmentEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYCIRCUMFERENCEOFGARMENT, bodyCircumferenceOfGarment);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE, bodyCircumferenceOfGarmentEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYNECKTOWRIST, bodyNeckToWrist);
        long insertId = database.insert(MeasurementContract.BodyMeasurements.TABLE_NAME, null, values);
        Cursor cursor = database.query(MeasurementContract.BodyMeasurements.TABLE_NAME,
                allBodyMeasurementColumns, "_id = " + insertId, null, null, null, null);
        cursor.moveToFirst();
        BodyMeasurement newBodyMeasurement = cursorToBodyMeasurement(cursor);
        cursor.close();
        return newBodyMeasurement;
    }

    // TODO - move all DB operations to Asynctask?
    public BodyMeasurement updateBodyMeasurement(
            Long projectId, double bodyShoulderWidth, double bodyShoulderWidthEase,
            double bodyChestBust, double bodyChestBustEase, double bodyArmholeDepth,
            double bodyArmholeDepthEase, double bodyRaglanDepth, double bodyRaglanDepthEase,
            double bodyWaist, double bodyWaistEase, double bodyHips,
            double bodyHipsEase, double bodyNeckWidth, double bodyNeckWidthEase,
            double bodyNeckDepth, double bodyNeckDepthEase, double bodyLenAtBack,
            double bodyLenAtBackEase, double bodyLenAtFront, double bodyLenAtFrontEase,
            double bodyLenArmholeToLowerFrontEdge, double bodyLenArmholeToLowerFrontEdgeEase,
            double bodySleeveLength, double bodySleeveLengthEase, double bodyUpperArm,
            double bodyUpperArmEase, double bodyWristBottom, double bodyWristBottomEase,
            double bodyLenWaistToUnderarm, double bodyLenWaistToUnderarmEase,
            double bodyLenShoulderToWaist, double bodyLenShoulderToWaistEase,
            double bodyLenWaistToHip, double bodyLenWaistToHipEase,
            double bodyLenWaistToBottomEdgeOfGarment, double bodyLenWaistToBottomEdgeOfGarmentEase,
            double bodyCircumferenceOfGarment, double bodyCircumferenceOfGarmentEase,
            double bodyNeckToWrist) {
        ContentValues values = new ContentValues();
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYSHOULDERWIDTH, bodyShoulderWidth);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYSHOULDERWIDTHEASE, bodyShoulderWidthEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYCHESTBUST, bodyChestBust);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYCHESTBUSTEASE, bodyChestBustEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYARMHOLEDEPTH, bodyArmholeDepth);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYARMHOLEDEPTHEASE, bodyArmholeDepthEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYRAGLANDEPTH, bodyRaglanDepth);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYRAGLANDEPTHEASE, bodyRaglanDepthEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYWAIST, bodyWaist);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYWAISTEASE, bodyWaistEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYHIPS, bodyHips);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYHIPSEASE, bodyHipsEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYNECKWIDTH, bodyNeckWidth);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYNECKWIDTHEASE, bodyNeckWidthEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYNECKDEPTH, bodyNeckDepth);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYNECKDEPTHEASE, bodyNeckDepthEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENATBACK, bodyLenAtBack);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENATBACKEASE, bodyLenAtBackEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENATFRONT, bodyLenAtFront);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENATFRONTEASE, bodyLenAtFrontEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE, bodyLenArmholeToLowerFrontEdge);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE, bodyLenArmholeToLowerFrontEdgeEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYSLEEVELENGTH, bodySleeveLength);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYSLEEVELENGTHEASE, bodySleeveLengthEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYUPPERARM, bodyUpperArm);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYUPPERARMEASE, bodyUpperArmEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYWRISTBOTTOM, bodyWristBottom);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYWRISTBOTTOMEASE, bodyWristBottomEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOUNDERARM, bodyLenWaistToUnderarm);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOUNDERARMEASE, bodyLenWaistToUnderarmEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENSHOULDERTOWAIST, bodyLenShoulderToWaist);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENSHOULDERTOWAISTEASE, bodyLenShoulderToWaistEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOHIP, bodyLenWaistToHip);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOHIPEASE, bodyLenWaistToHipEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT, bodyLenWaistToBottomEdgeOfGarment);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE, bodyLenWaistToBottomEdgeOfGarmentEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYCIRCUMFERENCEOFGARMENT, bodyCircumferenceOfGarment);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE, bodyCircumferenceOfGarmentEase);
        values.put(MeasurementContract.BodyMeasurements.COLUMN_BODYNECKTOWRIST, bodyNeckToWrist);

        int rowsAffected = database.update(MeasurementContract.BodyMeasurements.TABLE_NAME, values,
                MeasurementContract.BodyMeasurements.COLUMN_PROJECTID + " = " + projectId, null);

        Cursor cursor = database.query(MeasurementContract.BodyMeasurements.TABLE_NAME,
                allBodyMeasurementColumns,
                MeasurementContract.BodyMeasurements.COLUMN_PROJECTID + " = " + projectId,
                null, null, null, null);

        cursor.moveToFirst();
        BodyMeasurement newBodyMeasurement = cursorToBodyMeasurement(cursor);
        cursor.close();
        return newBodyMeasurement;
    }

    private void deleteBodyMeasurement(Long projectId) {
        database.delete(MeasurementContract.BodyMeasurements.TABLE_NAME, "projectId = " + projectId, null);
    }

    public ArrayList<Project> getAllProjects() {
        ArrayList<Project> projects = new ArrayList<Project>();

        // TODO - should we add a sort here, to put most recent modified on top?
        Cursor cursor = database.query(MeasurementContract.Projects.TABLE_NAME,
                allProjectColumns, null, null, null, null, null);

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

    public Project getProject(Long projectId) {
        Project project = null;
        Cursor cursor = database.query(MeasurementContract.Projects.TABLE_NAME,
                allProjectColumns,
                MeasurementContract.Projects._ID + " = " + projectId,
                null, null, null, null);
        if (cursor.moveToFirst()) {
            project = cursorToProject(cursor);
        } else {
            // TODO - should we create a default project if there was a problem finding one? NO?
        }
        cursor.close();
        return project;
    }

    private Project cursorToProject(Cursor cursor) {
        Project project = new Project(cursor.getLong(0), cursor.getString(1), cursor.getString(2),
                cursor.getString(3), cursor.getLong(4), cursor.getLong(5));
        //project.setId(cursor.getLong(0));
        //project.setComment(cursor.getString(1));
        return project;
    }

    public Swatch getProjectSwatch(Long projectId) {
        Swatch projSwatch;
        Cursor cursor = database.query(MeasurementContract.Swatches.TABLE_NAME,
                allSwatchColumns,
                MeasurementContract.Swatches.COLUMN_PROJID + " = " + projectId,
                null, null, null, null);
        if (cursor.moveToFirst()) {
            projSwatch = cursorToSwatch(cursor);
        } else {
            // TODO - should we create a default swatch if there was a problem finding one?
            projSwatch = new Swatch(0L,1.0,1.0,2,0L);
        }
        cursor.close();
        return projSwatch;
    }

    private Swatch cursorToSwatch(Cursor cursor) {
        Swatch swatch = new Swatch(cursor.getLong(0), cursor.getDouble(1), cursor.getDouble(2),
                cursor.getInt(3), cursor.getLong(4));
        return swatch;
    }

    public BodyMeasurement getProjectBodyMeasurement(Long projectId) {
        BodyMeasurement projBodyMeasurement;
        Cursor cursor = database.query(MeasurementContract.BodyMeasurements.TABLE_NAME,
                allBodyMeasurementColumns,
                MeasurementContract.BodyMeasurements.COLUMN_PROJECTID + " = " + projectId,
                null, null, null, null);
        if (cursor.moveToFirst()) {
            projBodyMeasurement = cursorToBodyMeasurement(cursor);
        } else {
            // TODO - should we create a default body measurement if there was a problem finding one?
            projBodyMeasurement = new BodyMeasurement (0L,0L,0d,0d,0d,0d,0d,0d,0d,0d,0d,0d,0d,
                    0d,0d,0d,0d,0d,0d,0d,0d,0d,0d,0d,0d,0d,0d,0d,
                    0d,0d,0d,0d,0d,0d,0d,0d,0d,0d,0d,0d,0d);
        }
        cursor.close();
        return projBodyMeasurement;
    }

    private BodyMeasurement cursorToBodyMeasurement(Cursor cursor) {
        BodyMeasurement bodyMeasurement = new BodyMeasurement(
                cursor.getLong(0),
                cursor.getLong(1),
                cursor.getDouble(2),
                cursor.getDouble(3),
                cursor.getDouble(4),
                cursor.getDouble(5),
                cursor.getDouble(6),
                cursor.getDouble(7),
                cursor.getDouble(8),
                cursor.getDouble(9),
                cursor.getDouble(10),
                cursor.getDouble(11),
                cursor.getDouble(12),
                cursor.getDouble(13),
                cursor.getDouble(14),
                cursor.getDouble(15),
                cursor.getDouble(16),
                cursor.getDouble(17),
                cursor.getDouble(18),
                cursor.getDouble(19),
                cursor.getDouble(20),
                cursor.getDouble(21),
                cursor.getDouble(22),
                cursor.getDouble(23),
                cursor.getDouble(24),
                cursor.getDouble(25),
                cursor.getDouble(26),
                cursor.getDouble(27),
                cursor.getDouble(28),
                cursor.getDouble(29),
                cursor.getDouble(30),
                cursor.getDouble(31),
                cursor.getDouble(32),
                cursor.getDouble(33),
                cursor.getDouble(34),
                cursor.getDouble(35),
                cursor.getDouble(36),
                cursor.getDouble(37),
                cursor.getDouble(38),
                cursor.getDouble(39),
                cursor.getDouble(40)
        );
        return bodyMeasurement;
    }

    private Long getUnixTime() {
        Date dateTime = new Date();
        Long unixTime = dateTime.getTime() / 1000;
        return  unixTime;
    }

    private class AsyncWritableDB extends AsyncTask<MeasurementDbHelper, Void, SQLiteDatabase> {
        protected SQLiteDatabase doInBackground(MeasurementDbHelper... params) {
            MeasurementDbHelper dbHelper = params[0];
            SQLiteDatabase mDatabase = dbHelper.getWritableDatabase();
            return mDatabase;
        }

        protected void onPostExecute(SQLiteDatabase mDatabase) {
            database = mDatabase;
        }
    }

    private class AsyncReadableDB extends AsyncTask<MeasurementDbHelper, Void, SQLiteDatabase> {
        protected SQLiteDatabase doInBackground(MeasurementDbHelper... params) {
            MeasurementDbHelper dbHelper = params[0];
            SQLiteDatabase mDatabase = dbHelper.getReadableDatabase();
            return mDatabase;
        }

        protected void onPostExecute(SQLiteDatabase mDatabase) {
            database = mDatabase;
        }
    }
}
