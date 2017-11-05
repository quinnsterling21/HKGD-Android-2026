package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.v4.widget.NestedScrollView;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.shirleypaden.android.handknitgarmentdesign.database.ProjectsDataSource;
import com.shirleypaden.android.handknitgarmentdesign.domains.BodyMeasurement;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;
import com.shirleypaden.android.handknitgarmentdesign.domains.Swatch;

public class BodyMeasurementActivity extends AppCompatActivity {
    private static ApplicationSingleton app;
    private ProjectsDataSource projectsDataSource;
    Long projId;
    private BodyMeasurement bodyMeasurement;
    private Swatch swatch;
    private GridLayout gridLayout;
    private EditText etShoulderWidth;
    private EditText etShoulderWidthEase;
    private EditText etChestBust;
    private EditText etChestBustEase;
    private EditText etArmholeDepth;
    private EditText etArmholeDepthEase;
    private EditText etRaglanDepth;
    private EditText etRaglanDepthEase;
    private EditText etWaist;
    private EditText etWaistEase;
    private EditText etHips;
    private EditText etHipsEase;
    private EditText etNeckWidth;
    private EditText etNeckWidthEase;
    private EditText etNeckDepth;
    private EditText etNeckDepthEase;
    private EditText etLenAtBack;
    private EditText etLenAtBackEase;
    private EditText etLenAtFront;
    private EditText etLenAtFrontEase;
    private EditText etLenArmholeToLowerFrontEdge;
    private EditText etLenArmholeToLowerFrontEdgeEase;
    private EditText etSleeveLength;
    private EditText etSleeveLengthEase;
    private EditText etUpperArm;
    private EditText etUpperArmEase;
    private EditText etWristBottom;
    private EditText etWristBottomEase;
    private EditText etLenWaistToUnderarm;
    private EditText etLenWaistToUnderarmEase;
    private EditText etLenShoulderToWaist;
    private EditText etLenShoulderToWaistEase;
    private EditText etLenWaistToHip;
    private EditText etLenWaistToHipEase;
    private EditText etLenWaistToBottomEdgeOfGarment;
    private EditText etLenWaistToBottomEdgeOfGarmentEase;
    private EditText etCircumferenceOfGarment;
    private EditText etCircumferenceOfGarmentEase;
    private EditText etNeckToWrist;
    private NestedScrollView nestedScrollViewTab;
    private LinearLayout descTab;
    private LinearLayout imageTab;

