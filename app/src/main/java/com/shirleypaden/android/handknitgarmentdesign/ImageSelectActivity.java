package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.Button;

import com.shirleypaden.android.handknitgarmentdesign.domains.BodyMeasurement;
import com.shirleypaden.android.handknitgarmentdesign.domains.Swatch;

public class ImageSelectActivity extends AppCompatActivity {
    public static final String IMAGE_TYPE = "ImageType";
    private static BodyMeasurement bodyMeasurement;
    private static Swatch swatch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_select);
        Toolbar toolbar = (Toolbar) findViewById(R.id.activity_image_select_toolbar);
        setSupportActionBar(toolbar);

        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
            }
        });

        Bundle data = getIntent().getExtras();
        if (data != null) {
            bodyMeasurement = (BodyMeasurement) data.getParcelable("BODYMEASUREMENT");
            swatch = (Swatch) data.getParcelable("SWATCH");
        }

        final Button btnCap = (Button) findViewById(R.id.btn_sleeve_cap);
        final Button btnArmhole = (Button) findViewById(R.id.btn_armhole);
        final Button btnBackNeck = (Button) findViewById(R.id.btn_back_neck);
        final Button btnFrontNeck = (Button) findViewById(R.id.btn_front_neck);

        // Add button click listeners
        btnCap.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtra(IMAGE_TYPE, "CAP");
                Bundle bundle = new Bundle();
                bundle.putParcelable("BODYMEASUREMENT", bodyMeasurement);
                bundle.putParcelable("SWATCH", swatch);
                intent.putExtras(bundle);
                startActivity(intent);
            }
        });
        btnArmhole.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("BODYMEASUREMENT", bodyMeasurement);
                bundle.putParcelable("SWATCH", swatch);
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtras(bundle);
                intent.putExtra(IMAGE_TYPE, "ARMHOLE");
                startActivity(intent);
            }
        });
        btnBackNeck.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("BODYMEASUREMENT", bodyMeasurement);
                bundle.putParcelable("SWATCH", swatch);
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtras(bundle);
                intent.putExtra(IMAGE_TYPE, "NECK_BACK");
                startActivity(intent);
            }
        });
        btnFrontNeck.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("BODYMEASUREMENT", bodyMeasurement);
                bundle.putParcelable("SWATCH", swatch);
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtras(bundle);
                intent.putExtra(IMAGE_TYPE, "NECK_FRONT");
                startActivity(intent);
            }
        });
    }

}
