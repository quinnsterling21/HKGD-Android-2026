package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Bundle;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.text.Html;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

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
    private CheckBox checkBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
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

        // Get database
        //projectsDataSource = new ProjectsDataSource(this);
        //projectsDataSource.openWriteableDb();
        app = ApplicationSingleton.getInstance();
        projectsDataSource = app.getProjectDataSource();
        if (testFlag) {
            //app.deleteDb();
            //app.setUpDbForTesting();
        }

        // Load shared prefs for metric option
        final Context context = this;
        SharedPreferences metricPref = context.getSharedPreferences(
                getString(R.string.metric_preference_file_key), Context.MODE_PRIVATE);
        boolean show_metric = metricPref.getBoolean(getString(R.string.saved_metric_pref_key), false);
        final SharedPreferences.Editor editor = metricPref.edit();

        // Find our checkbox and check it if the user previously selected metric
        checkBox = (CheckBox) findViewById(R.id.metric_checkbox);
        checkBox.setChecked(show_metric);
        // And add our onclicklistener
        checkBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (checkBox.isChecked()) {
                    // Checkbox is checked, so write this to shared prefs
                    editor.putBoolean(getString(R.string.saved_metric_pref_key), true);
                    editor.apply();
                }
                else {
                    // Unchecked
                    // Write this to shared prefs
                    editor.putBoolean(getString(R.string.saved_metric_pref_key), false);
                    editor.apply();
                }
            }
        });

        /* Something for a future update possibly:
        *  If we want to autodetect whether the user should default to metric or imperial (on the
        *  first run of the app only), we can use the class that we added, and detect which to use
        *  with the following statement:
        *
        *  if (UnitLocale.getDefault() == UnitLocale.Imperial) convertToimperial();
        *
        *  */
    }

    @Override
    protected void onDestroy() {
        //projectsDataSource.close();
        super.onDestroy();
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
            Intent intent = new Intent(this, AboutActivity.class);
            startActivity(intent);
        } else if (id == R.id.nav_book) {
            // Go to the book activity
            Intent intent = new Intent(this, BookActivity.class);
            startActivity(intent);
        } else if (id == R.id.nav_website) {
            // Open the browser to Shirley's website
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://www.shirleypaden.com/"));
            startActivity(browserIntent);
        } else if (id == R.id.nav_share) {
            // Create email with link to app
            sendShareMail();
        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

    private void sendShareMail() {
        String emailBody = "Check out Shirley Paden's Handknit Garment Design app: \n\n\n";
        String playStoreUrl = "http://play.google.com/store/apps/details?id=com.shirleypaden.android.handknitgarmentdesign";
        playStoreUrl = "<br><br><a href=\"" + playStoreUrl + "\">" + playStoreUrl + "</a>";

        emailBody = emailBody + playStoreUrl;
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("message/rfc822");
        //i.putExtra(Intent.EXTRA_EMAIL  , new String[]{"shirley@shirleypaden.com"});
        i.putExtra(Intent.EXTRA_SUBJECT, "Shirley Paden's Handknit Garment Design app");
        //i.putExtra(Intent.EXTRA_TEXT   , emailBody);
        i.putExtra(Intent.EXTRA_TEXT, Html.fromHtml(emailBody));
        try {
            startActivity(Intent.createChooser(i, "Choose email client to send message..."));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(MainActivity.this, "There are no email clients installed.", Toast.LENGTH_SHORT).show();
        }
    }
}