    // TODO - need to add swatch measurements here and make sure they are >0

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_body_measurement);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_activity_body_measurement);
        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        //gridLayout = (GridLayout) findViewById(R.id.measurements_grid);

        // Grab all of the bottom nav pieces
        BottomNavigationView bottomNav = (BottomNavigationView) findViewById(R.id.bottom_nav);
        nestedScrollViewTab = (NestedScrollView) findViewById(R.id.body_meas_nsv);
        descTab = (LinearLayout) findViewById(R.id.body_meas_desc_tab);
        imageTab = (LinearLayout) findViewById(R.id.body_meas_image_tab);

        // Set the listener on the bottom nav
        bottomNav.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);


        //BodyMeasurement m = new BodyMeasurement();
        //m.initializeVarsForTesting();

        Intent intent = getIntent();
        boolean newProject = intent.getBooleanExtra("newProject", true);
        projId = intent.getLongExtra("projId", -1);

        Toast.makeText(this, "New project: " + newProject + " | projId: " + projId,
                Toast.LENGTH_SHORT).show();

        // TODO - need to add mechanism to require certain fields to be filled with valid values based on project type chosen
        // TODO - need to add mechanism that validates (no zeros, no negative numbers) measurements

        // Get database
        app = ApplicationSingleton.getInstance();
        projectsDataSource = app.getProjectDataSource();

        grabEditTexts();
        if (newProject) {
            if (projId <= 0) {
                // TODO - this creates a Project in the database, but we do not have a Swatch or BodyMeasurement.  How do we prevent this from being a problem in a crash?
                Project newProj = projectsDataSource.createProject("New Project", "Description", "Classic");
                projId = newProj.getProjId();
            }
            bodyMeasurement = projectsDataSource.createBodyMeasurement(projId, 0d, 0d, 0d,
                    0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d,
                    0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d,
                    0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d);
            swatch = projectsDataSource.createSwatch(0, 0, 0, projId);
        } else if (!newProject && projId > 0) {
            bodyMeasurement = projectsDataSource.getProjectBodyMeasurement(projId);
            swatch = projectsDataSource.getProjectSwatch(projId);
        }
        setEditTexts(bodyMeasurement);

    }

    public void onClickSaveBtn(View v) {
        // TODO - we should also update swatch and project name here
        updateBodyMeasurementToDatabase();
        //gotoResultImagesActivity(bodyMeasurement, swatch);
        gotoImageSelectActivity(bodyMeasurement, swatch);
    }

    private void grabEditTexts() {
        etShoulderWidth = (EditText) findViewById(R.id.ShoulderWidth);
        etShoulderWidthEase = (EditText) findViewById(R.id.ShoulderWidthEase);
        etChestBust = (EditText) findViewById(R.id.ChestBust);
        etChestBustEase = (EditText) findViewById(R.id.ChestBustEase);
        etArmholeDepth = (EditText) findViewById(R.id.ArmholeDepth);
        etArmholeDepthEase = (EditText) findViewById(R.id.ArmholeDepthEase);
        etRaglanDepth = (EditText) findViewById(R.id.RaglanDepth);
        etRaglanDepthEase = (EditText) findViewById(R.id.RaglanDepthEase);
        etWaist = (EditText) findViewById(R.id.Waist);
        etWaistEase = (EditText) findViewById(R.id.WaistEase);
        etHips = (EditText) findViewById(R.id.Hips);
        etHipsEase = (EditText) findViewById(R.id.HipsEase);
        etNeckWidth = (EditText) findViewById(R.id.NeckWidth);
        etNeckWidthEase = (EditText) findViewById(R.id.NeckWidthEase);
        etNeckDepth = (EditText) findViewById(R.id.NeckDepth);
        etNeckDepthEase = (EditText) findViewById(R.id.NeckDepthEase);
        etLenAtBack = (EditText) findViewById(R.id.LenAtBack);
        etLenAtBackEase = (EditText) findViewById(R.id.LenAtBackEase);
        etLenAtFront = (EditText) findViewById(R.id.LenAtFront);
        etLenAtFrontEase = (EditText) findViewById(R.id.LenAtFrontEase);
        etLenArmholeToLowerFrontEdge = (EditText) findViewById(R.id.LenArmholeToLowerFrontEdge);
        etLenArmholeToLowerFrontEdgeEase = (EditText) findViewById(R.id.LenArmholeToLowerFrontEdgeEase);
        etSleeveLength = (EditText) findViewById(R.id.SleeveLength);
        etSleeveLengthEase = (EditText) findViewById(R.id.SleeveLengthEase);
        etUpperArm = (EditText) findViewById(R.id.UpperArm);
        etUpperArmEase = (EditText) findViewById(R.id.UpperArmEase);
        etWristBottom = (EditText) findViewById(R.id.WristBottom);
        etWristBottomEase = (EditText) findViewById(R.id.WristBottomEase);
        etLenWaistToUnderarm = (EditText) findViewById(R.id.LenWaistToUnderarm);
        etLenWaistToUnderarmEase = (EditText) findViewById(R.id.LenWaistToUnderarmEase);
        etLenShoulderToWaist = (EditText) findViewById(R.id.LenShoulderToWaist);
        etLenShoulderToWaistEase = (EditText) findViewById(R.id.LenShoulderToWaistEase);
        etLenWaistToHip = (EditText) findViewById(R.id.LenWaistToHip);
        etLenWaistToHipEase = (EditText) findViewById(R.id.LenWaistToHipEase);
        etLenWaistToBottomEdgeOfGarment = (EditText) findViewById(R.id.LenWaistToBottomEdgeOfGarment);
        etLenWaistToBottomEdgeOfGarmentEase = (EditText) findViewById(R.id.LenWaistToBottomEdgeOfGarmentEase);
        etCircumferenceOfGarment = (EditText) findViewById(R.id.CircumferenceOfGarment);
        etCircumferenceOfGarmentEase = (EditText) findViewById(R.id.CircumferenceOfGarmentEase);
        etNeckToWrist = (EditText) findViewById(R.id.NeckToWrist);
    }

    private void setEditTexts(BodyMeasurement bodyMeasurement) {
        etShoulderWidth.setText(Double.toString(bodyMeasurement.getBodyShoulderWidth()));
        etShoulderWidthEase.setText(Double.toString(bodyMeasurement.getBodyShoulderWidthEase()));
        etChestBust.setText(Double.toString(bodyMeasurement.getBodyChestBust()));
        etChestBustEase.setText(Double.toString(bodyMeasurement.getBodyChestBustEase()));
        etArmholeDepth.setText(Double.toString(bodyMeasurement.getBodyArmholeDepth()));
        etArmholeDepthEase.setText(Double.toString(bodyMeasurement.getBodyArmholeDepthEase()));
        etRaglanDepth.setText(Double.toString(bodyMeasurement.getBodyRaglanDepth()));
        etRaglanDepthEase.setText(Double.toString(bodyMeasurement.getBodyRaglanDepthEase()));
        etWaist.setText(Double.toString(bodyMeasurement.getBodyWaist()));
        etWaistEase.setText(Double.toString(bodyMeasurement.getBodyWaistEase()));
        etHips.setText(Double.toString(bodyMeasurement.getBodyHips()));
        etHipsEase.setText(Double.toString(bodyMeasurement.getBodyHipsEase()));
        etNeckWidth.setText(Double.toString(bodyMeasurement.getBodyNeckWidth()));
        etNeckWidthEase.setText(Double.toString(bodyMeasurement.getBodyNeckWidthEase()));
        etNeckDepth.setText(Double.toString(bodyMeasurement.getBodyNeckDepth()));
        etNeckDepthEase.setText(Double.toString(bodyMeasurement.getBodyNeckDepthEase()));
        etLenAtBack.setText(Double.toString(bodyMeasurement.getBodyLenAtBack()));
        etLenAtBackEase.setText(Double.toString(bodyMeasurement.getBodyLenAtBackEase()));
        etLenAtFront.setText(Double.toString(bodyMeasurement.getBodyLenAtFront()));
        etLenAtFrontEase.setText(Double.toString(bodyMeasurement.getBodyLenAtFrontEase()));
        etLenArmholeToLowerFrontEdge.setText(Double.toString(bodyMeasurement.getBodyLenArmholeToLowerFrontEdge()));
        etLenArmholeToLowerFrontEdgeEase.setText(Double.toString(bodyMeasurement.getBodyLenArmholeToLowerFrontEdgeEase()));
        etSleeveLength.setText(Double.toString(bodyMeasurement.getBodySleeveLength()));
        etSleeveLengthEase.setText(Double.toString(bodyMeasurement.getBodySleeveLengthEase()));
        etUpperArm.setText(Double.toString(bodyMeasurement.getBodyUpperArm()));
        etUpperArmEase.setText(Double.toString(bodyMeasurement.getBodyUpperArmEase()));
        etWristBottom.setText(Double.toString(bodyMeasurement.getBodyWristBottom()));
        etWristBottomEase.setText(Double.toString(bodyMeasurement.getBodyWristBottomEase()));
        etLenWaistToUnderarm.setText(Double.toString(bodyMeasurement.getBodyLenWaistToUnderarm()));
        etLenWaistToUnderarmEase.setText(Double.toString(bodyMeasurement.getBodyLenWaistToUnderarmEase()));
        etLenShoulderToWaist.setText(Double.toString(bodyMeasurement.getBodyLenShoulderToWaist()));
        etLenShoulderToWaistEase.setText(Double.toString(bodyMeasurement.getBodyLenShoulderToWaistEase()));
        etLenWaistToHip.setText(Double.toString(bodyMeasurement.getBodyLenWaistToHip()));
        etLenWaistToHipEase.setText(Double.toString(bodyMeasurement.getBodyLenWaistToHipEase()));
        etLenWaistToBottomEdgeOfGarment.setText(Double.toString(bodyMeasurement.getBodyLenWaistToBottomEdgeOfGarment()));
        etLenWaistToBottomEdgeOfGarmentEase.setText(Double.toString(bodyMeasurement.getBodyLenWaistToBottomEdgeOfGarmentEase()));
        etCircumferenceOfGarment.setText(Double.toString(bodyMeasurement.getBodyCircumferenceOfGarment()));
        etCircumferenceOfGarmentEase.setText(Double.toString(bodyMeasurement.getBodyCircumferenceOfGarmentEase()));
        etNeckToWrist.setText(Double.toString(bodyMeasurement.getBodyNeckToWrist()));
    }

    private boolean updateBodyMeasurementToDatabase() {
        // TODO - save measurements to the database here, probably when the user clicks a button
        // TODO - move db queries to asynctask
        bodyMeasurement = projectsDataSource.updateBodyMeasurement(projId,
                Double.parseDouble(etShoulderWidth.getText().toString()),
                Double.parseDouble(etShoulderWidthEase.getText().toString()),
                Double.parseDouble(etChestBust.getText().toString()),
                Double.parseDouble(etChestBustEase.getText().toString()),
                Double.parseDouble(etArmholeDepth.getText().toString()),
                Double.parseDouble(etArmholeDepthEase.getText().toString()),
                Double.parseDouble(etRaglanDepth.getText().toString()),
                Double.parseDouble(etRaglanDepthEase.getText().toString()),
                Double.parseDouble(etWaist.getText().toString()),
                Double.parseDouble(etWaistEase.getText().toString()),
                Double.parseDouble(etHips.getText().toString()),
                Double.parseDouble(etHipsEase.getText().toString()),
                Double.parseDouble(etNeckWidth.getText().toString()),
                Double.parseDouble(etNeckWidthEase.getText().toString()),
                Double.parseDouble(etNeckDepth.getText().toString()),
                Double.parseDouble(etNeckDepthEase.getText().toString()),
                Double.parseDouble(etLenAtBack.getText().toString()),
                Double.parseDouble(etLenAtBackEase.getText().toString()),
                Double.parseDouble(etLenAtFront.getText().toString()),
                Double.parseDouble(etLenAtFrontEase.getText().toString()),
                Double.parseDouble(etLenArmholeToLowerFrontEdge.getText().toString()),
                Double.parseDouble(etLenArmholeToLowerFrontEdgeEase.getText().toString()),
                Double.parseDouble(etSleeveLength.getText().toString()),
                Double.parseDouble(etSleeveLengthEase.getText().toString()),
                Double.parseDouble(etUpperArm.getText().toString()),
                Double.parseDouble(etUpperArmEase.getText().toString()),
                Double.parseDouble(etWristBottom.getText().toString()),
                Double.parseDouble(etWristBottomEase.getText().toString()),
                Double.parseDouble(etLenWaistToUnderarm.getText().toString()),
                Double.parseDouble(etLenWaistToUnderarmEase.getText().toString()),
                Double.parseDouble(etLenShoulderToWaist.getText().toString()),
                Double.parseDouble(etLenShoulderToWaistEase.getText().toString()),
                Double.parseDouble(etLenWaistToHip.getText().toString()),
                Double.parseDouble(etLenWaistToHipEase.getText().toString()),
                Double.parseDouble(etLenWaistToBottomEdgeOfGarment.getText().toString()),
                Double.parseDouble(etLenWaistToBottomEdgeOfGarmentEase.getText().toString()),
                Double.parseDouble(etCircumferenceOfGarment.getText().toString()),
                Double.parseDouble(etCircumferenceOfGarmentEase.getText().toString()),
                Double.parseDouble(etNeckToWrist.getText().toString())
                );
        return true;
    }

    private void gotoImageSelectActivity(BodyMeasurement bodyMeasurement, Swatch swatch) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelable("BODYMEASUREMENT", bodyMeasurement);
        bundle.putParcelable("SWATCH", swatch);
        intent.putExtras(bundle);
        intent.setClass(this, ImageSelectActivity.class);
        startActivity(intent);
    }

    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            switch (item.getItemId()) {
                case R.id.navigation_measurements:
                    descTab.setVisibility(View.GONE);
                    imageTab.setVisibility(View.GONE);
                    nestedScrollViewTab.setVisibility(View.VISIBLE);
                    return true;
                case R.id.navigation_image:
                    descTab.setVisibility(View.GONE);
                    imageTab.setVisibility(View.VISIBLE);
                    nestedScrollViewTab.setVisibility(View.GONE);
                    return true;
                case R.id.navigation_descriptions:
                    descTab.setVisibility(View.VISIBLE);
                    imageTab.setVisibility(View.GONE);
                    nestedScrollViewTab.setVisibility(View.GONE);
                    return true;
            }
            return false;
        }

    };

    /*private void updateMeasGridLayout(GridLayout gridLayout, boolean fill_it) {
        //TableLayout table = new TableLayout(this);
        //TableLayout table = (TableLayout) findViewById(R.id.result_table);

        if (fill_it) {

            table.setStretchAllColumns(true);
            table.setShrinkAllColumns(true);

            TableRow rowTitle = new TableRow(this);
            rowTitle.setGravity(Gravity.CENTER_HORIZONTAL);

            TableRow rowDayLabels = new TableRow(this);
            TableRow rowHighs = new TableRow(this);
            TableRow rowLows = new TableRow(this);
            TableRow rowConditions = new TableRow(this);
            rowConditions.setGravity(Gravity.CENTER);

            TextView empty = new TextView(this);

            // title column/row
            TextView title = new TextView(this);
            title.setText("Java Weather Table");

            title.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 18);
            title.setGravity(Gravity.CENTER);
            title.setTypeface(Typeface.SERIF, Typeface.BOLD);

            TableRow.LayoutParams params = new TableRow.LayoutParams();
            params.span = 6;

            rowTitle.addView(title, params);

            // labels column
            TextView highsLabel = new TextView(this);
            highsLabel.setText("Day High");
            highsLabel.setTypeface(Typeface.DEFAULT_BOLD);

            TextView lowsLabel = new TextView(this);
            lowsLabel.setText("Day Low");
            lowsLabel.setTypeface(Typeface.DEFAULT_BOLD);

            TextView conditionsLabel = new TextView(this);
            conditionsLabel.setText("Conditions");
            conditionsLabel.setTypeface(Typeface.DEFAULT_BOLD);

            rowDayLabels.addView(empty);
            rowHighs.addView(highsLabel);
            rowLows.addView(lowsLabel);
            rowConditions.addView(conditionsLabel);

            // day 1 column
            TextView day1Label = new TextView(this);
            day1Label.setText("Feb 7");
            day1Label.setTypeface(Typeface.SERIF, Typeface.BOLD);

            TextView day1High = new TextView(this);
            day1High.setText("28°F");
            day1High.setGravity(Gravity.CENTER_HORIZONTAL);

            TextView day1Low = new TextView(this);
            day1Low.setText("15°F");
            day1Low.setGravity(Gravity.CENTER_HORIZONTAL);

            ImageView day1Conditions = new ImageView(this);
            //day1Conditions.setImageResource(R.drawable.hot);

            rowDayLabels.addView(day1Label);
            rowHighs.addView(day1High);
            rowLows.addView(day1Low);
            rowConditions.addView(day1Conditions);

            // day2 column
            TextView day2Label = new TextView(this);
            day2Label.setText("Feb 8");
            day2Label.setTypeface(Typeface.SERIF, Typeface.BOLD);

            TextView day2High = new TextView(this);
            day2High.setText("26°F");
            day2High.setGravity(Gravity.CENTER_HORIZONTAL);

            TextView day2Low = new TextView(this);
            day2Low.setText("14°F");
            day2Low.setGravity(Gravity.CENTER_HORIZONTAL);

            ImageView day2Conditions = new ImageView(this);
            //day2Conditions.setImageResource(R.drawable.pt_cloud);

            rowDayLabels.addView(day2Label);
            rowHighs.addView(day2High);
            rowLows.addView(day2Low);
            rowConditions.addView(day2Conditions);

            // day3 column
            TextView day3Label = new TextView(this);
            day3Label.setText("Feb 9");
            day3Label.setTypeface(Typeface.SERIF, Typeface.BOLD);

            TextView day3High = new TextView(this);
            day3High.setText("23°F");
            day3High.setGravity(Gravity.CENTER_HORIZONTAL);

            TextView day3Low = new TextView(this);
            day3Low.setText("3°F");
            day3Low.setGravity(Gravity.CENTER_HORIZONTAL);

            ImageView day3Conditions = new ImageView(this);
            //day3Conditions.setImageResource(R.drawable.snow);

            rowDayLabels.addView(day3Label);
            rowHighs.addView(day3High);
            rowLows.addView(day3Low);
            rowConditions.addView(day3Conditions);

            // day4 column
            TextView day4Label = new TextView(this);
            day4Label.setText("Feb 10");
            day4Label.setTypeface(Typeface.SERIF, Typeface.BOLD);

            TextView day4High = new TextView(this);
            day4High.setText("17°F");
            day4High.setGravity(Gravity.CENTER_HORIZONTAL);

            TextView day4Low = new TextView(this);
            day4Low.setText("5°F");
            day4Low.setGravity(Gravity.CENTER_HORIZONTAL);

            ImageView day4Conditions = new ImageView(this);
            //day4Conditions.setImageResource(R.drawable.lt_snow);

            rowDayLabels.addView(day4Label);
            rowHighs.addView(day4High);
            rowLows.addView(day4Low);
            rowConditions.addView(day4Conditions);

            // day5 column
            TextView day5Label = new TextView(this);
            day5Label.setText("Feb 11");
            day5Label.setTypeface(Typeface.SERIF, Typeface.BOLD);

            TextView day5High = new TextView(this);
            day5High.setText("19°F");
            day5High.setGravity(Gravity.CENTER_HORIZONTAL);

            TextView day5Low = new TextView(this);
            day5Low.setText("6°F");
            day5Low.setGravity(Gravity.CENTER_HORIZONTAL);

            ImageView day5Conditions = new ImageView(this);
            //day5Conditions.setImageResource(R.drawable.pt_sun);

            rowDayLabels.addView(day5Label);
            rowHighs.addView(day5High);
            rowLows.addView(day5Low);
            rowConditions.addView(day5Conditions);

            table.addView(rowTitle);
            table.addView(rowDayLabels);
            table.addView(rowHighs);
            table.addView(rowLows);
            table.addView(rowConditions);

            //setContentView(table);
        } else {
            table.removeAllViews();
        }*/
}
