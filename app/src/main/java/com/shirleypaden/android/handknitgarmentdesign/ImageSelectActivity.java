package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.Button;

import com.shirleypaden.android.handknitgarmentdesign.domains.Project;

public class ImageSelectActivity extends AppCompatActivity {
    public static final String IMAGE_TYPE = "ImageType";
    private static Project project;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_select);
        Toolbar toolbar = (Toolbar) findViewById(R.id.activity_image_select_toolbar);
        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        Bundle data = getIntent().getExtras();
        if (data != null) {
            project = (Project) data.getParcelable("PROJECT");
        }

        final Button btnCap = (Button) findViewById(R.id.btn_sleeve_cap);
        final Button btnArmhole = (Button) findViewById(R.id.btn_armhole);
        final Button btnBackNeck = (Button) findViewById(R.id.btn_back_neck);
        final Button btnFrontNeck = (Button) findViewById(R.id.btn_front_neck);
        final Button btnDtLowerBody = (Button) findViewById(R.id.btn_dt_lower_body);

        // Add button click listeners
        btnCap.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtra(IMAGE_TYPE, "CAP");
                Bundle bundle = new Bundle();
                bundle.putParcelable("PROJECT", project);
                intent.putExtras(bundle);
                startActivity(intent);
            }
        });
        btnArmhole.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("PROJECT", project);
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
                intent.putExtras(bundle);
                intent.putExtra(IMAGE_TYPE, "NECK_FRONT");
                startActivity(intent);
            }
        });
        btnDtLowerBody.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("PROJECT", project);
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtras(bundle);
                intent.putExtra(IMAGE_TYPE, "DTLOWERBODY");
                startActivity(intent);
            }
        });
    }

}
