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


public class BodyMeasurementActivity extends AppCompatActivity {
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
        Long projId = intent.getLongExtra("projId", -1);

        Toast.makeText(this, "New project: " + newProject + " | projId: " + projId,
                Toast.LENGTH_SHORT).show();

        grabEditTexts();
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

        etShoulderWidth.setText("test");
        etShoulderWidthEase.setText("test");
        etChestBust.setText("test");
        etChestBustEase.setText("test");
        etArmholeDepth.setText("test");
        etArmholeDepthEase.setText("test");
        etRaglanDepth.setText("test");
        etRaglanDepthEase.setText("test");
        etWaist.setText("test");
        etWaistEase.setText("test");
        etHips.setText("test");
        etHipsEase.setText("test");
        etNeckWidth.setText("test");
        etNeckWidthEase.setText("test");
        etNeckDepth.setText("test");
        etNeckDepthEase.setText("test");
        etLenAtBack.setText("test");
        etLenAtBackEase.setText("test");
        etLenAtFront.setText("test");
        etLenAtFrontEase.setText("test");
        etLenArmholeToLowerFrontEdge.setText("test");
        etLenArmholeToLowerFrontEdgeEase.setText("test");
        etSleeveLength.setText("test");
        etSleeveLengthEase.setText("test");
        etUpperArm.setText("test");
        etUpperArmEase.setText("test");
        etWristBottom.setText("test");
        etWristBottomEase.setText("test");
        etLenWaistToUnderarm.setText("test");
        etLenWaistToUnderarmEase.setText("test");
        etLenShoulderToWaist.setText("test");
        etLenShoulderToWaistEase.setText("test");
        etLenWaistToHip.setText("test");
        etLenWaistToHipEase.setText("test");
        etLenWaistToBottomEdgeOfGarment.setText("test");
        etLenWaistToBottomEdgeOfGarmentEase.setText("test");
        etCircumferenceOfGarment.setText("test");
        etCircumferenceOfGarmentEase.setText("test");
        etNeckToWrist.setText("test");

    }


}
