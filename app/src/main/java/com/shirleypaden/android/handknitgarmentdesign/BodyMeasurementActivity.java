package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.shirleypaden.android.handknitgarmentdesign.database.ProjectsDataSource;
import com.shirleypaden.android.handknitgarmentdesign.domains.BodyMeasurement;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;
import com.shirleypaden.android.handknitgarmentdesign.domains.Swatch;


public class BodyMeasurementActivity extends AppCompatActivity {
    private ProjectsDataSource projectsDataSource;
    Long projId;
    private BodyMeasurement bodyMeasurement;
    private Swatch swatch;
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

    // TODO - need to add swatch measurements here and make sure they are >0

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_body_measurement);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
            }
        });

        //BodyMeasurement m = new BodyMeasurement();
        //m.initializeVarsForTesting();

        Intent intent = getIntent();
        boolean newProject = intent.getBooleanExtra("newProject", true);
        projId = intent.getLongExtra("projId", -1);

        Toast.makeText(this, "New project: " + newProject + " | projId: " + projId,
                Toast.LENGTH_SHORT).show();

        // TODO - need to add mechanism to require certain fields to be filled with valid values based on project type chosen
        // TODO - need to add mechanism that validates (no zeros, no negative numbers) measurements

        // TODO - move db queries to asynctask
        projectsDataSource = new ProjectsDataSource(this);
        projectsDataSource.openWriteableDb();
        grabEditTexts();
        if (newProject) {
            if (projId <= 0) {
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
        //Toast.makeText(this, "Clicked on Button", Toast.LENGTH_SHORT).show();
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

    private void gotoResultImagesActivity(BodyMeasurement bodyMeasurement, Swatch swatch) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelable("BODYMEASUREMENT", bodyMeasurement);
        bundle.putParcelable("SWATCH", swatch);
        intent.putExtras(bundle);
        intent.setClass(this, ResultImagesActivity.class);
        startActivity(intent);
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
}
