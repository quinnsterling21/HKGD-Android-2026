package com.shirleypaden.android.handknitgarmentdesign;

import android.app.Application;
import android.content.res.Configuration;

/**
 * Created by johnkennedy on 10/12/17.
 */

public class ApplicationSingleton extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
    }

    @Override
    public void onTerminate() {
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
}
