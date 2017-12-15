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

    public void setUpDbForTesting() {
        // TODO - use for testing but remove before release
        int i;
        for (i = 1; i < 5; i++) {
            projectsDataSource.createProject("Project " + i + " name", "Project " + i + " detail",
                    "classic_body", (double) i, (double) i, i * 2, Double.valueOf(i),
                    Double.valueOf(i), Double.valueOf(i),
                    0d, 0d, 0d, 0d,
                    0d, 0d, 0d, 0d, 0d,
                    0d, 0d, 0d, 0d,
                    0d, 0d, 0d, 0d,
                    0d, 0d, 0d,
                    0d, 0d, 0d, 0d,
                    0d, 0d, 0d,
                    0d, 0d, 0d,
                    0d, 0d,
                    0d, 0d,
                    0d, 0d);
        }

        // Project 6 - classic body values
        projectsDataSource.createProject("Classic body", "Values for the classic body",
                "classic_body", 5.0, 6.0, 2, 13.5,
                0d, 33d,
                2d, 8.25, 0d, 9.25d,
                0d, 0d, 0d, 0d, 0d,
                0d, 0d, 3.67d, 0d,
                0d, 0d, 0d, 0d,
                0d, 0d, 0d,
                0d, 0d, 0d, 0d,
                0d, 0d, 0d,
                0d, 0d, 0d,
                0d, 0d,
                0d, 0d,
                0d, 0d);

        // Project 7 - classic body values for testing sleeve cap
        projectsDataSource.createProject("Classic body", "For testing sleeve cap",
                "classic_body", 5.5, 7.5, 2, 14d,
                0d, 34d,
                2d, 7.0, 0d, 9.25d,
                0d, 0d, 0d, 0d, 0d,
                0d, 0d, 3.67d, 0d,
                0d, 0d, 0d, 0d,
                0d, 0d, 0d,
                0d, 14d, 0d, 0d,
                0d, 0d, 0d,
                0d, 0d, 0d,
                0d, 0d,
                0d, 0d,
                0d, 0d);
    }
}
