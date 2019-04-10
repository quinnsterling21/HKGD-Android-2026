package com.shirleypaden.android.handknitgarmentdesign.database;

import android.provider.BaseColumns;

/**
 * Created by johnkennedy on 2/9/17.
 */

public final class MeasurementContract {
    // If you change the database schema, you must increment the database version.
    /* Also, be sure to update which table creation query is run in MeasurementDbHelper.onCreate,
       and add update the switch statement in MeasurementDbHelper.onUpgrade
     */
    public static final int DATABASE_VERSION       = 7;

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
        public static final String COLUMN_SWSTS        = "swStsPerInch";
        public static final String COLUMN_SWROWS       = "swRowsPerInch";
        public static final String COLUMN_SWSELV       = "swSelvedgeSts";
        public static final String COLUMN_STSAUTOMANUAL = "stsAutoManual";
        private static final String COLUMN_STSODDEVENOLD = "stsOddEven";
        public static final String COLUMN_STSODDEVENBODY = "stsOddEvenBody";
        public static final String COLUMN_STSODDEVENSLEEVE = "stsOddEvenSleeve";
        public static final String COLUMN_NECKTYPE     = "neckType";
        public static final String COLUMN_SHOULDERTYPE = "bodyShoulderType";
        public static final String COLUMN_CROPTYPE = "cropType";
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
        public static final String COLUMN_BODYHIPHEIGHT = "bodyHipHeight";
        public static final String COLUMN_UNITSIMPERIAL = "unitsImperial";

        public static final String SQL_CREATE_PROJECTS = "CREATE TABLE " +
                TABLE_NAME + " (" +
                _ID                                         + " INTEGER PRIMARY KEY"    + COMMA_SEP +
                COLUMN_PROJNAME                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJDETAIL                           + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJTYPE                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJCREATED                          + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_SWSTS                                + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWROWS                               + DOUBLE_TYPE               + COMMA_SEP +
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
                " );";

        public static final String SQL_CREATE_PROJECTS_V2 = "CREATE TABLE " +
                TABLE_NAME + " (" +
                _ID                                         + " INTEGER PRIMARY KEY"    + COMMA_SEP +
                COLUMN_PROJNAME                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJDETAIL                           + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJTYPE                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJCREATED                          + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_SWSTS                                + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWROWS                               + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWSELV                               + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSODDEVENOLD                        + INT_TYPE                  + COMMA_SEP +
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
                " );";

        public static final String SQL_CREATE_PROJECTS_V3 = "CREATE TABLE " +
                TABLE_NAME + " (" +
                _ID                                         + " INTEGER PRIMARY KEY"    + COMMA_SEP +
                COLUMN_PROJNAME                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJDETAIL                           + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJTYPE                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJCREATED                          + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_SWSTS                                + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWROWS                               + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWSELV                               + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSODDEVENOLD                        + INT_TYPE                  + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + TEXT_TYPE                 + COMMA_SEP +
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
                " );";

        public static final String SQL_CREATE_PROJECTS_V4 = "CREATE TABLE " +
                TABLE_NAME + " (" +
                _ID                                         + " INTEGER PRIMARY KEY"    + COMMA_SEP +
                COLUMN_PROJNAME                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJDETAIL                           + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJTYPE                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJCREATED                          + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_SWSTS                                + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWROWS                               + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWSELV                               + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSAUTOMANUAL                        + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSODDEVENBODY                       + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSODDEVENSLEEVE                     + INT_TYPE                  + COMMA_SEP +
                COLUMN_NECKTYPE                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + TEXT_TYPE                 + COMMA_SEP +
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
                " );";

        public static final String SQL_CREATE_PROJECTS_V5 = "CREATE TABLE " +
                TABLE_NAME + " (" +
                _ID                                         + " INTEGER PRIMARY KEY"    + COMMA_SEP +
                COLUMN_PROJNAME                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJDETAIL                           + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJTYPE                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJCREATED                          + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_SWSTS                                + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWROWS                               + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWSELV                               + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSAUTOMANUAL                        + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSODDEVENBODY                       + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSODDEVENSLEEVE                     + INT_TYPE                  + COMMA_SEP +
                COLUMN_NECKTYPE                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + TEXT_TYPE                 + COMMA_SEP +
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
                COLUMN_BODYNECKTOWRIST                      + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYHIPHEIGHT                        + DOUBLE_TYPE +
                " );";

