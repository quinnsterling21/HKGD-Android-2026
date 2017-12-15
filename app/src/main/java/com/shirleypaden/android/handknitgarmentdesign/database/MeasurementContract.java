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
    private static final String DOUBLE_TYPE        = " DOUBLE";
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
        public static final String COLUMN_PROJTYPE     = "projType";
        public static final String COLUMN_PROJCREATED  = "projCreated";
        public static final String COLUMN_PROJMODIFIED = "projModified";
        public static final String COLUMN_SWSTS       = "swStsPerInch";
        public static final String COLUMN_SWROWS      = "swRowsPerInch";
        public static final String COLUMN_SWSELV      = "swSelvedgeSts";
        public static final String COLUMN_BODYSHOULDERWIDTH = "bodyShoulderWidth";
        public static final String COLUMN_BODYSHOULDERWIDTHEASE = "bodyShoulderWidthEase";
        public static final String COLUMN_BODYCHESTBUST = "bodyChestBust";
        public static final String COLUMN_BODYCHESTBUSTEASE = "bodyChestBustEase";
        public static final String COLUMN_BODYARMHOLEDEPTH = "bodyArmholeDepth";
        public static final String COLUMN_BODYARMHOLEDEPTHEASE = "bodyArmholeDepthEase";
        public static final String COLUMN_BODYRAGLANDEPTH = "bodyRaglanDepth";
        public static final String COLUMN_BODYRAGLANDEPTHEASE = "bodyRaglanDepthEase";
        public static final String COLUMN_BODYWAIST = "bodyWaist";
        public static final String COLUMN_BODYWAISTEASE = "bodyWaistEase";
        public static final String COLUMN_BODYHIPS = "bodyHips";
        public static final String COLUMN_BODYHIPSEASE = "bodyHipsEase";
        public static final String COLUMN_BODYNECKWIDTH = "bodyNeckWidth";
        public static final String COLUMN_BODYNECKWIDTHEASE = "bodyNeckWidthEase";
        public static final String COLUMN_BODYNECKDEPTH = "bodyNeckDepth";
        public static final String COLUMN_BODYNECKDEPTHEASE = "bodyNeckDepthEase";
        public static final String COLUMN_BODYLENATBACK = "bodyLenAtBack";
        public static final String COLUMN_BODYLENATBACKEASE = "bodyLenAtBackEase";
        public static final String COLUMN_BODYLENATFRONT = "bodyLenAtFront";
        public static final String COLUMN_BODYLENATFRONTEASE = "bodyLenAtFrontEase";
        public static final String COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE = "bodyLenArmholeToLowerFrontEdge";
        public static final String COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE = "bodyLenArmholeToLowerFrontEdgeEase";
        public static final String COLUMN_BODYSLEEVELENGTH = "bodySleeveLength";
        public static final String COLUMN_BODYSLEEVELENGTHEASE = "bodySleeveLengthEase";
        public static final String COLUMN_BODYUPPERARM = "bodyUpperArm";
        public static final String COLUMN_BODYUPPERARMEASE = "bodyUpperArmEase";
        public static final String COLUMN_BODYWRISTBOTTOM = "bodyWristBottom";
        public static final String COLUMN_BODYWRISTBOTTOMEASE = "bodyWristBottomEase";
        public static final String COLUMN_BODYLENWAISTTOUNDERARM = "bodyLenWaistToUnderarm";
        public static final String COLUMN_BODYLENWAISTTOUNDERARMEASE = "bodyLenWaistToUnderarmEase";
        public static final String COLUMN_BODYLENSHOULDERTOWAIST = "bodyLenShoulderToWaist";
        public static final String COLUMN_BODYLENSHOULDERTOWAISTEASE = "bodyLenShoulderToWaistEase";
        public static final String COLUMN_BODYLENWAISTTOHIP = "bodyLenWaistToHip";
        public static final String COLUMN_BODYLENWAISTTOHIPEASE = "bodyLenWaistToHipEase";
        public static final String COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT = "bodyLenWaistToBottomEdgeOfGarment";
        public static final String COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE = "bodyLenWaistToBottomEdgeOfGarmentEase";
        public static final String COLUMN_BODYCIRCUMFERENCEOFGARMENT = "bodyCircumferenceOfGarment";
        public static final String COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE = "bodyCircumferenceOfGarmentEase";
        public static final String COLUMN_BODYNECKTOWRIST = "bodyNeckToWrist";

        public static final String SQL_CREATE_PROJECTS = "CREATE TABLE " +
                TABLE_NAME + " (" +
                _ID                                         + " INTEGER PRIMARY KEY"    + COMMA_SEP +
                COLUMN_PROJNAME                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJDETAIL                           + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJTYPE                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJCREATED                          + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_SWSTS                                + INT_TYPE                  + COMMA_SEP +
                COLUMN_SWROWS                               + INT_TYPE                  + COMMA_SEP +
                COLUMN_SWSELV                               + INT_TYPE                  + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYWAIST                            + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYHIPS                             + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + DOUBLE_TYPE +
                " )";
        public static final String SQL_DELETE_PROJECTS = "DROP TABLE IF EXISTS " + TABLE_NAME;
    }
}
