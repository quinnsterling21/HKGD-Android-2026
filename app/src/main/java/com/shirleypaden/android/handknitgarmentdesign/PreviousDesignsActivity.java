package com.shirleypaden.android.handknitgarmentdesign;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.Toast;

import com.shirleypaden.android.handknitgarmentdesign.adapters.MainProjectsAdapter;
import com.shirleypaden.android.handknitgarmentdesign.adapters.RecyclerItemClickListener;
import com.shirleypaden.android.handknitgarmentdesign.database.ProjectsDataSource;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;

import java.util.ArrayList;

public class PreviousDesignsActivity extends AppCompatActivity {
    private static ApplicationSingleton app;
    private ArrayList<Project> allProjects;
    private ProjectsDataSource projectsDataSource;
    private RecyclerView mRecyclerView;
    private RecyclerView.Adapter mAdapter;
    private RecyclerView.LayoutManager mLayoutManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous_designs);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_prev_designs);
        setSupportActionBar(toolbar);

        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToNewDesActivity();
            }
        });

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Get database
        app = ApplicationSingleton.getInstance();
        projectsDataSource = app.getProjectDataSource();

        allProjects = projectsDataSource.getAllProjects();

        // add recyclerview
        mRecyclerView = (RecyclerView) findViewById(R.id.prev_projects_recycler_view);

        // use this setting to improve performance if you know that changes
        // in content do not change the layout size of the RecyclerView
        mRecyclerView.setHasFixedSize(false);

        // use a linear layout manager
        mLayoutManager = new LinearLayoutManager(this);
        mRecyclerView.setLayoutManager(mLayoutManager);

        // specify the adapter
        mAdapter = new MainProjectsAdapter(allProjects);
        mRecyclerView.setAdapter(mAdapter);
        mRecyclerView.addOnItemTouchListener(new RecyclerItemClickListener(this, mRecyclerView,
                new RecyclerItemClickListener.OnItemClickListener() {
                    @Override
                    public void onItemClick(View view, int position) {
                        Toast.makeText(getBaseContext(), "Click on item " + position + "!",
                                Toast.LENGTH_SHORT).show();
                        goToMeasurementActivity(false, allProjects.get(position).getProjId());
                    }
                    @Override
                    public void onLongItemClick(View view, int position) {
                        // Use this to allow deleting of project
                        Toast.makeText(getBaseContext(), "Long click on item " + position + "!",
                                Toast.LENGTH_SHORT).show();
                        Dialog dialog = createDialog(allProjects.get(position).getProjId(),
                                allProjects.get(position).getProjName());
                        dialog.show();
                    }
                }
        ));
    }

    public void goToMeasurementActivity(boolean newProject, Long projId) {
        // TODO - need to handle what happens if we are going to a new project, i.e. create an empty project for user to modify
        Intent intent = new Intent(this, BodyMeasurementActivity.class);
        intent.putExtra("newProject", newProject);
        intent.putExtra("projId", projId);
        startActivity(intent);
    }

    @Override
    protected void onDestroy() {
        //projectsDataSource.close();
        super.onDestroy();
    }

    private void goToNewDesActivity() {
        Intent intent = new Intent(this, BodyMeasurementActivity.class);
        intent.putExtra("newProject", true);
        intent.putExtra("projId", -1);
        startActivity(intent);
    }

    public Dialog createDialog(final Long projId, final String projName) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        // Set the dialog title
        builder.setTitle("Delete Project?")
                // Specify the list array, the items to be selected by default (null for none),
                // and the listener through which to receive callbacks when items are selected
                .setMessage("Would you like to delete: " + projName + "? This cannot be undone.")
                // Set the action buttons
                .setPositiveButton("Delete", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int id) {
                        // User clicked OK, so delete project
                        projectsDataSource.deleteProject(projId);

                        // refresh adapter to show project is gone
                        allProjects = projectsDataSource.getAllProjects();
                        mAdapter = new MainProjectsAdapter(allProjects);
                        mRecyclerView.setAdapter(mAdapter);
                    }
                })
                .setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int id) {
                        // Dismiss dialog
                    }
                });
        return builder.create();
    }
}