        public static final String SQL_CREATE_PROJECTS_V6 = "CREATE TABLE " +
                TABLE_NAME + " (" +
                _ID                                         + " INTEGER PRIMARY KEY"    + COMMA_SEP +
                COLUMN_PROJNAME                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJDETAIL                           + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJTYPE                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJCREATED                          + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_SWSTS                                + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWROWS                               + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWSELV                               + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSAUTOMANUAL                        + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSODDEVENBODY                       + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSODDEVENSLEEVE                     + INT_TYPE                  + COMMA_SEP +
                COLUMN_NECKTYPE                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_CROPTYPE                             + TEXT_TYPE                 + COMMA_SEP +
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
                COLUMN_BODYNECKTOWRIST                      + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYHIPHEIGHT                        + DOUBLE_TYPE +
                " );";

        public static final String SQL_CREATE_PROJECTS_V7 = "CREATE TABLE " +
                TABLE_NAME + " (" +
                _ID                                         + " INTEGER PRIMARY KEY"    + COMMA_SEP +
                COLUMN_PROJNAME                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJDETAIL                           + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJTYPE                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_PROJCREATED                          + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + BIGINT_TYPE               + COMMA_SEP +
                COLUMN_SWSTS                                + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWROWS                               + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_SWSELV                               + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSAUTOMANUAL                        + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSODDEVENBODY                       + INT_TYPE                  + COMMA_SEP +
                COLUMN_STSODDEVENSLEEVE                     + INT_TYPE                  + COMMA_SEP +
                COLUMN_NECKTYPE                             + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + TEXT_TYPE                 + COMMA_SEP +
                COLUMN_CROPTYPE                             + TEXT_TYPE                 + COMMA_SEP +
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
                COLUMN_BODYNECKTOWRIST                      + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_BODYHIPHEIGHT                        + DOUBLE_TYPE               + COMMA_SEP +
                COLUMN_UNITSIMPERIAL                        + INT_TYPE +
                " );";

        public static final String SQL_DELETE_PROJECTS = "DROP TABLE IF EXISTS " + TABLE_NAME + ";";

        // ########################################################################################
        // This is used when upgrading from v1 to v2 of the database. We added bodyStsCountEven to the Project object.
        // First, rename the table
        public static final String SQL_UPGRADE_V1_TO_V2_1_OF_4 = "ALTER TABLE " + TABLE_NAME + " RENAME TO tempOldProjectsTable;";
        // Then create the new table with the missing column.
        public static final String SQL_UPGRADE_V1_TO_V2_2_OF_4 = SQL_CREATE_PROJECTS_V2;
        // Now populate the new table with the old data.
        public static final String SQL_UPGRADE_V1_TO_V2_3_OF_4 = "INSERT INTO " + TABLE_NAME + " (" +
                COLUMN_PROJNAME                             + COMMA_SEP +
                COLUMN_PROJDETAIL                           + COMMA_SEP +
                COLUMN_PROJTYPE                             + COMMA_SEP +
                COLUMN_PROJCREATED                          + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + COMMA_SEP +
                COLUMN_SWSTS                                + COMMA_SEP +
                COLUMN_SWROWS                               + COMMA_SEP +
                COLUMN_SWSELV                               + COMMA_SEP +
                COLUMN_STSODDEVENOLD                        + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + COMMA_SEP +
                COLUMN_BODYWAIST                            + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + COMMA_SEP +
                COLUMN_BODYHIPS                             + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + ") " +
                "SELECT " +
                COLUMN_PROJNAME                             + COMMA_SEP +
                COLUMN_PROJDETAIL                           + COMMA_SEP +
                COLUMN_PROJTYPE                             + COMMA_SEP +
                COLUMN_PROJCREATED                          + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + COMMA_SEP +
                COLUMN_SWSTS                                + COMMA_SEP +
                COLUMN_SWROWS                               + COMMA_SEP +
                COLUMN_SWSELV                               + COMMA_SEP +
                "0"                                         + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + COMMA_SEP +
                COLUMN_BODYWAIST                            + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + COMMA_SEP +
                COLUMN_BODYHIPS                             + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + " " +
                "FROM tempOldProjectsTable;";
        // Then delete the old (temp) table.
        public static final String SQL_UPGRADE_V1_TO_V2_4_OF_4 = "DROP TABLE IF EXISTS tempOldProjectsTable;";
        // ########################################################################################

