package com.shirleypaden.android.handknitgarmentdesign.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.shirleypaden.android.handknitgarmentdesign.domains.Project;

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
            MeasurementContract.Projects.COLUMN_PROJMODIFIED,
            MeasurementContract.Projects.COLUMN_SWSTS,
            MeasurementContract.Projects.COLUMN_SWROWS,
            MeasurementContract.Projects.COLUMN_SWSELV,
            MeasurementContract.Projects.COLUMN_STSAUTOMANUAL,
            MeasurementContract.Projects.COLUMN_STSODDEVENBODY,
            MeasurementContract.Projects.COLUMN_STSODDEVENSLEEVE,
            MeasurementContract.Projects.COLUMN_NECKTYPE,
            MeasurementContract.Projects.COLUMN_SHOULDERTYPE,
            MeasurementContract.Projects.COLUMN_CROPTYPE,
            MeasurementContract.Projects.COLUMN_BODYSHOULDERWIDTH,
            MeasurementContract.Projects.COLUMN_BODYSHOULDERWIDTHEASE,
            MeasurementContract.Projects.COLUMN_BODYCHESTBUST,
            MeasurementContract.Projects.COLUMN_BODYCHESTBUSTEASE,
            MeasurementContract.Projects.COLUMN_BODYARMHOLEDEPTH,
            MeasurementContract.Projects.COLUMN_BODYARMHOLEDEPTHEASE,
            MeasurementContract.Projects.COLUMN_BODYRAGLANDEPTH,
            MeasurementContract.Projects.COLUMN_BODYRAGLANDEPTHEASE,
            MeasurementContract.Projects.COLUMN_BODYWAIST,
            MeasurementContract.Projects.COLUMN_BODYWAISTEASE,
            MeasurementContract.Projects.COLUMN_BODYHIPS,
            MeasurementContract.Projects.COLUMN_BODYHIPSEASE,
            MeasurementContract.Projects.COLUMN_BODYNECKWIDTH,
            MeasurementContract.Projects.COLUMN_BODYNECKWIDTHEASE,
            MeasurementContract.Projects.COLUMN_BODYNECKDEPTH,
            MeasurementContract.Projects.COLUMN_BODYNECKDEPTHEASE,
            MeasurementContract.Projects.COLUMN_BODYLENATBACK,
            MeasurementContract.Projects.COLUMN_BODYLENATBACKEASE,
            MeasurementContract.Projects.COLUMN_BODYLENATFRONT,
            MeasurementContract.Projects.COLUMN_BODYLENATFRONTEASE,
            MeasurementContract.Projects.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE,
            MeasurementContract.Projects.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE,
            MeasurementContract.Projects.COLUMN_BODYSLEEVELENGTH,
            MeasurementContract.Projects.COLUMN_BODYSLEEVELENGTHEASE,
            MeasurementContract.Projects.COLUMN_BODYUPPERARM,
            MeasurementContract.Projects.COLUMN_BODYUPPERARMEASE,
            MeasurementContract.Projects.COLUMN_BODYWRISTBOTTOM,
            MeasurementContract.Projects.COLUMN_BODYWRISTBOTTOMEASE,
            MeasurementContract.Projects.COLUMN_BODYLENWAISTTOUNDERARM,
            MeasurementContract.Projects.COLUMN_BODYLENWAISTTOUNDERARMEASE,
            MeasurementContract.Projects.COLUMN_BODYLENSHOULDERTOWAIST,
            MeasurementContract.Projects.COLUMN_BODYLENSHOULDERTOWAISTEASE,
            MeasurementContract.Projects.COLUMN_BODYLENWAISTTOHIP,
            MeasurementContract.Projects.COLUMN_BODYLENWAISTTOHIPEASE,
            MeasurementContract.Projects.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT,
            MeasurementContract.Projects.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE,
            MeasurementContract.Projects.COLUMN_BODYCIRCUMFERENCEOFGARMENT,
            MeasurementContract.Projects.COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE,
            MeasurementContract.Projects.COLUMN_BODYNECKTOWRIST,
            MeasurementContract.Projects.COLUMN_BODYHIPHEIGHT,
            MeasurementContract.Projects.COLUMN_UNITSIMPERIAL
    };

    public ProjectsDataSource(Context context) {
        dbHelper = MeasurementDbHelper.getInstance(context);
    }

    public void openReadableDb() throws SQLException {
        //AsyncReadableDB task = new AsyncReadableDB();
        //task.execute(dbHelper);
        //database = dbHelper.getReadableDatabase();
    }

    public void openWriteableDb() throws SQLException {
        // Use Async here (except when setting up for testing)
        //AsyncWritableDB task = new AsyncWritableDB();
        //task.execute(dbHelper);
        database = dbHelper.getWritableDatabase();
    }

    public void close() {
        dbHelper.close();
    }

    public Project updateOrInsertProject(Project project) {
        if (project.getProjId() > 0L) {
            // Update the project
            return updateProject(project);
        } else {
            // Create a new project
            return createProject(project);
        }
    }

    public Project createProject(String projName, String projDetail, String projType,
                                 double stsPerInch, double rowsPerInch, int selvedgeSts,
                                 int stsAutoManual, int stsOddEvenBody, int stsOddEvenSleeve,
                                 String neckType, String bodyShoulderType, String cropType,
                                 double bodyShoulderWidth, double bodyShoulderWidthEase,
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
                                 double bodyNeckToWrist, double bodyHipHeight, boolean unitsImperial) {
        ContentValues values = new ContentValues();
        values.put(MeasurementContract.Projects.COLUMN_PROJNAME, projName);
        values.put(MeasurementContract.Projects.COLUMN_PROJDETAIL, projDetail);
        values.put(MeasurementContract.Projects.COLUMN_PROJTYPE, projType);
        values.put(MeasurementContract.Projects.COLUMN_PROJCREATED, getUnixTime());
        values.put(MeasurementContract.Projects.COLUMN_PROJMODIFIED, getUnixTime());
        values.put(MeasurementContract.Projects.COLUMN_SWSTS, stsPerInch);
        values.put(MeasurementContract.Projects.COLUMN_SWROWS, rowsPerInch);
        values.put(MeasurementContract.Projects.COLUMN_SWSELV, selvedgeSts);
        values.put(MeasurementContract.Projects.COLUMN_STSAUTOMANUAL, stsAutoManual);
        values.put(MeasurementContract.Projects.COLUMN_STSODDEVENBODY, stsOddEvenBody);
        values.put(MeasurementContract.Projects.COLUMN_STSODDEVENSLEEVE, stsOddEvenSleeve);
        values.put(MeasurementContract.Projects.COLUMN_NECKTYPE, neckType);
        values.put(MeasurementContract.Projects.COLUMN_SHOULDERTYPE, bodyShoulderType);
        values.put(MeasurementContract.Projects.COLUMN_CROPTYPE, cropType);
        values.put(MeasurementContract.Projects.COLUMN_BODYSHOULDERWIDTH, bodyShoulderWidth);
        values.put(MeasurementContract.Projects.COLUMN_BODYSHOULDERWIDTHEASE, bodyShoulderWidthEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYCHESTBUST, bodyChestBust);
        values.put(MeasurementContract.Projects.COLUMN_BODYCHESTBUSTEASE, bodyChestBustEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYARMHOLEDEPTH, bodyArmholeDepth);
        values.put(MeasurementContract.Projects.COLUMN_BODYARMHOLEDEPTHEASE, bodyArmholeDepthEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYRAGLANDEPTH, bodyRaglanDepth);
        values.put(MeasurementContract.Projects.COLUMN_BODYRAGLANDEPTHEASE, bodyRaglanDepthEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYWAIST, bodyWaist);
        values.put(MeasurementContract.Projects.COLUMN_BODYWAISTEASE, bodyWaistEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYHIPS, bodyHips);
        values.put(MeasurementContract.Projects.COLUMN_BODYHIPSEASE, bodyHipsEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKWIDTH, bodyNeckWidth);
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKWIDTHEASE, bodyNeckWidthEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKDEPTH, bodyNeckDepth);
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKDEPTHEASE, bodyNeckDepthEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATBACK, bodyLenAtBack);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATBACKEASE, bodyLenAtBackEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATFRONT, bodyLenAtFront);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATFRONTEASE, bodyLenAtFrontEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE, bodyLenArmholeToLowerFrontEdge);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE, bodyLenArmholeToLowerFrontEdgeEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYSLEEVELENGTH, bodySleeveLength);
        values.put(MeasurementContract.Projects.COLUMN_BODYSLEEVELENGTHEASE, bodySleeveLengthEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYUPPERARM, bodyUpperArm);
        values.put(MeasurementContract.Projects.COLUMN_BODYUPPERARMEASE, bodyUpperArmEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYWRISTBOTTOM, bodyWristBottom);
        values.put(MeasurementContract.Projects.COLUMN_BODYWRISTBOTTOMEASE, bodyWristBottomEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOUNDERARM, bodyLenWaistToUnderarm);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOUNDERARMEASE, bodyLenWaistToUnderarmEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENSHOULDERTOWAIST, bodyLenShoulderToWaist);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENSHOULDERTOWAISTEASE, bodyLenShoulderToWaistEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOHIP, bodyLenWaistToHip);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOHIPEASE, bodyLenWaistToHipEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT, bodyLenWaistToBottomEdgeOfGarment);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE, bodyLenWaistToBottomEdgeOfGarmentEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYCIRCUMFERENCEOFGARMENT, bodyCircumferenceOfGarment);
        values.put(MeasurementContract.Projects.COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE, bodyCircumferenceOfGarmentEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKTOWRIST, bodyNeckToWrist);
        values.put(MeasurementContract.Projects.COLUMN_BODYHIPHEIGHT, bodyHipHeight);
        values.put(MeasurementContract.Projects.COLUMN_UNITSIMPERIAL, unitsImperial ? 1 : 0);

        long insertId = database.insert(MeasurementContract.Projects.TABLE_NAME, null, values);
        //Log.d("INSERT RESULT", "ID: " + insertId);
        Cursor cursor = database.query(MeasurementContract.Projects.TABLE_NAME,
                allProjectColumns, "_id = " + insertId, null, null, null, null);
        cursor.moveToFirst();
        Project newProject = cursorToProject(cursor);
        cursor.close();
        return newProject;
    }

    private Project createProject(Project project) {
        ContentValues values = new ContentValues();
        values.put(MeasurementContract.Projects.COLUMN_PROJNAME, project.getProjName());
        values.put(MeasurementContract.Projects.COLUMN_PROJDETAIL, project.getProjDetail());
        values.put(MeasurementContract.Projects.COLUMN_PROJTYPE, project.getProjType());
        values.put(MeasurementContract.Projects.COLUMN_PROJCREATED, project.getProjCreated());
        values.put(MeasurementContract.Projects.COLUMN_PROJMODIFIED, project.getProjModified());
        values.put(MeasurementContract.Projects.COLUMN_SWSTS, project.getSwStsPerInch());
        values.put(MeasurementContract.Projects.COLUMN_SWROWS, project.getSwRowsPerInch());
        values.put(MeasurementContract.Projects.COLUMN_SWSELV, project.getSwSelvedgeSts());
        values.put(MeasurementContract.Projects.COLUMN_STSAUTOMANUAL, project.getStsCountAutoManual());
        values.put(MeasurementContract.Projects.COLUMN_STSODDEVENBODY, project.getStsCountEvenBody());
        values.put(MeasurementContract.Projects.COLUMN_STSODDEVENSLEEVE, project.getStsCountEvenSleeve());
        values.put(MeasurementContract.Projects.COLUMN_NECKTYPE, project.getNeckType());
        values.put(MeasurementContract.Projects.COLUMN_SHOULDERTYPE, project.getBodyShoulderType());
        values.put(MeasurementContract.Projects.COLUMN_CROPTYPE, project.getCropType());
        values.put(MeasurementContract.Projects.COLUMN_BODYSHOULDERWIDTH, project.getBodyShoulderWidth());
        values.put(MeasurementContract.Projects.COLUMN_BODYSHOULDERWIDTHEASE, project.getBodyShoulderWidthEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYCHESTBUST, project.getBodyChestBust());
        values.put(MeasurementContract.Projects.COLUMN_BODYCHESTBUSTEASE, project.getBodyChestBustEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYARMHOLEDEPTH, project.getBodyArmholeDepth());
        values.put(MeasurementContract.Projects.COLUMN_BODYARMHOLEDEPTHEASE, project.getBodyArmholeDepthEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYRAGLANDEPTH, project.getBodyRaglanDepth());
        values.put(MeasurementContract.Projects.COLUMN_BODYRAGLANDEPTHEASE, project.getBodyRaglanDepthEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYWAIST, project.getBodyWaist());
        values.put(MeasurementContract.Projects.COLUMN_BODYWAISTEASE, project.getBodyWaistEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYHIPS, project.getBodyHips());
        values.put(MeasurementContract.Projects.COLUMN_BODYHIPSEASE, project.getBodyHipsEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKWIDTH, project.getBodyNeckWidth());
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKWIDTHEASE, project.getBodyNeckWidthEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKDEPTH, project.getBodyNeckDepth());
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKDEPTHEASE, project.getBodyNeckDepthEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATBACK, project.getBodyLenAtBack());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATBACKEASE, project.getBodyLenAtBackEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATFRONT, project.getBodyLenAtFront());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATFRONTEASE, project.getBodyLenAtFrontEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE, project.getBodyLenArmholeToLowerFrontEdge());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE, project.getBodyLenArmholeToLowerFrontEdgeEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYSLEEVELENGTH, project.getBodySleeveLength());
        values.put(MeasurementContract.Projects.COLUMN_BODYSLEEVELENGTHEASE, project.getBodySleeveLengthEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYUPPERARM, project.getBodyUpperArm());
        values.put(MeasurementContract.Projects.COLUMN_BODYUPPERARMEASE, project.getBodyUpperArmEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYWRISTBOTTOM, project.getBodyWristBottom());
        values.put(MeasurementContract.Projects.COLUMN_BODYWRISTBOTTOMEASE, project.getBodyWristBottomEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOUNDERARM, project.getBodyLenWaistToUnderarm());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOUNDERARMEASE, project.getBodyLenWaistToUnderarmEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENSHOULDERTOWAIST, project.getBodyLenShoulderToWaist());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENSHOULDERTOWAISTEASE, project.getBodyLenShoulderToWaistEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOHIP, project.getBodyLenWaistToHip());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOHIPEASE, project.getBodyLenWaistToHipEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT, project.getBodyLenWaistToBottomEdgeOfGarment());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE, project.getBodyLenWaistToBottomEdgeOfGarmentEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYCIRCUMFERENCEOFGARMENT, project.getBodyCircumferenceOfGarment());
        values.put(MeasurementContract.Projects.COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE, project.getBodyCircumferenceOfGarmentEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKTOWRIST, project.getBodyNeckToWrist());
        values.put(MeasurementContract.Projects.COLUMN_BODYHIPHEIGHT, project.getBodyHipHeight());
        values.put(MeasurementContract.Projects.COLUMN_UNITSIMPERIAL, project.isUnitsImperial() ? 1 : 0);

        long insertId = database.insert(MeasurementContract.Projects.TABLE_NAME, null, values);
        //Log.d("INSERT RESULT", "ID: " + insertId);
        Cursor cursor = database.query(MeasurementContract.Projects.TABLE_NAME,
                allProjectColumns, "_id = " + insertId, null, null, null, null);
        cursor.moveToFirst();
        Project newProject = cursorToProject(cursor);
        cursor.close();
        return newProject;
    }

    public void deleteProject(Long projectId) {
        database.delete(MeasurementContract.Projects.TABLE_NAME, "_id = " + projectId, null);
    }

    public Project updateProject(
            Long projectId, String projName, String projDetail, String projType,
            double stsPerInch, double rowsPerInch, int selvedgeSts,
            int stsAutoManual, int stsOddEvenBody, int stsOddEvenSleeve,
            String neckType, String bodyShoulderType, String cropType,
            double bodyShoulderWidth, double bodyShoulderWidthEase,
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
            double bodyNeckToWrist, double bodyHipHeight, boolean unitsImperial) {
        ContentValues values = new ContentValues();
        values.put(MeasurementContract.Projects.COLUMN_PROJNAME, projName);
        values.put(MeasurementContract.Projects.COLUMN_PROJDETAIL, projDetail);
        values.put(MeasurementContract.Projects.COLUMN_PROJTYPE, projType);
        //values.put(MeasurementContract.Projects.COLUMN_PROJCREATED, getUnixTime());
        values.put(MeasurementContract.Projects.COLUMN_PROJMODIFIED, getUnixTime());
        values.put(MeasurementContract.Projects.COLUMN_SWSTS, stsPerInch);
        values.put(MeasurementContract.Projects.COLUMN_SWROWS, rowsPerInch);
        values.put(MeasurementContract.Projects.COLUMN_SWSELV, selvedgeSts);
        values.put(MeasurementContract.Projects.COLUMN_STSAUTOMANUAL, stsAutoManual);
        values.put(MeasurementContract.Projects.COLUMN_STSODDEVENBODY, stsOddEvenBody);
        values.put(MeasurementContract.Projects.COLUMN_STSODDEVENSLEEVE, stsOddEvenSleeve);
        values.put(MeasurementContract.Projects.COLUMN_NECKTYPE, neckType);
        values.put(MeasurementContract.Projects.COLUMN_SHOULDERTYPE, bodyShoulderType);
        values.put(MeasurementContract.Projects.COLUMN_CROPTYPE, cropType);
        values.put(MeasurementContract.Projects.COLUMN_BODYSHOULDERWIDTH, bodyShoulderWidth);
        values.put(MeasurementContract.Projects.COLUMN_BODYSHOULDERWIDTHEASE, bodyShoulderWidthEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYCHESTBUST, bodyChestBust);
        values.put(MeasurementContract.Projects.COLUMN_BODYCHESTBUSTEASE, bodyChestBustEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYARMHOLEDEPTH, bodyArmholeDepth);
        values.put(MeasurementContract.Projects.COLUMN_BODYARMHOLEDEPTHEASE, bodyArmholeDepthEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYRAGLANDEPTH, bodyRaglanDepth);
        values.put(MeasurementContract.Projects.COLUMN_BODYRAGLANDEPTHEASE, bodyRaglanDepthEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYWAIST, bodyWaist);
        values.put(MeasurementContract.Projects.COLUMN_BODYWAISTEASE, bodyWaistEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYHIPS, bodyHips);
        values.put(MeasurementContract.Projects.COLUMN_BODYHIPSEASE, bodyHipsEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKWIDTH, bodyNeckWidth);
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKWIDTHEASE, bodyNeckWidthEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKDEPTH, bodyNeckDepth);
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKDEPTHEASE, bodyNeckDepthEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATBACK, bodyLenAtBack);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATBACKEASE, bodyLenAtBackEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATFRONT, bodyLenAtFront);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATFRONTEASE, bodyLenAtFrontEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE, bodyLenArmholeToLowerFrontEdge);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE, bodyLenArmholeToLowerFrontEdgeEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYSLEEVELENGTH, bodySleeveLength);
        values.put(MeasurementContract.Projects.COLUMN_BODYSLEEVELENGTHEASE, bodySleeveLengthEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYUPPERARM, bodyUpperArm);
        values.put(MeasurementContract.Projects.COLUMN_BODYUPPERARMEASE, bodyUpperArmEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYWRISTBOTTOM, bodyWristBottom);
        values.put(MeasurementContract.Projects.COLUMN_BODYWRISTBOTTOMEASE, bodyWristBottomEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOUNDERARM, bodyLenWaistToUnderarm);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOUNDERARMEASE, bodyLenWaistToUnderarmEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENSHOULDERTOWAIST, bodyLenShoulderToWaist);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENSHOULDERTOWAISTEASE, bodyLenShoulderToWaistEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOHIP, bodyLenWaistToHip);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOHIPEASE, bodyLenWaistToHipEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT, bodyLenWaistToBottomEdgeOfGarment);
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE, bodyLenWaistToBottomEdgeOfGarmentEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYCIRCUMFERENCEOFGARMENT, bodyCircumferenceOfGarment);
        values.put(MeasurementContract.Projects.COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE, bodyCircumferenceOfGarmentEase);
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKTOWRIST, bodyNeckToWrist);
        values.put(MeasurementContract.Projects.COLUMN_BODYHIPHEIGHT, bodyHipHeight);
        values.put(MeasurementContract.Projects.COLUMN_UNITSIMPERIAL, unitsImperial ? 1 : 0);

        int rowsAffected = database.update(MeasurementContract.Projects.TABLE_NAME, values,
                MeasurementContract.Projects._ID + " = " + projectId, null);

        Cursor cursor = database.query(MeasurementContract.Projects.TABLE_NAME,
                allProjectColumns,
                MeasurementContract.Projects._ID + " = " + projectId,
                null, null, null, null);

        cursor.moveToFirst();
        Project project = cursorToProject(cursor);
        cursor.close();
        return project;
    }

    private Project updateProject(Project project) {
        ContentValues values = new ContentValues();
        values.put(MeasurementContract.Projects.COLUMN_PROJNAME, project.getProjName());
        values.put(MeasurementContract.Projects.COLUMN_PROJDETAIL, project.getProjDetail());
        values.put(MeasurementContract.Projects.COLUMN_PROJTYPE, project.getProjType());
        //values.put(MeasurementContract.Projects.COLUMN_PROJCREATED, getUnixTime());
        values.put(MeasurementContract.Projects.COLUMN_PROJMODIFIED, getUnixTime());
        values.put(MeasurementContract.Projects.COLUMN_SWSTS, project.getSwStsPerInch());
        values.put(MeasurementContract.Projects.COLUMN_SWROWS, project.getSwRowsPerInch());
        values.put(MeasurementContract.Projects.COLUMN_SWSELV, project.getSwSelvedgeSts());
        values.put(MeasurementContract.Projects.COLUMN_STSAUTOMANUAL, project.getStsCountAutoManual());
        values.put(MeasurementContract.Projects.COLUMN_STSODDEVENBODY, project.getStsCountEvenBody());
        values.put(MeasurementContract.Projects.COLUMN_STSODDEVENSLEEVE, project.getStsCountEvenSleeve());
        values.put(MeasurementContract.Projects.COLUMN_NECKTYPE, project.getNeckType());
        values.put(MeasurementContract.Projects.COLUMN_SHOULDERTYPE, project.getBodyShoulderType());
        values.put(MeasurementContract.Projects.COLUMN_CROPTYPE, project.getCropType());
        values.put(MeasurementContract.Projects.COLUMN_BODYSHOULDERWIDTH, project.getBodyShoulderWidth());
        values.put(MeasurementContract.Projects.COLUMN_BODYSHOULDERWIDTHEASE, project.getBodyShoulderWidthEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYCHESTBUST, project.getBodyChestBust());
        values.put(MeasurementContract.Projects.COLUMN_BODYCHESTBUSTEASE, project.getBodyChestBustEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYARMHOLEDEPTH, project.getBodyArmholeDepth());
        values.put(MeasurementContract.Projects.COLUMN_BODYARMHOLEDEPTHEASE, project.getBodyArmholeDepthEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYRAGLANDEPTH, project.getBodyRaglanDepth());
        values.put(MeasurementContract.Projects.COLUMN_BODYRAGLANDEPTHEASE, project.getBodyRaglanDepthEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYWAIST, project.getBodyWaist());
        values.put(MeasurementContract.Projects.COLUMN_BODYWAISTEASE, project.getBodyWaistEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYHIPS, project.getBodyHips());
        values.put(MeasurementContract.Projects.COLUMN_BODYHIPSEASE, project.getBodyHipsEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKWIDTH, project.getBodyNeckWidth());
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKWIDTHEASE, project.getBodyNeckWidthEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKDEPTH, project.getBodyNeckDepth());
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKDEPTHEASE, project.getBodyNeckDepthEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATBACK, project.getBodyLenAtBack());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATBACKEASE, project.getBodyLenAtBackEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATFRONT, project.getBodyLenAtFront());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENATFRONTEASE, project.getBodyLenAtFrontEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE, project.getBodyLenArmholeToLowerFrontEdge());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE, project.getBodyLenArmholeToLowerFrontEdgeEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYSLEEVELENGTH, project.getBodySleeveLength());
        values.put(MeasurementContract.Projects.COLUMN_BODYSLEEVELENGTHEASE, project.getBodySleeveLengthEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYUPPERARM, project.getBodyUpperArm());
        values.put(MeasurementContract.Projects.COLUMN_BODYUPPERARMEASE, project.getBodyUpperArmEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYWRISTBOTTOM, project.getBodyWristBottom());
        values.put(MeasurementContract.Projects.COLUMN_BODYWRISTBOTTOMEASE, project.getBodyWristBottomEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOUNDERARM, project.getBodyLenWaistToUnderarm());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOUNDERARMEASE, project.getBodyLenWaistToUnderarmEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENSHOULDERTOWAIST, project.getBodyLenShoulderToWaist());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENSHOULDERTOWAISTEASE, project.getBodyLenShoulderToWaistEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOHIP, project.getBodyLenWaistToHip());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOHIPEASE, project.getBodyLenWaistToHipEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT, project.getBodyLenWaistToBottomEdgeOfGarment());
        values.put(MeasurementContract.Projects.COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE, project.getBodyLenWaistToBottomEdgeOfGarmentEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYCIRCUMFERENCEOFGARMENT, project.getBodyCircumferenceOfGarment());
        values.put(MeasurementContract.Projects.COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE, project.getBodyCircumferenceOfGarmentEase());
        values.put(MeasurementContract.Projects.COLUMN_BODYNECKTOWRIST, project.getBodyNeckToWrist());
        values.put(MeasurementContract.Projects.COLUMN_BODYHIPHEIGHT, project.getBodyHipHeight());
        values.put(MeasurementContract.Projects.COLUMN_UNITSIMPERIAL, project.isUnitsImperial() ? 1 : 0);

        int rowsAffected = database.update(MeasurementContract.Projects.TABLE_NAME, values,
                MeasurementContract.Projects._ID + " = " + project.getProjId(), null);

        Cursor cursor = database.query(MeasurementContract.Projects.TABLE_NAME,
                allProjectColumns,
                MeasurementContract.Projects._ID + " = " + project.getProjId(),
                null, null, null, null);

        cursor.moveToFirst();
        Project updatedProject = cursorToProject(cursor);
        cursor.close();
        return updatedProject;
    }

    public ArrayList<Project> getAllProjects() {
        ArrayList<Project> projects = new ArrayList<Project>();

        // TODO - should we add a sort here, to put most recent modified on top?
        Cursor cursor = database.query(MeasurementContract.Projects.TABLE_NAME,
                allProjectColumns, null, null, null, null, "projCreated DESC");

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
        }
        cursor.close();
        return project;
    }

    private Project cursorToProject(Cursor cursor) {
        Project project = new Project(cursor.getLong(0),
                cursor.getString(1),
                cursor.getString(2),
                cursor.getString(3),
                cursor.getLong(4),
                cursor.getLong(5),
                cursor.getDouble(6),
                cursor.getDouble(7),
                cursor.getInt(8),
                cursor.getInt(9),
                cursor.getInt(10),
                cursor.getInt(11),
                cursor.getString(12),
                cursor.getString(13),
                cursor.getString(14),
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
                cursor.getDouble(40),
                cursor.getDouble(41),
                cursor.getDouble(42),
                cursor.getDouble(43),
                cursor.getDouble(44),
                cursor.getDouble(45),
                cursor.getDouble(46),
                cursor.getDouble(47),
                cursor.getDouble(48),
                cursor.getDouble(49),
                cursor.getDouble(50),
                cursor.getDouble(51),
                cursor.getDouble(52),
                cursor.getDouble(53),
                cursor.getDouble(54),
                cursor.getInt(55) > 0);
        return project;
    }

    private Long getUnixTime() {
        Date dateTime = new Date();
        Long unixTime = dateTime.getTime() / 1000;
        return  unixTime;
    }
}
