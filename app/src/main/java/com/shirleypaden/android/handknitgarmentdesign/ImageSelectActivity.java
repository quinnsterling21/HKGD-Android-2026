package com.shirleypaden.android.handknitgarmentdesign;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.shirleypaden.android.handknitgarmentdesign.domains.Armhole;
import com.shirleypaden.android.handknitgarmentdesign.domains.BackNeck;
import com.shirleypaden.android.handknitgarmentdesign.domains.DoubleTaperLowerBody;
import com.shirleypaden.android.handknitgarmentdesign.domains.FrontNeck;
import com.shirleypaden.android.handknitgarmentdesign.domains.FrontNeckVneck;
import com.shirleypaden.android.handknitgarmentdesign.domains.LowerBody;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;
import com.shirleypaden.android.handknitgarmentdesign.domains.SingleTaperLowerBody;
import com.shirleypaden.android.handknitgarmentdesign.domains.Sleeve;

public class ImageSelectActivity extends AppCompatActivity {
    public static final String IMAGE_TYPE = "ImageType";
    private static Project project;
    private Button btnSleeve;
    private Button btnArmhole;
    private Button btnBackNeck;
    private Button btnFrontNeck;
    private Button btnDtLowerBody;
    private Button btnStLowerBody;
    private Button btnPlainLowerBody;
    private Armhole armhole;
    private BackNeck backNeck;
    private DoubleTaperLowerBody doubleTaperLowerBody;
    private FrontNeck frontNeck;
    private FrontNeckVneck frontNeckVneck;
    private SingleTaperLowerBody singleTaperLowerBody;
    private Sleeve sleeveCap;
    private LowerBody lowerBody;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_select);
        Toolbar toolbar = (Toolbar) findViewById(R.id.activity_image_select_toolbar);
        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnSleeve = findViewById(R.id.btn_sleeve);
        btnArmhole = findViewById(R.id.btn_armhole);
        btnBackNeck = findViewById(R.id.btn_back_neck);
        btnFrontNeck = findViewById(R.id.btn_front_neck);
        btnDtLowerBody = findViewById(R.id.btn_dt_lower_body);
        btnStLowerBody = findViewById(R.id.btn_st_lower_body);
        btnPlainLowerBody = findViewById(R.id.btn_plain_lower_body);

        Bundle data = getIntent().getExtras();
        if (data != null) {
            project = (Project) data.getParcelable("PROJECT");
            addButtonOnClickListeners();
        } else if (project != null) {
            addButtonOnClickListeners();
        } else {
            goBackToMainActivity();
        }
    }

    private void addButtonOnClickListeners() {
        // Add button click listeners
        btnSleeve.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtra(IMAGE_TYPE, "CAP");
                Bundle bundle = new Bundle();
                bundle.putParcelable("PROJECT", project);
                bundle.putParcelable("CAP", sleeveCap);
                intent.putExtras(bundle);
                startActivity(intent);
            }
        });
        btnArmhole.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("PROJECT", project);
                bundle.putParcelable("ARMHOLE", armhole);
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtras(bundle);
                intent.putExtra(IMAGE_TYPE, "ARMHOLE");
                startActivity(intent);
            }
        });
        btnBackNeck.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("PROJECT", project);
                bundle.putParcelable("NECK_BACK", backNeck);
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtras(bundle);
                intent.putExtra(IMAGE_TYPE, "NECK_BACK");
                startActivity(intent);
            }
        });
        btnFrontNeck.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("PROJECT", project);
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                if (project.getNeckType().equals("Vneck")) {
                    intent.putExtra(IMAGE_TYPE, "V_NECK_FRONT");
                    bundle.putParcelable("V_NECK_FRONT", frontNeckVneck);
                } else {
                    intent.putExtra(IMAGE_TYPE, "NECK_FRONT");
                    bundle.putParcelable("NECK_FRONT", frontNeck);
                }
                intent.putExtras(bundle);
                startActivity(intent);
            }
        });
        btnDtLowerBody.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("PROJECT", project);
                bundle.putParcelable("DTLOWERBODY", doubleTaperLowerBody);
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtras(bundle);
                intent.putExtra(IMAGE_TYPE, "DTLOWERBODY");
                startActivity(intent);
            }
        });
        btnStLowerBody.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("PROJECT", project);
                bundle.putParcelable("STLOWERBODY", singleTaperLowerBody);
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtras(bundle);
                intent.putExtra(IMAGE_TYPE, "STLOWERBODY");
                startActivity(intent);
            }
        });
        btnPlainLowerBody.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("PROJECT", project);
                bundle.putParcelable("PLAINLOWERBODY", lowerBody);
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtras(bundle);
                intent.putExtra(IMAGE_TYPE, "PLAINLOWERBODY");
                startActivity(intent);
            }
        });
    }

    @Override
    public void onRestart() {
        super.onRestart();
        //goBackToMainActivity();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (project == null) {
            goBackToMainActivity();
        } else {
            // Show and hide the correct buttons
            showCorrectButtons();

            // Generate the boolean arrays for the graphics
            generateBooleanGraphicArrays();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            // Respond to the action bar's Up/Home button
            case android.R.id.home:
                Intent returnIntent = new Intent();
                returnIntent.putExtra("showMsg", false);
                setResult(Activity.RESULT_OK, returnIntent);

                finish();
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void goBackToMainActivity() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }

    private void showCorrectButtons() {
        if (project.getProjType().equals("Classic")) {
            btnSleeve.setVisibility(View.VISIBLE);
            btnArmhole.setVisibility(View.VISIBLE);
            btnBackNeck.setVisibility(View.VISIBLE);
            btnFrontNeck.setVisibility(View.VISIBLE);
            btnDtLowerBody.setVisibility(View.GONE);
            btnStLowerBody.setVisibility(View.GONE);
            btnPlainLowerBody.setVisibility(View.VISIBLE);
        } else if (project.getProjType().equals("Single Taper")) {
            btnSleeve.setVisibility(View.VISIBLE);
            btnArmhole.setVisibility(View.VISIBLE);
            btnBackNeck.setVisibility(View.VISIBLE);
            btnFrontNeck.setVisibility(View.VISIBLE);
            btnDtLowerBody.setVisibility(View.GONE);
            btnStLowerBody.setVisibility(View.VISIBLE);
            btnPlainLowerBody.setVisibility(View.GONE);
        } else if (project.getProjType().equals("Double Taper")) {
            btnSleeve.setVisibility(View.VISIBLE);
            btnArmhole.setVisibility(View.VISIBLE);
            btnBackNeck.setVisibility(View.VISIBLE);
            btnFrontNeck.setVisibility(View.VISIBLE);
            btnDtLowerBody.setVisibility(View.VISIBLE);
            btnStLowerBody.setVisibility(View.GONE);
            btnPlainLowerBody.setVisibility(View.GONE);
        } else if (project.getProjType().equals("Dropped Shoulder")) {
            btnSleeve.setVisibility(View.VISIBLE);
            btnArmhole.setVisibility(View.GONE);
            btnBackNeck.setVisibility(View.VISIBLE);
            btnFrontNeck.setVisibility(View.VISIBLE);
            btnDtLowerBody.setVisibility(View.GONE);
            btnStLowerBody.setVisibility(View.GONE);
            btnPlainLowerBody.setVisibility(View.VISIBLE);
        }
    }

    private void generateBooleanGraphicArrays() {

        try {
            boolean roundNeck = project.getNeckType().equals("Round");

            if (project.getProjType().equals("Classic")) {
                armhole = new Armhole(project);
                backNeck = new BackNeck(project);
                if (roundNeck) {
                    frontNeck = new FrontNeck(project);
                } else {
                    frontNeckVneck = new FrontNeckVneck(project);
                }
                lowerBody = new LowerBody(project);
                sleeveCap = new Sleeve(project);
            } else if (project.getProjType().equals("Single Taper")) {
                armhole = new Armhole(project);
                backNeck = new BackNeck(project);
                if (roundNeck) {
                    frontNeck = new FrontNeck(project);
                } else {
                    frontNeckVneck = new FrontNeckVneck(project);
                }
                singleTaperLowerBody = new SingleTaperLowerBody(project);
                sleeveCap = new Sleeve(project);
            } else if (project.getProjType().equals("Double Taper")) {
                armhole = new Armhole(project);
                backNeck = new BackNeck(project);
                doubleTaperLowerBody = new DoubleTaperLowerBody(project);
                if (roundNeck) {
                    frontNeck = new FrontNeck(project);
                } else {
                    frontNeckVneck = new FrontNeckVneck(project);
                }
                sleeveCap = new Sleeve(project);
            } else if (project.getProjType().equals("Dropped Shoulder")) {
                backNeck = new BackNeck(project);
                if (roundNeck) {
                    frontNeck = new FrontNeck(project);
                } else {
                    frontNeckVneck = new FrontNeckVneck(project);
                }
                lowerBody = new LowerBody(project);
                sleeveCap = new Sleeve(project);
            }
        } catch (Exception e) {
            Intent returnIntent = new Intent();
            String errorMsg = "There is a problem creating the patterns from your inputs. Please double check your measurements.";
            returnIntent.putExtra("showMsg", true);
            returnIntent.putExtra("errorMsg", errorMsg);
            setResult(Activity.RESULT_OK, returnIntent);
            //setResult(Activity.RESULT_CANCELED, returnIntent);
            finish();
        }
    }
}
