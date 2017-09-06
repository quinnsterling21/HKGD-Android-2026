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

        Bundle data = getIntent().getExtras();
        bodyMeasurement = (BodyMeasurement) data.getParcelable("BODYMEASUREMENT");
        swatch = (Swatch) data.getParcelable("SWATCH");

        final Button button = (Button) findViewById(R.id.button1);
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(getBaseContext(), ImageDisplayActivity.class);
                intent.putExtra(IMAGE_TYPE, "SLEEVECAP");
                Bundle bundle = new Bundle();
                bundle.putParcelable("BODYMEASUREMENT", bodyMeasurement);
                bundle.putParcelable("SWATCH", swatch);
                intent.putExtras(bundle);
                startActivity(intent);
            }
        });
    }

}