        // ########################################################################################
        // This is used when upgrading from v2 to v3 of the database. We added bodyShoulderType to the Project object.
        // First, rename the table
        public static final String SQL_UPGRADE_V2_TO_V3_1_OF_4 = "ALTER TABLE " + TABLE_NAME + " RENAME TO tempOldProjectsTable;";
        // Then create the new table with the missing column.
        public static final String SQL_UPGRADE_V2_TO_V3_2_OF_4 = SQL_CREATE_PROJECTS_V3;
        // Now populate the new table with the old data.
        public static final String SQL_UPGRADE_V2_TO_V3_3_OF_4 = "INSERT INTO " + TABLE_NAME + " (" +
                COLUMN_PROJNAME                             + COMMA_SEP +
                COLUMN_PROJDETAIL                           + COMMA_SEP +
                COLUMN_PROJTYPE                             + COMMA_SEP +
                COLUMN_PROJCREATED                          + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + COMMA_SEP +
                COLUMN_SWSTS                                + COMMA_SEP +
                COLUMN_SWROWS                               + COMMA_SEP +
                COLUMN_SWSELV                               + COMMA_SEP +
                COLUMN_STSODDEVENOLD                        + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + COMMA_SEP +
                COLUMN_BODYWAIST                            + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + COMMA_SEP +
                COLUMN_BODYHIPS                             + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + ") " +
                "SELECT " +
                COLUMN_PROJNAME                             + COMMA_SEP +
                COLUMN_PROJDETAIL                           + COMMA_SEP +
                COLUMN_PROJTYPE                             + COMMA_SEP +
                COLUMN_PROJCREATED                          + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + COMMA_SEP +
                COLUMN_SWSTS                                + COMMA_SEP +
                COLUMN_SWROWS                               + COMMA_SEP +
                COLUMN_SWSELV                               + COMMA_SEP +
                COLUMN_STSODDEVENOLD                        + COMMA_SEP +
                "\"Shaped\""                                + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + COMMA_SEP +
                COLUMN_BODYWAIST                            + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + COMMA_SEP +
                COLUMN_BODYHIPS                             + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + " " +
                "FROM tempOldProjectsTable;";
        // Then delete the old (temp) table.
        public static final String SQL_UPGRADE_V2_TO_V3_4_OF_4 = "DROP TABLE IF EXISTS tempOldProjectsTable;";
        // ########################################################################################

        // ########################################################################################
        // This is used when upgrading from v3 to v4 of the database. We added stsAutoManual, stsOddEvenSleeve,
        // neckType, and renamed stsOddEven to stsOddEvenBody in the Project object.
        // First, rename the table
        public static final String SQL_UPGRADE_V3_TO_V4_1_OF_4 = "ALTER TABLE " + TABLE_NAME + " RENAME TO tempOldProjectsTable;";
        // Then create the new table with the missing column.
        public static final String SQL_UPGRADE_V3_TO_V4_2_OF_4 = SQL_CREATE_PROJECTS_V4;
        // Now populate the new table with the old data.
        public static final String SQL_UPGRADE_V3_TO_V4_3_OF_4 = "INSERT INTO " + TABLE_NAME + " (" +
                COLUMN_PROJNAME                             + COMMA_SEP +
                COLUMN_PROJDETAIL                           + COMMA_SEP +
                COLUMN_PROJTYPE                             + COMMA_SEP +
                COLUMN_PROJCREATED                          + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + COMMA_SEP +
                COLUMN_SWSTS                                + COMMA_SEP +
                COLUMN_SWROWS                               + COMMA_SEP +
                COLUMN_SWSELV                               + COMMA_SEP +
                COLUMN_STSAUTOMANUAL                        + COMMA_SEP +
                COLUMN_STSODDEVENBODY                       + COMMA_SEP +
                COLUMN_STSODDEVENSLEEVE                     + COMMA_SEP +
                COLUMN_NECKTYPE                             + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + COMMA_SEP +
                COLUMN_BODYWAIST                            + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + COMMA_SEP +
                COLUMN_BODYHIPS                             + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + ") " +
                "SELECT " +
                COLUMN_PROJNAME                             + COMMA_SEP +
                COLUMN_PROJDETAIL                           + COMMA_SEP +
                COLUMN_PROJTYPE                             + COMMA_SEP +
                COLUMN_PROJCREATED                          + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + COMMA_SEP +
                COLUMN_SWSTS                                + COMMA_SEP +
                COLUMN_SWROWS                               + COMMA_SEP +
                COLUMN_SWSELV                               + COMMA_SEP +
                "0"                                         + COMMA_SEP +
                COLUMN_STSODDEVENOLD                        + COMMA_SEP +
                "0"                                         + COMMA_SEP +
                "\"Round\""                                 + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + COMMA_SEP +
                COLUMN_BODYWAIST                            + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + COMMA_SEP +
                COLUMN_BODYHIPS                             + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + " " +
                "FROM tempOldProjectsTable;";
        // Then delete the old (temp) table.
        public static final String SQL_UPGRADE_V3_TO_V4_4_OF_4 = "DROP TABLE IF EXISTS tempOldProjectsTable;";
        // ########################################################################################

