package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.shirleypaden.android.handknitgarmentdesign.database.ProjectsDataSource;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private ArrayList<Project> allProjects;
    private static ApplicationSingleton app;
    private ProjectsDataSource projectsDataSource;
    private RecyclerView mRecyclerView;
    private RecyclerView.Adapter mAdapter;
    private RecyclerView.LayoutManager mLayoutManager;
    private boolean testFlag = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = (Toolbar) findViewById(R.id.activity_main_toolbar);
        setSupportActionBar(toolbar);

        ImageView aboutTile = (ImageView) findViewById(R.id.iv_main_about);
        LinearLayout prevDesignsTile = (LinearLayout) findViewById(R.id.previous_designs_tile);
        LinearLayout newDesignsTile = (LinearLayout) findViewById(R.id.new_designs_tile);
        ImageView bookTile = (ImageView) findViewById(R.id.iv_main_book);

        aboutTile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToAboutActivity();
            }
        });

        prevDesignsTile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToPrevDesActivity();
            }
        });

        newDesignsTile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToNewDesActivity();
            }
        });

        bookTile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToBookActivity();
            }
        });

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        // TODO - use for testing but remove before release
        if (testFlag) {this.deleteDatabase("Measurements.db");}

        // Get database
        //projectsDataSource = new ProjectsDataSource(this);
        //projectsDataSource.openWriteableDb();
        app = ApplicationSingleton.getInstance();
        projectsDataSource = app.getProjectDataSource();

        // TODO - use for testing but remove before release
        if (testFlag) {setUpDbForTesting();}

        //ArrayList<Project> allProjects = new ArrayList<Project>();
        // TODO - move the below to the previous designs activity
        /*allProjects = projectsDataSource.getAllProjects();

        // add recyclerview
        mRecyclerView = (RecyclerView) findViewById(R.id.main_projects_recycler_view);

        // use this setting to improve performance if you know that changes
        // in content do not change the layout size of the RecyclerView
        mRecyclerView.setHasFixedSize(true);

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
                        Toast.makeText(getBaseContext(), "Long click on item " + position + "!",
                                Toast.LENGTH_SHORT).show();
                    }
                }
        ));*/
    }

    @Override
    protected void onDestroy() {
        //projectsDataSource.close();
        super.onDestroy();
    }

    private void setUpDbForTesting() {
        int i;
        for (i = 1; i < 5; i++) {
            projectsDataSource.createProject("Project " + i + " name", "Project " + i + " detail",
                    "classic_body");
            //projectsDataSource.createProject("second project name", "second project detail");
            //projectsDataSource.createProject("third project name", "third project detail");
            projectsDataSource.createSwatch((double) i, (double) i, i * 2, Long.valueOf(i));
            //projectsDataSource.createSwatch(2, 2, 4, 2L);
            //projectsDataSource.createSwatch(3, 3, 6, 3L);
            projectsDataSource.createBodyMeasurement(Long.valueOf(i), Double.valueOf(i),
                    Double.valueOf(i), Double.valueOf(i),
                    0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d,
                    0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d);
            //projectsDataSource.createBodyMeasurement(2L, 2d, 2d, 2d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d,
            //        0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d);
            //projectsDataSource.createBodyMeasurement(3L, 3d, 3d, 3d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d,
            //        0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d);
            //projectsDataSource.deleteWholeProject(1L);
        }

        // Project 6 - classic body values
        projectsDataSource.createProject("Classic body", "Values for the classic body",
                "classic_body");
        projectsDataSource.createSwatch(5.0, 6.0, 2, Long.valueOf(i));
        projectsDataSource.createBodyMeasurement(Long.valueOf(i), 13.5, 0d, 33d,
                2d, 8.25, 0d, 9.25d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 3.67d, 0d,
                0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d);

        // Project 7 - classic body values for testing sleeve cap
        projectsDataSource.createProject("Classic body", "For testing sleeve cap",
                "classic_body");
        projectsDataSource.createSwatch(5.5, 7.5, 2, Long.valueOf(i + 1));
        projectsDataSource.createBodyMeasurement(Long.valueOf(i + 1), 14d, 0d, 34d,
                2d, 7.0, 0d, 9.25d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 3.67d, 0d,
                0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 14d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d, 0d);

    }

    /*public void goToMeasurementActivity(boolean newProject, Long projId) {
        // TODO - need to handle what happens if we are going to a new project, i.e. create an empty project for user to modify
        Intent intent = new Intent(this, BodyMeasurementActivity.class);
        intent.putExtra("newProject", newProject);
        intent.putExtra("projId", projId);
        startActivity(intent);
    }*/

    private void goToPrevDesActivity() {
        // TODO - need to handle what happens if we are going to a new project, i.e. create an empty project for user to modify
        Intent intent = new Intent(this, PreviousDesignsActivity.class);
        startActivity(intent);
    }

    private void goToNewDesActivity() {
        // TODO - need to handle what happens if we are going to a new project, i.e. create an empty project for user to modify
        Intent intent = new Intent(this, BodyMeasurementActivity.class);
        intent.putExtra("newProject", true);
        intent.putExtra("projId", -1L);
        startActivity(intent);
    }

    private void goToBookActivity() {
        Intent intent = new Intent(this, BookActivity.class);
        startActivity(intent);
    }

    private void goToAboutActivity() {
        Intent intent = new Intent(this, AboutActivity.class);
        startActivity(intent);
    }

    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        return false;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();

        if (id == R.id.nav_about) {
            Log.i("Nav menu", "Clicked about page link");
            Intent intent = new Intent(this, AboutActivity.class);
            startActivity(intent);
        } else if (id == R.id.nav_book) {
            // Go to the book activity
            Log.i("Nav menu", "Clicked book page link");
            Intent intent = new Intent(this, BookActivity.class);
            startActivity(intent);
        } else if (id == R.id.nav_website) {
            // Open the browser to Shirley's website
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://www.shirleypaden.com/"));
            startActivity(browserIntent);
        } else if (id == R.id.nav_share) {

        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }
}
