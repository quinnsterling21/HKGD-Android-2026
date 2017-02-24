package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.Toast;


public class BodyMeasurementActivity extends AppCompatActivity {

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
    }


}
