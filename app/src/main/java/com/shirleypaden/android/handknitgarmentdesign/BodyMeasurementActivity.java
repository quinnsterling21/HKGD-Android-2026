package com.shirleypaden.android.handknitgarmentdesign;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.crashlytics.android.Crashlytics;
import com.shirleypaden.android.handknitgarmentdesign.customclasses.BodyMeasurementValidatorEase;
import com.shirleypaden.android.handknitgarmentdesign.customclasses.BodyMeasurementValidatorHipHeight;
import com.shirleypaden.android.handknitgarmentdesign.customclasses.BodyMeasurementValidatorMain;
import com.shirleypaden.android.handknitgarmentdesign.customclasses.BodyMeasurementValidatorSelvedge;
import com.shirleypaden.android.handknitgarmentdesign.customclasses.BodyMeasurementValidatorSwatch;
import com.shirleypaden.android.handknitgarmentdesign.database.ProjectsDataSource;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;
import com.shirleypaden.android.handknitgarmentdesign.domains.ProjectJson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class BodyMeasurementActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {
    private ProjectsDataSource projectsDataSource;
    boolean newProject;
    Long projId;
    private Project project;
    private ArrayAdapter<CharSequence> adapter;
    private Spinner spinner;
    private RadioButton radioImperial;
    private RadioButton radioMetric;
    private RadioButton radioAuto;
    private RadioButton radioManual;
    private RadioButton radioEvenBody;
    private RadioButton radioOddBody;
    private RadioButton radioEvenSleeve;
    private RadioButton radioOddSleeve;
    private RadioButton radioRound;
    private RadioButton radioVneck;
    private RadioButton radioStraight;
    private RadioButton radioShaped;
    private RadioButton radioHourglass;
    private RadioButton radioCropped;
    private String projName;
    private String projDesc;
    private String projType;
    private List<EditText> allMeasEtList;
    private List<EditText> currentEtListMain;
    private List<EditText> currentEtListEase;
    private List<EditText> classicEtListMain;
    private List<EditText> classicEtListEase;
    private List<EditText> singleTaperEtListMain;
    private List<EditText> singleTaperEtListEase;
    private List<EditText> doubleTaperEtListMain;
    private List<EditText> doubleTaperEtListEase;
    private List<EditText> droppedShoulderEtListMain;
    private List<EditText> droppedShoulderEtListEase;
    private List<EditText> swatchEtList;
    private List<EditText> selvedgeEtList;
    private TextView tvStsPerInch;
    private TextView tvRowsPerInch;
    private TextView tvUnits;
    private EditText etProjTitle;
    private EditText etProjDesc;
    private EditText etSwStsPerInch;
    private EditText etSwRowsPerInch;
    private EditText etSWSelvedgeSts;
    private EditText etShoulderWidth;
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
    private EditText etLenAtBack;
    private EditText etLenAtBackEase;
    private EditText etLenAtFront;
    private EditText etLenAtFrontEase;
    private EditText etLenArmholeToLowerFrontEdge;
    private EditText etLenArmholeToLowerFrontEdgeEase;
    private EditText etSleeveLength;
    private EditText etUpperArm;
    private EditText etUpperArmEase;
    private EditText etWrist;
    private EditText etWristEase;
    private EditText etLenWaistToUnderarm;
    private EditText etLenShoulderToWaist;
    private EditText etLenShoulderToWaistEase;
    private EditText etLenWaistToHip;
    private EditText etLenWaistToBottomEdgeOfGarment;
    private EditText etLenWaistToBottomEdgeOfGarmentEase;
    private EditText etCircumferenceOfGarment;
    private EditText etCircumferenceOfGarmentEase;
    private EditText etNeckToWrist;
    private EditText etHipHeight;
    private ScrollView measTab;
    private ScrollView descTab;
    private ScrollView imageTab;
    private LinearLayout oddEvenBodyHolder;
    private LinearLayout oddEvenSleeveHolder;
    private LinearLayout croppedRadioGroupHolder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_body_measurement);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_activity_body_measurement);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Measurements");
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Grab odd/even selector holders
        oddEvenBodyHolder = (LinearLayout) findViewById(R.id.ll_odd_even_body_holder);
        oddEvenSleeveHolder = (LinearLayout) findViewById(R.id.ll_odd_even_sleeve_holder);

        // Grab all of the bottom nav pieces
        BottomNavigationView bottomNav = (BottomNavigationView) findViewById(R.id.bottom_nav);
        measTab = (ScrollView) findViewById(R.id.body_meas_meas_tab);
        descTab = (ScrollView) findViewById(R.id.body_meas_desc_tab);
        imageTab = (ScrollView) findViewById(R.id.body_meas_image_tab);

        int[][] states = new int[][] {
                new int[] { android.R.attr.state_pressed},  // pressed
                new int[] {-android.R.attr.state_checked}, // unchecked
                new int[] { android.R.attr.state_enabled}, // enabled
                new int[] {-android.R.attr.state_enabled} // disabled
        };

        int[] colors = new int[] {
                this.getResources().getColor(R.color.sp_font),
                Color.GRAY,
                this.getResources().getColor(R.color.sp_font),
                Color.GRAY
        };

        ColorStateList myColorStateList = new ColorStateList(states, colors);

        bottomNav.setItemIconTintList(myColorStateList);
        bottomNav.setItemTextColor(myColorStateList);

        // Set the listener on the bottom nav
        bottomNav.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);

        Intent intent = getIntent();
        newProject = intent.getBooleanExtra("newProject", true);
        projId = intent.getLongExtra("projId", -1);

        // Get database
        projectsDataSource = new ProjectsDataSource(this);
        projectsDataSource.openWriteableDb();

        grabEditTexts();
        setUpProjTypeEditTextLists();

        if (newProject) {
            project = new Project();
        } else if (projId > 0) {
            project = projectsDataSource.getProject(projId);
        }
        projName = project.getProjName();
        projDesc = project.getProjDetail();

        setEditTexts(project);
        setEditTextSelectionToEnd();

        grabSpinner();
        setSpinnerSelection(project);

        grabAndSetRadioButtons(project);

        // Grab our textviews that display units
        tvStsPerInch = (TextView) findViewById(R.id.tv_sw_sts_per_inch);
        tvRowsPerInch = (TextView) findViewById(R.id.tv_sw_rows_per_inch);
        tvUnits = (TextView) findViewById(R.id.MeasurementUnits);

        // Set initial labels for units
        setTvUnitsLabels(project.isUnitsImperial());

        // Add long press tooltips to measurement names
        addTextviewTooltips();
    }

    private void setNextFocusItems(String projType) {
        switch (projType) {
            case "Classic":
                etShoulderWidth.setNextFocusDownId(R.id.ChestBust);
                etChestBust.setNextFocusDownId(R.id.ChestBustEase);
                etChestBustEase.setNextFocusDownId(R.id.ArmholeDepth);
                etArmholeDepth.setNextFocusDownId(R.id.ArmholeDepthEase);
                etArmholeDepthEase.setNextFocusDownId(R.id.NeckDepth);
                etNeckDepth.setNextFocusDownId(R.id.UpperArm);
                etUpperArm.setNextFocusDownId(R.id.UpperArmEase);
                etUpperArmEase.setNextFocusDownId(R.id.LenWaistToUnderarm);
                etLenWaistToUnderarm.setNextFocusDownId(R.id.LenWaistToHip);
                etLenWaistToHip.setNextFocusDownId(R.id.HipHeight);
                etHipHeight.setNextFocusDownId(R.id.SleeveLength);
                etSleeveLength.setNextFocusDownId(R.id.Wrist);
                etWrist.setNextFocusDownId(R.id.WristEase);
                break;
            case "Single Taper":
                etShoulderWidth.setNextFocusDownId(R.id.ChestBust);
                etChestBust.setNextFocusDownId(R.id.ChestBustEase);
                etChestBustEase.setNextFocusDownId(R.id.ArmholeDepth);
                etArmholeDepth.setNextFocusDownId(R.id.ArmholeDepthEase);
                etArmholeDepthEase.setNextFocusDownId(R.id.Waist);
                etWaist.setNextFocusDownId(R.id.WaistEase);
                etWaistEase.setNextFocusDownId(R.id.Hips);
                etHips.setNextFocusDownId(R.id.HipsEase);
                etHipsEase.setNextFocusDownId(R.id.NeckDepth);
                etNeckDepth.setNextFocusDownId(R.id.UpperArm);
                etUpperArm.setNextFocusDownId(R.id.UpperArmEase);
                etUpperArmEase.setNextFocusDownId(R.id.LenWaistToUnderarm);
                etLenWaistToUnderarm.setNextFocusDownId(R.id.LenWaistToHip);
                etLenWaistToHip.setNextFocusDownId(R.id.HipHeight);
                etHipHeight.setNextFocusDownId(R.id.SleeveLength);
                etSleeveLength.setNextFocusDownId(R.id.Wrist);
                etWrist.setNextFocusDownId(R.id.WristEase);
                break;
            case "Double Taper":
                etShoulderWidth.setNextFocusDownId(R.id.ChestBust);
                etChestBust.setNextFocusDownId(R.id.ChestBustEase);
                etChestBustEase.setNextFocusDownId(R.id.ArmholeDepth);
                etArmholeDepth.setNextFocusDownId(R.id.ArmholeDepthEase);
                etArmholeDepthEase.setNextFocusDownId(R.id.Waist);
                etWaist.setNextFocusDownId(R.id.WaistEase);
                etWaistEase.setNextFocusDownId(R.id.Hips);
                etHips.setNextFocusDownId(R.id.HipsEase);
                etHipsEase.setNextFocusDownId(R.id.NeckDepth);
                etNeckDepth.setNextFocusDownId(R.id.UpperArm);
                etUpperArm.setNextFocusDownId(R.id.UpperArmEase);
                etUpperArmEase.setNextFocusDownId(R.id.LenWaistToUnderarm);
                etLenWaistToUnderarm.setNextFocusDownId(R.id.LenWaistToHip);
                etLenWaistToHip.setNextFocusDownId(R.id.HipHeight);
                etHipHeight.setNextFocusDownId(R.id.SleeveLength);
                etSleeveLength.setNextFocusDownId(R.id.Wrist);
                etWrist.setNextFocusDownId(R.id.WristEase);
                break;
            case "Dropped Shoulder":
                etChestBust.setNextFocusDownId(R.id.ChestBustEase);
                etChestBustEase.setNextFocusDownId(R.id.NeckDepth);
                etNeckDepth.setNextFocusDownId(R.id.UpperArm);
                etUpperArm.setNextFocusDownId(R.id.UpperArmEase);
                etUpperArmEase.setNextFocusDownId(R.id.LenWaistToUnderarm);
                etLenWaistToUnderarm.setNextFocusDownId(R.id.LenWaistToHip);
                etLenWaistToHip.setNextFocusDownId(R.id.HipHeight);
                etHipHeight.setNextFocusDownId(R.id.SleeveLength);
                etSleeveLength.setNextFocusDownId(R.id.Wrist);
                etWrist.setNextFocusDownId(R.id.WristEase);
                etWristEase.setNextFocusDownId(R.id.NeckToWrist);
                break;
        }
    }

    private void addTextviewTooltips() {
        TextView shoulderWidth = (TextView) findViewById(R.id.ShoulderWidthLabel);
        TextView chestBust = (TextView) findViewById(R.id.ChestBustLabel);
        TextView armholeDepth = (TextView) findViewById(R.id.ArmholeDepthLabel);
        //TextView raglanDepth = (TextView) findViewById(R.id.RaglanDepthLabel);
        TextView waist = (TextView) findViewById(R.id.WaistLabel);
        TextView hips = (TextView) findViewById(R.id.HipsLabel);
        TextView neckWidth = (TextView) findViewById(R.id.NeckWidthLabel);
        TextView neckDepth = (TextView) findViewById(R.id.NeckDepthLabel);
        TextView lenAtBack = (TextView) findViewById(R.id.LenAtBackLabel);
        TextView lenAtFront = (TextView) findViewById(R.id.LenAtFrontLabel);
        TextView lenArmholeToLowerFrontEdge = (TextView) findViewById(R.id.LenArmholeToLowerFrontEdgeLabel);
        TextView sleeveLength = (TextView) findViewById(R.id.SleeveLengthLabel);
        TextView upperArm = (TextView) findViewById(R.id.UpperArmLabel);
        TextView lenWaistToUnderarm = (TextView) findViewById(R.id.LenWaistToUnderarmLabel);
        TextView lenShoulderToWaist = (TextView) findViewById(R.id.LenShoulderToWaistLabel);
        TextView lenWaistToHip = (TextView) findViewById(R.id.LenWaistToHipLabel);
        TextView lenWaistToBottomEdgeOfGarment = (TextView) findViewById(R.id.LenWaistToBottomEdgeOfGarmentLabel);
        TextView circumferenceOfGarment = (TextView) findViewById(R.id.CircumferenceOfGarmentLabel);
        TextView neckToWrist = (TextView) findViewById(R.id.NeckToWristLabel);
        TextView hipHeight = (TextView) findViewById(R.id.HipHeightLabel);
        TextView wrist = (TextView) findViewById(R.id.WristLabel);

        shoulderWidth.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_1,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        chestBust.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_2,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        armholeDepth.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_3,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        /*raglanDepth.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_4,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });*/
        waist.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_5,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        hips.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_6,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        neckWidth.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_7,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        neckDepth.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_8,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        lenAtBack.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_9,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        lenAtFront.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_10,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        lenArmholeToLowerFrontEdge.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_11,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        sleeveLength.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_12,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        upperArm.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_13,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        lenWaistToUnderarm.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_15,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        lenShoulderToWaist.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_16,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        lenWaistToHip.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_17,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        lenWaistToBottomEdgeOfGarment.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_18,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        circumferenceOfGarment.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_20,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        neckToWrist.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_21,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        hipHeight.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_19,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
        wrist.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(getApplicationContext(), R.string.body_meas_desc_14,
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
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

    private void grabAndSetRadioButtons(Project project) {
        radioImperial = (RadioButton) findViewById(R.id.rb_imperial);
        radioMetric = (RadioButton) findViewById(R.id.rb_metric);
        radioAuto = (RadioButton) findViewById(R.id.rb_auto);
        radioManual = (RadioButton) findViewById(R.id.rb_manual);
        radioEvenBody = (RadioButton) findViewById(R.id.rb_even_body);
        radioOddBody = (RadioButton) findViewById(R.id.rb_odd_body);
        radioEvenSleeve = (RadioButton) findViewById(R.id.rb_even_sleeve);
        radioOddSleeve = (RadioButton) findViewById(R.id.rb_odd_sleeve);
        radioRound = (RadioButton) findViewById(R.id.rb_round);
        radioVneck = (RadioButton) findViewById(R.id.rb_vneck);
        radioStraight = (RadioButton) findViewById(R.id.rb_straight);
        radioShaped = (RadioButton) findViewById(R.id.rb_shaped);
        radioHourglass = (RadioButton) findViewById(R.id.rb_hourglass);
        radioCropped = (RadioButton) findViewById(R.id.rb_cropped);

        if (project.isUnitsImperial()) {
            radioImperial.setChecked(true);
            radioMetric.setChecked(false);
        } else {
            radioImperial.setChecked(false);
            radioMetric.setChecked(true);
        }

        if (project.getStsCountAutoManual() == 0) {
            radioAuto.setChecked(true);
            radioManual.setChecked(false);
            hideOddEvenSelectors();
        } else {
            radioAuto.setChecked(false);
            radioManual.setChecked(true);
            showOddEvenSelectors();
        }

        if (project.getStsCountEvenBody() == 0) {
            radioEvenBody.setChecked(true);
            radioOddBody.setChecked(false);
        } else {
            radioEvenBody.setChecked(false);
            radioOddBody.setChecked(true);
        }
        if (project.getStsCountEvenSleeve() == 0) {
            radioEvenSleeve.setChecked(true);
            radioOddSleeve.setChecked(false);
        } else {
            radioEvenSleeve.setChecked(false);
            radioOddSleeve.setChecked(true);
        }
        if (project.getNeckType().equals("Round")) {
            radioRound.setChecked(true);
            radioVneck.setChecked(false);
        } else {
            radioRound.setChecked(false);
            radioVneck.setChecked(true);
        }
        if (project.getBodyShoulderType().equals("Straight")) {
            radioStraight.setChecked(true);
            radioShaped.setChecked(false);
        } else {
            radioStraight.setChecked(false);
            radioShaped.setChecked(true);
        }
        if (project.getCropType().equals("Crop")) {
            radioCropped.setChecked(true);
            radioHourglass.setChecked(false);
        } else {
            radioCropped.setChecked(false);
            radioHourglass.setChecked(true);
        }
    }

    public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
        // An item in the spinner was selected. Retrieve the selected item using
        // parent.getItemAtPosition(pos)
        projType = parent.getItemAtPosition(pos).toString();
        if (projType.equals("Classic")) {
            //currentEtList = new ArrayList<>(classicEtList);
            currentEtListMain = classicEtListMain;
            currentEtListEase = classicEtListEase;
            setNextFocusItems("Classic");
            // Show crop selection radio buttons
            hideCropRadioGroup(false);
        } else if (projType.equals("Single Taper")) {
            currentEtListMain = singleTaperEtListMain;
            currentEtListEase = singleTaperEtListEase;
            setNextFocusItems("Single Taper");
            // Show crop selection radio buttons
            hideCropRadioGroup(false);
        } else if (projType.equals("Double Taper")) {
            currentEtListMain = doubleTaperEtListMain;
            currentEtListEase = doubleTaperEtListEase;
            setNextFocusItems("Double Taper");
            // Show crop selection radio buttons
            hideCropRadioGroup(false);
        } else if (projType.equals("Dropped Shoulder")) {
            currentEtListMain = droppedShoulderEtListMain;
            currentEtListEase = droppedShoulderEtListEase;
            setNextFocusItems("Dropped Shoulder");
            // Hide crop selection radio buttons
            hideCropRadioGroup(true);
        }
        addValidationMain(currentEtListMain);
        addValidationEase(currentEtListEase, currentEtListMain);
        addValidationSwatch(swatchEtList);
        addValidationSelvedge(selvedgeEtList);
        addValidationHipHeight(etHipHeight);

        // We only have to do this with the main array list since we are actually hiding the parent, so the ease array list will be handled as well
        showHideReqdFields(currentEtListMain);

        // If this is a cropped top, we need to hide hip height
        if (project.getCropType().equals("Crop")) {
            showHipHeight(false);
        }

        // If the spinner is changed we need to check if we should be showing all of the odd/even radio buttons
        RadioButton radioButton = (RadioButton) findViewById(R.id.rb_manual);
        if (radioButton.isChecked()) {
            showOddEvenSelectors();
        }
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
                //NavUtils.navigateUpFromSameTask(this);
                finish();
                return true;
            case R.id.action_save_bm:
                View ll_view = findViewById(R.id.body_meas_meas_tab);
                onClickSaveBtn(ll_view);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void addValidationMain(List<EditText> etList) {
        // For each EditText that we need filled in for this Project Type, add the validation
        for (EditText et : etList) {
            if (((View) et.getParent()).getVisibility() == View.VISIBLE) {
                et.addTextChangedListener(new BodyMeasurementValidatorMain(et));
                et.setOnFocusChangeListener(new BodyMeasurementValidatorMain(et));
            }
        }
    }

    private void addValidationEase(List<EditText> etListEase, List<EditText> etListMain) {
        // For each EditText that we need filled in for this Project Type, add the validation
        /*for (EditText et : etList) {
            et.addTextChangedListener(new BodyMeasurementValidatorEase(et));
            et.setOnFocusChangeListener(new BodyMeasurementValidatorEase(et));
        }*/
        for (int i = 0; i < etListEase.size(); i++) {
            if (etListEase.get(i) != null) {
                etListEase.get(i).addTextChangedListener(new BodyMeasurementValidatorEase(etListEase.get(i), etListMain.get(i)));
                etListEase.get(i).setOnFocusChangeListener(new BodyMeasurementValidatorEase(etListEase.get(i), etListMain.get(i)));
            }
        }
    }

    private void addValidationSwatch(List<EditText> etList) {
        // For each swatch EditText, add the swatch validation
        for (EditText et : etList) {
            et.addTextChangedListener(new BodyMeasurementValidatorSwatch(et));
            et.setOnFocusChangeListener(new BodyMeasurementValidatorSwatch(et));
        }
    }

    private void addValidationSelvedge(List<EditText> etList) {
        for (EditText et : etList) {
            et.addTextChangedListener(new BodyMeasurementValidatorSelvedge(et));
            et.setOnFocusChangeListener(new BodyMeasurementValidatorSelvedge(et));
        }
    }

    private void addValidationHipHeight(EditText etHH) {
        etHH.addTextChangedListener(new BodyMeasurementValidatorHipHeight(etHH));
        etHH.setOnFocusChangeListener(new BodyMeasurementValidatorHipHeight(etHH));
    }

    public void onClickSaveBtn(View v) {
        if (finalValidateMeasurementsMain(currentEtListMain) && finalValidateMeasurementsEase(currentEtListEase)) {
            if (getEditTextValues()) {
                project = projectsDataSource.updateOrInsertProject(project);
                // Send json to crashlytics
                Crashlytics.log("Android Project JSON: " + ProjectJson.getProjectJson(project));

                gotoImageSelectActivity(project);
            }
        }
    }

    private boolean finalValidateMeasurementsMain(List<EditText> ets) {
        // Use this method to check the required fields just before saving and moving to image views
        // Check all of the EditTexts in the array that we set up for projType
        for (EditText et : ets) {
            if (((View) et.getParent()).getVisibility() == View.VISIBLE){
                if (TextUtils.isEmpty(et.getText().toString()) || Double.parseDouble(et.getText().toString()) <= 0d) {
                    // If any of the checks fail, pop up a long toast, and return false
                    Toast.makeText(this, "Please enter valid measurements before proceeding.",
                            Toast.LENGTH_LONG).show();
                    return false;
                }
            }
        }
        // Make sure the hip height is between 1 and 36 inches
        if (ets.contains(etHipHeight) && (((View) etHipHeight.getParent()).getVisibility() == View.VISIBLE)) {
            if (project.isUnitsImperial() && ((Double.parseDouble(etHipHeight.getText().toString()) < 1d) ||
                    (Double.parseDouble(etHipHeight.getText().toString()) > 36d))) {
                Toast.makeText(this, "Hip Height must be between 1 and 36 inches.",
                        Toast.LENGTH_LONG).show();
                return false;
            } else if (!project.isUnitsImperial() && ((Double.parseDouble(etHipHeight.getText().toString()) < 2.54) ||
                    (Double.parseDouble(etHipHeight.getText().toString()) > 91.44))) {
                Toast.makeText(this, "Hip Height must be between 2.54 cm and 91.44 cm.",
                        Toast.LENGTH_LONG).show();
                return false;
            }
        }

        // Otherwise, return true
        return true;
    }

    private boolean finalValidateMeasurementsEase(List<EditText> ets) {
        // Use this method to check the required fields just before saving and moving to image views
        // Check all of the EditTexts in the array that we set up for projType
        //for (EditText et : ets) {
        for (int i = 0; i < ets.size(); i++) {
            if ((ets.get(i) != null) && (((View) ets.get(i).getParent()).getVisibility() == View.VISIBLE)) {
                if (TextUtils.isEmpty(ets.get(i).getText().toString())) {
                    // If any of the checks fail, pop up a long toast, and return false
                    Toast.makeText(this, "Please enter valid ease measurements before proceeding.",
                            Toast.LENGTH_LONG).show();
                    return false;
                }
            }
        }
        // Otherwise, return true
        return true;
    }

    private void grabEditTexts() {
        etProjTitle = (EditText) findViewById(R.id.et_proj_title);
        etProjDesc = (EditText) findViewById(R.id.et_proj_desc);
        etSwStsPerInch = (EditText) findViewById(R.id.et_sw_sts_per_inch);
        etSwRowsPerInch = (EditText) findViewById(R.id.et_sw_rows_per_inch);
        etSWSelvedgeSts = (EditText) findViewById(R.id.et_sw_selvedge_sts);
        etShoulderWidth = (EditText) findViewById(R.id.ShoulderWidth);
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
        etLenAtBack = (EditText) findViewById(R.id.LenAtBack);
        etLenAtBackEase = (EditText) findViewById(R.id.LenAtBackEase);
        etLenAtFront = (EditText) findViewById(R.id.LenAtFront);
        etLenAtFrontEase = (EditText) findViewById(R.id.LenAtFrontEase);
        etLenArmholeToLowerFrontEdge = (EditText) findViewById(R.id.LenArmholeToLowerFrontEdge);
        etLenArmholeToLowerFrontEdgeEase = (EditText) findViewById(R.id.LenArmholeToLowerFrontEdgeEase);
        etSleeveLength = (EditText) findViewById(R.id.SleeveLength);
        etUpperArm = (EditText) findViewById(R.id.UpperArm);
        etUpperArmEase = (EditText) findViewById(R.id.UpperArmEase);
        etWrist = findViewById(R.id.Wrist);
        etWristEase = findViewById(R.id.WristEase);
        etLenWaistToUnderarm = (EditText) findViewById(R.id.LenWaistToUnderarm);
        etLenShoulderToWaist = (EditText) findViewById(R.id.LenShoulderToWaist);
        etLenShoulderToWaistEase = (EditText) findViewById(R.id.LenShoulderToWaistEase);
        etLenWaistToHip = (EditText) findViewById(R.id.LenWaistToHip);
        etLenWaistToBottomEdgeOfGarment = (EditText) findViewById(R.id.LenWaistToBottomEdgeOfGarment);
        etLenWaistToBottomEdgeOfGarmentEase = (EditText) findViewById(R.id.LenWaistToBottomEdgeOfGarmentEase);
        etCircumferenceOfGarment = (EditText) findViewById(R.id.CircumferenceOfGarment);
        etCircumferenceOfGarmentEase = (EditText) findViewById(R.id.CircumferenceOfGarmentEase);
        etNeckToWrist = (EditText) findViewById(R.id.NeckToWrist);
        etHipHeight = (EditText) findViewById(R.id.HipHeight);
    }

    private Double roundToThou(Double num) {
        return Math.round(num * 1000.0) / 1000.0;
    }

    private Double roundToHun(Double num) {
        return Math.round(num * 100.0) / 100.0;
    }

    private Double roundToTenth(Double num) {
        return Math.round(num * 10.0) / 10.0;
    }

    private void setEditTexts(Project project) {
        etProjTitle.setText(project.getProjName());
        etProjDesc.setText(project.getProjDetail());

        etSwStsPerInch.setText(String.format(Locale.US, "%.2f", roundToHun(project.getSwStsPerInch())));
        etSwRowsPerInch.setText(String.format(Locale.US, "%.2f", roundToHun(project.getSwRowsPerInch())));
        etSWSelvedgeSts.setText(String.format(Locale.US, "%d", project.getSwSelvedgeSts()));
        etShoulderWidth.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyShoulderWidth())));
        etChestBust.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyChestBust())));
        etChestBustEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyChestBustEase())));
        etArmholeDepth.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyArmholeDepth())));
        etArmholeDepthEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyArmholeDepthEase())));
        etRaglanDepth.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyRaglanDepth())));
        etRaglanDepthEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyRaglanDepthEase())));
        etWaist.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyWaist())));
        etWaistEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyWaistEase())));
        etHips.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyHips())));
        etHipsEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyHipsEase())));
        etNeckWidth.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyNeckWidth())));
        etNeckWidthEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyNeckWidthEase())));
        etNeckDepth.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyNeckDepth())));
        etLenAtBack.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyLenAtBack())));
        etLenAtBackEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyLenAtBackEase())));
        etLenAtFront.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyLenAtFront())));
        etLenAtFrontEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyLenAtFrontEase())));
        etLenArmholeToLowerFrontEdge.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyLenArmholeToLowerFrontEdge())));
        etLenArmholeToLowerFrontEdgeEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyLenArmholeToLowerFrontEdgeEase())));
        etSleeveLength.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodySleeveLength())));
        etUpperArm.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyUpperArm())));
        etUpperArmEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyUpperArmEase())));
        etWrist.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyWristBottom())));
        etWristEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyWristBottomEase())));
        etLenWaistToUnderarm.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyLenWaistToUnderarm())));
        etLenShoulderToWaist.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyLenShoulderToWaist())));
        etLenShoulderToWaistEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyLenShoulderToWaistEase())));
        etLenWaistToHip.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyLenWaistToHip())));
        etLenWaistToBottomEdgeOfGarment.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyLenWaistToBottomEdgeOfGarment())));
        etLenWaistToBottomEdgeOfGarmentEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyLenWaistToBottomEdgeOfGarmentEase())));
        etCircumferenceOfGarment.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyCircumferenceOfGarment())));
        etCircumferenceOfGarmentEase.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyCircumferenceOfGarmentEase())));
        etNeckToWrist.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyNeckToWrist())));
        etHipHeight.setText(String.format(Locale.US, "%.2f", roundToThou(project.getBodyHipHeight())));
    }

    private void setEditTextSelectionToEnd() {
        // Make sure when we use the "next" button on the keyboard, the cursor is at the end and not the beginning of the text (which is default)
        etProjTitle.setSelection(etProjTitle.length());
        etProjDesc.setSelection(etProjDesc.length());
        for (EditText et : swatchEtList) {
            et.setSelection(et.length());
        }
        for (EditText et : selvedgeEtList) {
            et.setSelection(et.length());
        }
        for (EditText et : allMeasEtList) {
            et.setSelection(et.length());
        }
    }

    private boolean getEditTextValues() {
        project.setProjName(etProjTitle.getText().toString());
        project.setProjDetail(etProjDesc.getText().toString());
        project.setProjType(projType);

        // Check that swatch values are correct
        try {
            if (!project.setSwStsPerInch(roundToHun(Double.parseDouble(etSwStsPerInch.getText().toString()))) ||
                    !project.setSwRowsPerInch(roundToHun(Double.parseDouble(etSwRowsPerInch.getText().toString()))) ||
                    !project.setSwSelvedgeSts(Integer.parseInt(etSWSelvedgeSts.getText().toString()))) {
                Toast.makeText(this, "Please enter valid values for your swatch.",
                        Toast.LENGTH_LONG).show();
                return false;
            }
        } catch (NumberFormatException nfe) {
            Toast.makeText(this, "Please enter valid values for your swatch.",
                    Toast.LENGTH_LONG).show();
            return false;
        }

        // Check that the body measurements are correct
        try {
            if (etShoulderWidth.getText().toString().equals("") || etShoulderWidth.getText() == null) {
                project.setBodyShoulderWidth(0.0);
            } else {
                project.setBodyShoulderWidth(roundToThou(Double.parseDouble(etShoulderWidth.getText().toString())));
            }
            if (etChestBust.getText().toString().equals("") || etChestBust.getText() == null) {
                project.setBodyChestBust(0.0);
            } else {
                project.setBodyChestBust(roundToThou(Double.parseDouble(etChestBust.getText().toString())));
            }
            if (etChestBustEase.getText().toString().equals("") || etChestBustEase.getText() == null) {
                project.setBodyChestBustEase(0.0);
            } else {
                project.setBodyChestBustEase(roundToThou(Double.parseDouble(etChestBustEase.getText().toString())));
            }
            if (etArmholeDepth.getText().toString().equals("") || etArmholeDepth.getText() == null) {
                project.setBodyArmholeDepth(0.0);
            } else {
                project.setBodyArmholeDepth(roundToThou(Double.parseDouble(etArmholeDepth.getText().toString())));
            }
            if (etArmholeDepthEase.getText().toString().equals("") || etArmholeDepthEase.getText() == null) {
                project.setBodyArmholeDepthEase(0.0);
            } else {
                project.setBodyArmholeDepthEase(roundToThou(Double.parseDouble(etArmholeDepthEase.getText().toString())));
            }
            if (etRaglanDepth.getText().toString().equals("") || etRaglanDepth.getText() == null) {
                project.setBodyRaglanDepth(0.0);
            } else {
                project.setBodyRaglanDepth(roundToThou(Double.parseDouble(etRaglanDepth.getText().toString())));
            }
            if (etRaglanDepthEase.getText().toString().equals("") || etRaglanDepthEase.getText() == null) {
                project.setBodyRaglanDepthEase(0.0);
            } else {
                project.setBodyRaglanDepthEase(roundToThou(Double.parseDouble(etRaglanDepthEase.getText().toString())));
            }
            if (etWaist.getText().toString().equals("") || etWaist.getText() == null) {
                project.setBodyWaist(0.0);
            } else {
                project.setBodyWaist(roundToThou(Double.parseDouble(etWaist.getText().toString())));
            }
            if (etWaistEase.getText().toString().equals("") || etWaistEase.getText() == null) {
                project.setBodyWaistEase(0.0);
            } else {
                project.setBodyWaistEase(roundToThou(Double.parseDouble(etWaistEase.getText().toString())));
            }
            if (etHips.getText().toString().equals("") || etHips.getText() == null) {
                project.setBodyHips(0.0);
            } else {
                project.setBodyHips(roundToThou(Double.parseDouble(etHips.getText().toString())));
            }
            if (etHipsEase.getText().toString().equals("") || etHipsEase.getText() == null) {
                project.setBodyHipsEase(0.0);
            } else {
                project.setBodyHipsEase(roundToThou(Double.parseDouble(etHipsEase.getText().toString())));
            }
            if (etNeckWidth.getText().toString().equals("") || etNeckWidth.getText() == null) {
                project.setBodyNeckWidth(0.0);
            } else {
                project.setBodyNeckWidth(roundToThou(Double.parseDouble(etNeckWidth.getText().toString())));
            }
            if (etNeckWidthEase.getText().toString().equals("") || etNeckWidthEase.getText() == null) {
                project.setBodyNeckWidthEase(0.0);
            } else {
                project.setBodyNeckWidthEase(roundToThou(Double.parseDouble(etNeckWidthEase.getText().toString())));
            }
            if (etNeckDepth.getText().toString().equals("") || etNeckDepth.getText() == null) {
                project.setBodyNeckDepth(0.0);
            } else {
                project.setBodyNeckDepth(roundToThou(Double.parseDouble(etNeckDepth.getText().toString())));
            }
            if (etLenAtBack.getText().toString().equals("") || etLenAtBack.getText() == null) {
                project.setBodyLenAtBack(0.0);
            } else {
                project.setBodyLenAtBack(roundToThou(Double.parseDouble(etLenAtBack.getText().toString())));
            }
            if (etLenAtBackEase.getText().toString().equals("") || etLenAtBackEase.getText() == null) {
                project.setBodyLenAtBackEase(0.0);
            } else {
                project.setBodyLenAtBackEase(roundToThou(Double.parseDouble(etLenAtBackEase.getText().toString())));
            }
            if (etLenAtFront.getText().toString().equals("") || etLenAtFront.getText() == null) {
                project.setBodyLenAtFront(0.0);
            } else {
                project.setBodyLenAtFront(roundToThou(Double.parseDouble(etLenAtFront.getText().toString())));
            }
            if (etLenAtFrontEase.getText().toString().equals("") || etLenAtFrontEase.getText() == null) {
                project.setBodyLenAtFrontEase(0.0);
            } else {
                project.setBodyLenAtFrontEase(roundToThou(Double.parseDouble(etLenAtFrontEase.getText().toString())));
            }
            if (etLenArmholeToLowerFrontEdge.getText().toString().equals("") || etLenArmholeToLowerFrontEdge.getText() == null) {
                project.setBodyLenArmholeToLowerFrontEdge(0.0);
            } else {
                project.setBodyLenArmholeToLowerFrontEdge(roundToThou(Double.parseDouble(etLenArmholeToLowerFrontEdge.getText().toString())));
            }
            if (etLenArmholeToLowerFrontEdgeEase.getText().toString().equals("") || etLenArmholeToLowerFrontEdgeEase.getText() == null) {
                project.setBodyLenArmholeToLowerFrontEdgeEase(0.0);
            } else {
                project.setBodyLenArmholeToLowerFrontEdgeEase(roundToThou(Double.parseDouble(etLenArmholeToLowerFrontEdgeEase.getText().toString())));
            }
            if (etSleeveLength.getText().toString().equals("") || etSleeveLength.getText() == null) {
                project.setBodySleeveLength(0.0);
            } else {
                project.setBodySleeveLength(roundToThou(Double.parseDouble(etSleeveLength.getText().toString())));
            }
            if (etUpperArm.getText().toString().equals("") || etUpperArm.getText() == null) {
                project.setBodyUpperArm(0.0);
            } else {
                project.setBodyUpperArm(roundToThou(Double.parseDouble(etUpperArm.getText().toString())));
            }
            if (etUpperArmEase.getText().toString().equals("") || etUpperArmEase.getText() == null) {
                project.setBodyUpperArmEase(0.0);
            } else {
                project.setBodyUpperArmEase(roundToThou(Double.parseDouble(etUpperArmEase.getText().toString())));
            }
            if (etWrist.getText().toString().equals("") || etWrist.getText() == null) {
                project.setBodyWristBottom(0.0);
            } else {
                project.setBodyWristBottom(roundToThou(Double.parseDouble(etWrist.getText().toString())));
            }
            if (etWristEase.getText().toString().equals("") || etWristEase.getText() == null) {
                project.setBodyWristBottomEase(0.0);
            } else {
                project.setBodyWristBottomEase(roundToThou(Double.parseDouble(etWristEase.getText().toString())));
            }
            if (etLenWaistToUnderarm.getText().toString().equals("") || etLenWaistToUnderarm.getText() == null) {
                project.setBodyLenWaistToUnderarm(0.0);
            } else {
                project.setBodyLenWaistToUnderarm(roundToThou(Double.parseDouble(etLenWaistToUnderarm.getText().toString())));
            }
            if (etLenShoulderToWaist.getText().toString().equals("") || etLenShoulderToWaist.getText() == null) {
                project.setBodyLenShoulderToWaist(0.0);
            } else {
                project.setBodyLenShoulderToWaist(roundToThou(Double.parseDouble(etLenShoulderToWaist.getText().toString())));
            }
            if (etLenShoulderToWaistEase.getText().toString().equals("") || etLenShoulderToWaistEase.getText() == null) {
                project.setBodyLenShoulderToWaistEase(0.0);
            } else {
                project.setBodyLenShoulderToWaistEase(roundToThou(Double.parseDouble(etLenShoulderToWaistEase.getText().toString())));
            }
            if (etLenWaistToHip.getText().toString().equals("") || etLenWaistToHip.getText() == null) {
                project.setBodyLenWaistToHip(0.0);
            } else {
                project.setBodyLenWaistToHip(roundToThou(Double.parseDouble(etLenWaistToHip.getText().toString())));
            }
            if (etLenWaistToBottomEdgeOfGarment.getText().toString().equals("") || etLenWaistToBottomEdgeOfGarment.getText() == null) {
                project.setBodyLenWaistToBottomEdgeOfGarment(0.0);
            } else {
                project.setBodyLenWaistToBottomEdgeOfGarment(roundToThou(Double.parseDouble(etLenWaistToBottomEdgeOfGarment.getText().toString())));
            }
            if (etLenWaistToBottomEdgeOfGarmentEase.getText().toString().equals("") || etLenWaistToBottomEdgeOfGarmentEase.getText() == null) {
                project.setBodyLenWaistToBottomEdgeOfGarmentEase(0.0);
            } else {
                project.setBodyLenWaistToBottomEdgeOfGarmentEase(roundToThou(Double.parseDouble(etLenWaistToBottomEdgeOfGarmentEase.getText().toString())));
            }
            if (etCircumferenceOfGarment.getText().toString().equals("") || etCircumferenceOfGarment.getText() == null) {
                project.setBodyCircumferenceOfGarment(0.0);
            } else {
                project.setBodyCircumferenceOfGarment(roundToThou(Double.parseDouble(etCircumferenceOfGarment.getText().toString())));
            }
            if (etCircumferenceOfGarmentEase.getText().toString().equals("") || etCircumferenceOfGarmentEase.getText() == null) {
                project.setBodyCircumferenceOfGarmentEase(0.0);
            } else {
                project.setBodyCircumferenceOfGarmentEase(roundToThou(Double.parseDouble(etCircumferenceOfGarmentEase.getText().toString())));
            }
            if (etNeckToWrist.getText().toString().equals("") || etNeckToWrist.getText() == null) {
                project.setBodyNeckToWrist(0.0);
            } else {
                project.setBodyNeckToWrist(roundToThou(Double.parseDouble(etNeckToWrist.getText().toString())));
            }
            if (etHipHeight.getText().toString().equals("") || etHipHeight.getText() == null) {
                project.setBodyHipHeight(0.0);
            } else {
                project.setBodyHipHeight(roundToThou(Double.parseDouble(etHipHeight.getText().toString())));
            }
        } catch (NumberFormatException nfe) {
            Toast.makeText(this, "One or more of your measurements contain an invalid number.",
                    Toast.LENGTH_LONG).show();
            return false;
        }

        return true;
    }

    private void gotoImageSelectActivity(Project project) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelable("PROJECT", project);
        intent.putExtras(bundle);
        intent.setClass(this, ImageSelectActivity.class);
        startActivityForResult(intent, 1);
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

    private void setUpProjTypeEditTextLists() {
        allMeasEtList = new ArrayList<>(Arrays.asList(etShoulderWidth, etChestBust, etChestBustEase,
                etArmholeDepth, etArmholeDepthEase, etRaglanDepth, etRaglanDepthEase, etWaist, etWaistEase, etHips, etHipsEase,
                etNeckWidth, etNeckWidthEase, etNeckDepth, etLenAtBack, etLenAtBackEase, etLenAtFront,
                etLenAtFrontEase, etLenArmholeToLowerFrontEdge, etLenArmholeToLowerFrontEdgeEase, etSleeveLength,
                etUpperArm, etUpperArmEase, etWrist, etWristEase, etLenWaistToUnderarm,
                etLenShoulderToWaist, etLenShoulderToWaistEase, etLenWaistToHip,
                etLenWaistToBottomEdgeOfGarment, etLenWaistToBottomEdgeOfGarmentEase, etCircumferenceOfGarment,
                etCircumferenceOfGarmentEase, etNeckToWrist, etHipHeight));

        // MAKE SURE - classic/doubleTaper/droppedShoulder lists for main and ease must have the
        // same size (thus the nulls for the ease items we do not show in the app. This is because
        // we link the main and ease based on their position in the arraylist for validation
        // purposes. If there are no nulls (so the array list sizes are different), the ease for
        // one measurement will end up linked to the main for another measurement, leading to
        // validation errors appearing in the app when they shouldn't be.
        classicEtListMain = new ArrayList<>(Arrays.asList(etShoulderWidth, etChestBust, etArmholeDepth,
                etNeckDepth, etUpperArm, etLenWaistToUnderarm, etLenWaistToHip, etHipHeight, etSleeveLength, etWrist));
        classicEtListEase = new ArrayList<>(Arrays.asList(null, etChestBustEase, etArmholeDepthEase,
                null, etUpperArmEase, null, null, null, null, etWristEase));

        singleTaperEtListMain = new ArrayList<>(Arrays.asList(etShoulderWidth, etChestBust, etArmholeDepth,
                etWaist, etHips, etNeckDepth, etUpperArm, etLenWaistToUnderarm, etLenWaistToHip, etHipHeight, etSleeveLength, etWrist));
        singleTaperEtListEase = new ArrayList<>(Arrays.asList(null, etChestBustEase, etArmholeDepthEase,
                etWaistEase, etHipsEase, null, etUpperArmEase, null, null, null, null, etWristEase));

        doubleTaperEtListMain = singleTaperEtListMain;
        doubleTaperEtListEase = singleTaperEtListEase;

        droppedShoulderEtListMain = new ArrayList<>(Arrays.asList(etChestBust, etNeckDepth, etUpperArm,
                etLenWaistToUnderarm, etLenWaistToHip, etHipHeight, etSleeveLength, etWrist, etNeckToWrist));
        droppedShoulderEtListEase = new ArrayList<>(Arrays.asList(etChestBustEase, null, etUpperArmEase,
                null, null, null, null, etWristEase, null));

        swatchEtList = new ArrayList<>(Arrays.asList(etSwStsPerInch, etSwRowsPerInch));
        selvedgeEtList = new ArrayList<>(Arrays.asList(etSWSelvedgeSts));
    }

    private void showHideReqdFields(List<EditText> currentEtList) {
        // For each EditText in the allMeasEtList, hide their parents (LinearLayouts)
        for (EditText et : allMeasEtList) {
            // Hide everything
            ((View) et.getParent()).setVisibility(View.GONE);
        }
        // For each EditText in the list, show its parent (LinearLayout)
        for (EditText et : currentEtList) {
            // Show these
            ((View) et.getParent()).setVisibility(View.VISIBLE);
        }
    }

    public void onUnitsRadioButtonClicked(View view) {
        // Is the button now checked?
        boolean checked = ((RadioButton) view).isChecked();

        // Check which radio button was clicked
        switch(view.getId()) {
            case R.id.rb_imperial:
                if (checked) {
                    project.setUnitsImperial(true);
                    setTvUnitsLabels(true);
                }
                break;
            case R.id.rb_metric:
                if (checked) {
                    project.setUnitsImperial(false);
                    setTvUnitsLabels(false);
                }
                break;
        }
    }

    public void onAutoManualRadioButtonClicked(View view) {
        // Is the button now checked?
        boolean checked = ((RadioButton) view).isChecked();

        // Check which radio button was clicked
        switch(view.getId()) {
            case R.id.rb_auto:
                if (checked) {
                    project.setStsCountAutoManual(0);
                    hideOddEvenSelectors();
                }
                break;
            case R.id.rb_manual:
                if (checked) {
                    project.setStsCountAutoManual(1);
                    showOddEvenSelectors();
                }
                break;
        }
    }

    public void onEvenOddBodyRadioButtonClicked(View view) {
        // Is the button now checked?
        boolean checked = ((RadioButton) view).isChecked();

        // Check which radio button was clicked
        switch(view.getId()) {
            case R.id.rb_even_body:
                if (checked)
                    project.setStsCountEvenBody(0);
                    break;
            case R.id.rb_odd_body:
                if (checked)
                    project.setStsCountEvenBody(1);
                    break;
        }
    }

    public void onEvenOddSleeveRadioButtonClicked(View view) {
        // Is the button now checked?
        boolean checked = ((RadioButton) view).isChecked();

        // Check which radio button was clicked
        switch(view.getId()) {
            case R.id.rb_even_sleeve:
                if (checked)
                    project.setStsCountEvenSleeve(0);
                break;
            case R.id.rb_odd_sleeve:
                if (checked)
                    project.setStsCountEvenSleeve(1);
                break;
        }
    }

    public void onNeckShapingRadioButtonClicked(View view) {
        // Is the button now checked?
        boolean checked = ((RadioButton) view).isChecked();

        // Check which radio button was clicked
        switch(view.getId()) {
            case R.id.rb_round:
                if (checked)
                    project.setNeckType("Round");
                break;
            case R.id.rb_vneck:
                if (checked)
                    project.setNeckType("Vneck");
                break;
        }
    }

    public void onShoulderShapingRadioButtonClicked(View view) {
        // Is the button now checked?
        boolean checked = ((RadioButton) view).isChecked();

        // Check which radio button was clicked
        switch(view.getId()) {
            case R.id.rb_straight:
                if (checked)
                    project.setBodyShoulderType("Straight");
                break;
            case R.id.rb_shaped:
                if (checked)
                    project.setBodyShoulderType("Shaped");
                break;
        }
    }

    public void onCropRadioButtonClicked(View view) {
        // Is the button now checked?
        boolean checked = ((RadioButton) view).isChecked();

        // Check which radio button was clicked
        switch(view.getId()) {
            case R.id.rb_cropped:
                if (checked) {
                    project.setCropType("Crop");
                    // Hide the Hip Height
                    showHipHeight(false);
                }
                break;
            case R.id.rb_hourglass:
                if (checked) {
                    project.setCropType("Hourglass");
                    // Show the Hip Height
                    showHipHeight(true);
                }
                break;
        }
    }

    private void showHipHeight(boolean show) {
        boolean imperial = project.isUnitsImperial();
        if (show) {
            ((View) etHipHeight.getParent()).setVisibility(View.VISIBLE);
            if (projType.equals("Single Taper")) {
                ((View) etHips.getParent()).setVisibility(View.VISIBLE);
                ((View) etLenWaistToHip.getParent()).setVisibility(View.VISIBLE);
            }
        } else {
            ((View) etHipHeight.getParent()).setVisibility(View.GONE);
            if (projType.equals("Single Taper")) {
                ((View) etHips.getParent()).setVisibility(View.GONE);
                ((View) etLenWaistToHip.getParent()).setVisibility(View.GONE);
            }

            // Make sure what was entered for hip height before hiding was valid, otherwise reset it
            // Determine if the numbers are between 1 and 36 inches (or the metric equivalent)
            boolean outOfRange;
            if (imperial) {
                outOfRange = roundToThou(Double.parseDouble(etHipHeight.getText().toString())) < 1.0 ||
                        roundToThou(Double.parseDouble(etHipHeight.getText().toString())) > 36.0;
                if (outOfRange) {
                    // Set it to 3.0 inches, the default, so we don't have validation problems
                    project.setBodyHipHeight(3.0);
                }
            } else {
                outOfRange = roundToThou(Double.parseDouble(etHipHeight.getText().toString())) < 2.54 ||
                        roundToThou(Double.parseDouble(etHipHeight.getText().toString())) > 91.44;
                if (outOfRange) {
                    // Set it to 3.0 inches, the default, so we don't have validation problems
                    project.setBodyHipHeight(7.62);
                }
            }
            if (outOfRange) {
                // Reset the Hip Height edittext to the new value as well.
                etHipHeight.setText(Double.toString(roundToThou(project.getBodyHipHeight())));
            }
        }
    }

    private void hideOddEvenSelectors() {
        oddEvenBodyHolder.setVisibility(View.GONE);
        oddEvenSleeveHolder.setVisibility(View.GONE);
    }

    private void showOddEvenSelectors() {
        String spinnerText = spinner.getSelectedItem().toString();
        if (spinnerText.equals("Dropped Shoulder")) {
            oddEvenBodyHolder.setVisibility(View.VISIBLE);
            oddEvenSleeveHolder.setVisibility(View.GONE);
        } else {
            oddEvenBodyHolder.setVisibility(View.VISIBLE);
            oddEvenSleeveHolder.setVisibility(View.VISIBLE);
        }
    }

    private void hideCropRadioGroup(boolean hide) {
        croppedRadioGroupHolder = (LinearLayout) findViewById(R.id.ll_crop_holder);
        if (hide) {
            croppedRadioGroupHolder.setVisibility(View.GONE);
        } else {
            croppedRadioGroupHolder.setVisibility(View.VISIBLE);
        }
    }

    private void setTvUnitsLabels(boolean imperial) {
        // Update our textview text based on metric preference
        if (imperial) {
            // Show inches
            tvStsPerInch.setText(R.string.bm_sw_sts_per_inch);
            tvRowsPerInch.setText(R.string.bm_sw_rows_per_inch);
            tvUnits.setText(R.string.label_meas_units_inch);
        } else {
            // Show CM
            tvStsPerInch.setText(R.string.bm_sw_sts_per_cm);
            tvRowsPerInch.setText(R.string.bm_sw_rows_per_cm);
            tvUnits.setText(R.string.label_meas_units_cm);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1) {
            if(resultCode == Activity.RESULT_OK){
                boolean showMsg = data.getBooleanExtra("showMsg", false);
                if (showMsg) {
                    String errorMsg = data.getStringExtra("errorMsg");
                    Toast.makeText(getApplicationContext(), errorMsg, Toast.LENGTH_LONG).show();
                }
            }
            if (resultCode == Activity.RESULT_CANCELED) {
                // We should do nothing here since we don't need to alert the user of a problem.
            }
        }
    }
}
