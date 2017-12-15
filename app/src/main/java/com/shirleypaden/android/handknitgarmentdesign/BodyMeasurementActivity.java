package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.v4.app.NavUtils;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;

import com.shirleypaden.android.handknitgarmentdesign.database.ProjectsDataSource;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;

public class BodyMeasurementActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {
    private static ApplicationSingleton app;
    private ProjectsDataSource projectsDataSource;
    Long projId;
    private Project project;
    private ArrayAdapter<CharSequence> adapter;
    private Spinner spinner;
    private String projName;
    private String projDesc;
    private String projType;
    private EditText etProjTitle;
    private EditText etProjDesc;
    private EditText etSwStsPerInch;
    private EditText etSwRowsPerInch;
    private EditText etSWSelvedgeSts;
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
    private LinearLayout measTab;
    private ScrollView descTab;
    private LinearLayout imageTab;

    // TODO - need to add swatch measurements here and make sure they are >0

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_body_measurement);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_activity_body_measurement);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Measurements");
        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        grabSpinner();

        // Grab all of the bottom nav pieces
        BottomNavigationView bottomNav = (BottomNavigationView) findViewById(R.id.bottom_nav);
        measTab = (LinearLayout) findViewById(R.id.body_meas_meas_tab);
        descTab = (ScrollView) findViewById(R.id.body_meas_desc_tab);
        imageTab = (LinearLayout) findViewById(R.id.body_meas_image_tab);

        // Set the listener on the bottom nav
        bottomNav.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);

        Intent intent = getIntent();
        boolean newProject = intent.getBooleanExtra("newProject", true);
        projId = intent.getLongExtra("projId", -1);

        //Toast.makeText(this, "New project: " + newProject + " | projId: " + projId,
        //        Toast.LENGTH_SHORT).show();

        // TODO - need to add mechanism to require certain fields to be filled with valid values based on project type chosen
        // TODO - need to add mechanism that validates (no zeros, no negative numbers) measurements

        // Get database
        app = ApplicationSingleton.getInstance();
        projectsDataSource = app.getProjectDataSource();

        grabEditTexts();
        if (newProject) {
            project = projectsDataSource.createProject("New Project", "Description", "Classic",
                    0d, 0d, 0, 0d, 0d, 0d,
                    0d, 0d, 0d, 0d, 0d,
                    0d, 0d, 0d, 0d, 0d, 0d,
                    0d, 0d, 0d, 0d, 0d,
                    0d, 0d, 0d,
                    0d, 0d, 0d, 0d, 0d,
                    0d, 0d, 0d, 0d,
                    0d, 0d, 0d,
                    0d, 0d, 0d,
                    0d, 0d);
            projId = project.getProjId();
        } else if (projId > 0) {
            project = projectsDataSource.getProject(projId);
        }
        projName = project.getProjName();
        projDesc = project.getProjDetail();

        setEditTexts(project);
        setSpinnerSelection(project);
    }

    private void setSpinnerSelection(Project project) {
        if (spinner != null && adapter != null && project != null) {
            projType = project.getProjType();
            spinner.setSelection(adapter.getPosition(projType));
        }
    }

    private void grabSpinner() {
        // Get the design type spinner from the xml
        spinner = (Spinner) findViewById(R.id.type_spinner);
        // Create an ArrayAdapter using the string array and a default spinner layout
        adapter = ArrayAdapter.createFromResource(this,
                R.array.design_types_array, android.R.layout.simple_spinner_item);
        // Specify the layout to use when the list of choices appears
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // Add the listener to the spinner
        spinner.setOnItemSelectedListener(this);
        // Set the spinners adapter to the previously created one
        spinner.setAdapter(adapter);
    }

    public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
        // An item in the spinner was selected. Retrieve the selected item using
        // parent.getItemAtPosition(pos)
        Log.i("Spinner", "position " + parent.getItemAtPosition(pos));
        projType = parent.getItemAtPosition(pos).toString();
    }

    public void onNothingSelected(AdapterView<?> parent) {
        // Another interface callback for the spinner
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_body_measurement, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            // Respond to the action bar's Up/Home button
            case android.R.id.home:
                NavUtils.navigateUpFromSameTask(this);
                return true;
            case R.id.action_save_bm:
                View ll_view = findViewById(R.id.body_meas_meas_tab);
                onClickSaveBtn(ll_view);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public void onClickSaveBtn(View v) {
        // TODO - we should also update swatch and project name here
        if(updateProjectToDatabase()) {
            gotoImageSelectActivity(project);
        }
    }

    private void grabEditTexts() {
        etProjTitle = (EditText) findViewById(R.id.et_proj_title);
        etProjDesc = (EditText) findViewById(R.id.et_proj_desc);
        etSwStsPerInch = (EditText) findViewById(R.id.et_sw_sts_per_inch);
        etSwRowsPerInch = (EditText) findViewById(R.id.et_sw_rows_per_inch);
        etSWSelvedgeSts = (EditText) findViewById(R.id.et_sw_selvedge_sts);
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

    private void setEditTexts(Project project) {
        etProjTitle.setText(project.getProjName());
        etProjDesc.setText(project.getProjDetail());
        etSwStsPerInch.setText(Double.toString(project.getSwStsPerInch()));
        etSwRowsPerInch.setText(Double.toString(project.getSwRowsPerInch()));
        etSWSelvedgeSts.setText(Integer.toString(project.getSwSelvedgeSts()));
        etShoulderWidth.setText(Double.toString(project.getBodyShoulderWidth()));
        etShoulderWidthEase.setText(Double.toString(project.getBodyShoulderWidthEase()));
        etChestBust.setText(Double.toString(project.getBodyChestBust()));
        etChestBustEase.setText(Double.toString(project.getBodyChestBustEase()));
        etArmholeDepth.setText(Double.toString(project.getBodyArmholeDepth()));
        etArmholeDepthEase.setText(Double.toString(project.getBodyArmholeDepthEase()));
        etRaglanDepth.setText(Double.toString(project.getBodyRaglanDepth()));
        etRaglanDepthEase.setText(Double.toString(project.getBodyRaglanDepthEase()));
        etWaist.setText(Double.toString(project.getBodyWaist()));
        etWaistEase.setText(Double.toString(project.getBodyWaistEase()));
        etHips.setText(Double.toString(project.getBodyHips()));
        etHipsEase.setText(Double.toString(project.getBodyHipsEase()));
        etNeckWidth.setText(Double.toString(project.getBodyNeckWidth()));
        etNeckWidthEase.setText(Double.toString(project.getBodyNeckWidthEase()));
        etNeckDepth.setText(Double.toString(project.getBodyNeckDepth()));
        etNeckDepthEase.setText(Double.toString(project.getBodyNeckDepthEase()));
        etLenAtBack.setText(Double.toString(project.getBodyLenAtBack()));
        etLenAtBackEase.setText(Double.toString(project.getBodyLenAtBackEase()));
        etLenAtFront.setText(Double.toString(project.getBodyLenAtFront()));
        etLenAtFrontEase.setText(Double.toString(project.getBodyLenAtFrontEase()));
        etLenArmholeToLowerFrontEdge.setText(Double.toString(project.getBodyLenArmholeToLowerFrontEdge()));
        etLenArmholeToLowerFrontEdgeEase.setText(Double.toString(project.getBodyLenArmholeToLowerFrontEdgeEase()));
        etSleeveLength.setText(Double.toString(project.getBodySleeveLength()));
        etSleeveLengthEase.setText(Double.toString(project.getBodySleeveLengthEase()));
        etUpperArm.setText(Double.toString(project.getBodyUpperArm()));
        etUpperArmEase.setText(Double.toString(project.getBodyUpperArmEase()));
        etWristBottom.setText(Double.toString(project.getBodyWristBottom()));
        etWristBottomEase.setText(Double.toString(project.getBodyWristBottomEase()));
        etLenWaistToUnderarm.setText(Double.toString(project.getBodyLenWaistToUnderarm()));
        etLenWaistToUnderarmEase.setText(Double.toString(project.getBodyLenWaistToUnderarmEase()));
        etLenShoulderToWaist.setText(Double.toString(project.getBodyLenShoulderToWaist()));
        etLenShoulderToWaistEase.setText(Double.toString(project.getBodyLenShoulderToWaistEase()));
        etLenWaistToHip.setText(Double.toString(project.getBodyLenWaistToHip()));
        etLenWaistToHipEase.setText(Double.toString(project.getBodyLenWaistToHipEase()));
        etLenWaistToBottomEdgeOfGarment.setText(Double.toString(project.getBodyLenWaistToBottomEdgeOfGarment()));
        etLenWaistToBottomEdgeOfGarmentEase.setText(Double.toString(project.getBodyLenWaistToBottomEdgeOfGarmentEase()));
        etCircumferenceOfGarment.setText(Double.toString(project.getBodyCircumferenceOfGarment()));
        etCircumferenceOfGarmentEase.setText(Double.toString(project.getBodyCircumferenceOfGarmentEase()));
        etNeckToWrist.setText(Double.toString(project.getBodyNeckToWrist()));
    }

    private boolean updateProjectToDatabase() {
        // TODO - move db queries to asynctask?
        // TODO - also capture the spinner selection and the title and description
        project = projectsDataSource.updateProject(projId,
                etProjTitle.getText().toString(),
                etProjDesc.getText().toString(),
                projType,
                Double.parseDouble(etSwStsPerInch.getText().toString()),
                Double.parseDouble(etSwRowsPerInch.getText().toString()),
                Integer.parseInt(etSWSelvedgeSts.getText().toString()),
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

    private void gotoImageSelectActivity(Project project) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelable("PROJECT", project);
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
                    measTab.setVisibility(View.VISIBLE);
                    return true;
                case R.id.navigation_image:
                    descTab.setVisibility(View.GONE);
                    imageTab.setVisibility(View.VISIBLE);
                    measTab.setVisibility(View.GONE);
                    return true;
                case R.id.navigation_descriptions:
                    descTab.setVisibility(View.VISIBLE);
                    imageTab.setVisibility(View.GONE);
                    measTab.setVisibility(View.GONE);
                    return true;
            }
            return false;
        }

    };
}
