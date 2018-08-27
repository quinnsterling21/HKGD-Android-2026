package com.shirleypaden.android.handknitgarmentdesign;

import android.app.Application;
import android.content.res.Configuration;

import com.shirleypaden.android.handknitgarmentdesign.database.ProjectsDataSource;

/**
 * Created by johnkennedy on 10/12/17.
 */

public class ApplicationSingleton extends Application {
    private static ApplicationSingleton singleton;
    private ProjectsDataSource projectsDataSource;

    public static ApplicationSingleton getInstance(){
        return singleton;
    }

    /*public ApplicationSingleton() {
        super();
    }*/

    @Override
    public void onCreate() {
        super.onCreate();
        singleton = this;

        setUpDatabase();
    }

    @Override
    public void onTerminate() {
        if (projectsDataSource != null) {
            projectsDataSource.close();
            projectsDataSource = null;
        }
        super.onTerminate();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
    }

    private void setUpDatabase() {
        // Handle setting up database
        projectsDataSource = new ProjectsDataSource(this);
        projectsDataSource.openWriteableDb();
    }

    public ProjectsDataSource getProjectDataSource() {
        if (projectsDataSource == null) {
            setUpDatabase();
        }
        return projectsDataSource;
    }

    public void deleteDb() {
        // TODO - use for testing but remove before release
        this.deleteDatabase("Measurements.db");
    }
}