        // ########################################################################################
        // This is used when upgrading from v4 to v5 of the database. We added the hip height.
        // First, rename the table
        public static final String SQL_UPGRADE_V4_TO_V5_1_OF_4 = "ALTER TABLE " + TABLE_NAME + " RENAME TO tempOldProjectsTable;";
        // Then create the new table with the missing column.
        public static final String SQL_UPGRADE_V4_TO_V5_2_OF_4 = SQL_CREATE_PROJECTS_V5;
        // Now populate the new table with the old data.
        public static final String SQL_UPGRADE_V4_TO_V5_3_OF_4 = "INSERT INTO " + TABLE_NAME + " (" +
                COLUMN_PROJNAME                             + COMMA_SEP +
                COLUMN_PROJDETAIL                           + COMMA_SEP +
                COLUMN_PROJTYPE                             + COMMA_SEP +
                COLUMN_PROJCREATED                          + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + COMMA_SEP +
                COLUMN_SWSTS                                + COMMA_SEP +
                COLUMN_SWROWS                               + COMMA_SEP +
                COLUMN_SWSELV                               + COMMA_SEP +
                COLUMN_STSAUTOMANUAL                        + COMMA_SEP +
                COLUMN_STSODDEVENBODY                       + COMMA_SEP +
                COLUMN_STSODDEVENSLEEVE                     + COMMA_SEP +
                COLUMN_NECKTYPE                             + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + COMMA_SEP +
                COLUMN_BODYWAIST                            + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + COMMA_SEP +
                COLUMN_BODYHIPS                             + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + COMMA_SEP +
                COLUMN_BODYHIPHEIGHT                        + ") " +
                "SELECT " +
                COLUMN_PROJNAME                             + COMMA_SEP +
                COLUMN_PROJDETAIL                           + COMMA_SEP +
                COLUMN_PROJTYPE                             + COMMA_SEP +
                COLUMN_PROJCREATED                          + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + COMMA_SEP +
                COLUMN_SWSTS                                + COMMA_SEP +
                COLUMN_SWROWS                               + COMMA_SEP +
                COLUMN_SWSELV                               + COMMA_SEP +
                COLUMN_STSAUTOMANUAL                        + COMMA_SEP +
                COLUMN_STSODDEVENBODY                       + COMMA_SEP +
                COLUMN_STSODDEVENSLEEVE                     + COMMA_SEP +
                COLUMN_NECKTYPE                             + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + COMMA_SEP +
                COLUMN_BODYWAIST                            + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + COMMA_SEP +
                COLUMN_BODYHIPS                             + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + COMMA_SEP +
                3                                           + " " +
                "FROM tempOldProjectsTable;";
        // Then delete the old (temp) table.
        public static final String SQL_UPGRADE_V4_TO_V5_4_OF_4 = "DROP TABLE IF EXISTS tempOldProjectsTable;";
        // ########################################################################################

