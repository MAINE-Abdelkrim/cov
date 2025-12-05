package com.mooriIt.covoitapp;

import android.app.Application;
import org.osmdroid.config.Configuration;

public class CovoitApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Initialize osmdroid configuration
        Configuration.getInstance().setUserAgentValue(getPackageName());
    }
}