        // ########################################################################################
        // This is used when upgrading from v5 to v6 of the database. We added the crop type.
        // First, rename the table
        public static final String SQL_UPGRADE_V5_TO_V6_1_OF_4 = "ALTER TABLE " + TABLE_NAME + " RENAME TO tempOldProjectsTable;";
        // Then create the new table with the missing column.
        public static final String SQL_UPGRADE_V5_TO_V6_2_OF_4 = SQL_CREATE_PROJECTS_V6;
        // Now populate the new table with the old data.
        public static final String SQL_UPGRADE_V5_TO_V6_3_OF_4 = "INSERT INTO " + TABLE_NAME + " (" +
                COLUMN_PROJNAME                             + COMMA_SEP +
                COLUMN_PROJDETAIL                           + COMMA_SEP +
                COLUMN_PROJTYPE                             + COMMA_SEP +
                COLUMN_PROJCREATED                          + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + COMMA_SEP +
                COLUMN_SWSTS                                + COMMA_SEP +
                COLUMN_SWROWS                               + COMMA_SEP +
                COLUMN_SWSELV                               + COMMA_SEP +
                COLUMN_STSAUTOMANUAL                        + COMMA_SEP +
                COLUMN_STSODDEVENBODY                       + COMMA_SEP +
                COLUMN_STSODDEVENSLEEVE                     + COMMA_SEP +
                COLUMN_NECKTYPE                             + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + COMMA_SEP +
                COLUMN_CROPTYPE                             + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + COMMA_SEP +
                COLUMN_BODYWAIST                            + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + COMMA_SEP +
                COLUMN_BODYHIPS                             + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + COMMA_SEP +
                COLUMN_BODYHIPHEIGHT                        + ") " +
                "SELECT " +
                COLUMN_PROJNAME                             + COMMA_SEP +
                COLUMN_PROJDETAIL                           + COMMA_SEP +
                COLUMN_PROJTYPE                             + COMMA_SEP +
                COLUMN_PROJCREATED                          + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + COMMA_SEP +
                COLUMN_SWSTS                                + COMMA_SEP +
                COLUMN_SWROWS                               + COMMA_SEP +
                COLUMN_SWSELV                               + COMMA_SEP +
                COLUMN_STSAUTOMANUAL                        + COMMA_SEP +
                COLUMN_STSODDEVENBODY                       + COMMA_SEP +
                COLUMN_STSODDEVENSLEEVE                     + COMMA_SEP +
                COLUMN_NECKTYPE                             + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + COMMA_SEP +
                "\"Hourglass\""                             + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + COMMA_SEP +
                COLUMN_BODYWAIST                            + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + COMMA_SEP +
                COLUMN_BODYHIPS                             + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + COMMA_SEP +
                COLUMN_BODYHIPHEIGHT                        + " " +
                "FROM tempOldProjectsTable;";
        // Then delete the old (temp) table.
        public static final String SQL_UPGRADE_V5_TO_V6_4_OF_4 = "DROP TABLE IF EXISTS tempOldProjectsTable;";
        // ########################################################################################

        // ########################################################################################
        // This is used when upgrading from v5 to v6 of the database. We added the crop type.
        // First, rename the table
        public static final String SQL_UPGRADE_V6_TO_V7_1_OF_4 = "ALTER TABLE " + TABLE_NAME + " RENAME TO tempOldProjectsTable;";
        // Then create the new table with the missing column.
        public static final String SQL_UPGRADE_V6_TO_V7_2_OF_4 = SQL_CREATE_PROJECTS_V7;
        // Now populate the new table with the old data.
        public static final String SQL_UPGRADE_V6_TO_V7_3_OF_4 = "INSERT INTO " + TABLE_NAME + " (" +
                COLUMN_PROJNAME                             + COMMA_SEP +
                COLUMN_PROJDETAIL                           + COMMA_SEP +
                COLUMN_PROJTYPE                             + COMMA_SEP +
                COLUMN_PROJCREATED                          + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + COMMA_SEP +
                COLUMN_SWSTS                                + COMMA_SEP +
                COLUMN_SWROWS                               + COMMA_SEP +
                COLUMN_SWSELV                               + COMMA_SEP +
                COLUMN_STSAUTOMANUAL                        + COMMA_SEP +
                COLUMN_STSODDEVENBODY                       + COMMA_SEP +
                COLUMN_STSODDEVENSLEEVE                     + COMMA_SEP +
                COLUMN_NECKTYPE                             + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + COMMA_SEP +
                COLUMN_CROPTYPE                             + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + COMMA_SEP +
                COLUMN_BODYWAIST                            + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + COMMA_SEP +
                COLUMN_BODYHIPS                             + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + COMMA_SEP +
                COLUMN_BODYHIPHEIGHT                        + COMMA_SEP +
                COLUMN_UNITSIMPERIAL                        + ") " +
                "SELECT " +
                COLUMN_PROJNAME                             + COMMA_SEP +
                COLUMN_PROJDETAIL                           + COMMA_SEP +
                COLUMN_PROJTYPE                             + COMMA_SEP +
                COLUMN_PROJCREATED                          + COMMA_SEP +
                COLUMN_PROJMODIFIED                         + COMMA_SEP +
                COLUMN_SWSTS                                + COMMA_SEP +
                COLUMN_SWROWS                               + COMMA_SEP +
                COLUMN_SWSELV                               + COMMA_SEP +
                COLUMN_STSAUTOMANUAL                        + COMMA_SEP +
                COLUMN_STSODDEVENBODY                       + COMMA_SEP +
                COLUMN_STSODDEVENSLEEVE                     + COMMA_SEP +
                COLUMN_NECKTYPE                             + COMMA_SEP +
                COLUMN_SHOULDERTYPE                         + COMMA_SEP +
                COLUMN_CROPTYPE                             + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTH                    + COMMA_SEP +
                COLUMN_BODYSHOULDERWIDTHEASE                + COMMA_SEP +
                COLUMN_BODYCHESTBUST                        + COMMA_SEP +
                COLUMN_BODYCHESTBUSTEASE                    + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTH                     + COMMA_SEP +
                COLUMN_BODYARMHOLEDEPTHEASE                 + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTH                      + COMMA_SEP +
                COLUMN_BODYRAGLANDEPTHEASE                  + COMMA_SEP +
                COLUMN_BODYWAIST                            + COMMA_SEP +
                COLUMN_BODYWAISTEASE                        + COMMA_SEP +
                COLUMN_BODYHIPS                             + COMMA_SEP +
                COLUMN_BODYHIPSEASE                         + COMMA_SEP +
                COLUMN_BODYNECKWIDTH                        + COMMA_SEP +
                COLUMN_BODYNECKWIDTHEASE                    + COMMA_SEP +
                COLUMN_BODYNECKDEPTH                        + COMMA_SEP +
                COLUMN_BODYNECKDEPTHEASE                    + COMMA_SEP +
                COLUMN_BODYLENATBACK                        + COMMA_SEP +
                COLUMN_BODYLENATBACKEASE                    + COMMA_SEP +
                COLUMN_BODYLENATFRONT                       + COMMA_SEP +
                COLUMN_BODYLENATFRONTEASE                   + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGE       + COMMA_SEP +
                COLUMN_BODYLENARMHOLETOLOWERFRONTEDGEEASE   + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTH                     + COMMA_SEP +
                COLUMN_BODYSLEEVELENGTHEASE                 + COMMA_SEP +
                COLUMN_BODYUPPERARM                         + COMMA_SEP +
                COLUMN_BODYUPPERARMEASE                     + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOM                      + COMMA_SEP +
                COLUMN_BODYWRISTBOTTOMEASE                  + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARM               + COMMA_SEP +
                COLUMN_BODYLENWAISTTOUNDERARMEASE           + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAIST               + COMMA_SEP +
                COLUMN_BODYLENSHOULDERTOWAISTEASE           + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIP                    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOHIPEASE                + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENT    + COMMA_SEP +
                COLUMN_BODYLENWAISTTOBOTTOMEDGEOFGARMENTEASE+ COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENT           + COMMA_SEP +
                COLUMN_BODYCIRCUMFERENCEOFGARMENTEASE       + COMMA_SEP +
                COLUMN_BODYNECKTOWRIST                      + COMMA_SEP +
                COLUMN_BODYHIPHEIGHT                        + COMMA_SEP +
                1                                           + " " +
                "FROM tempOldProjectsTable;";
        // Then delete the old (temp) table.
        public static final String SQL_UPGRADE_V6_TO_V7_4_OF_4 = "DROP TABLE IF EXISTS tempOldProjectsTable;";
        // ########################################################################################
    }
}
