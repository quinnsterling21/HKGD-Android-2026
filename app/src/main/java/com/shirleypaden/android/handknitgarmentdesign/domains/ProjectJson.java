package com.shirleypaden.android.handknitgarmentdesign.domains;

import org.json.JSONException;
import org.json.JSONObject;

public class ProjectJson {
    private Project project;
    private boolean show_metric;

    public ProjectJson(Project project, boolean show_metric) {
        this.project = project;
        this.show_metric = show_metric;
    }

    public String getProjectJson() {
        JSONObject json = new JSONObject();
        try {
            json.put("Name", project.getProjName());
            json.put("Desc", project.getProjDetail());
            json.put("Type", project.getProjType());
            json.put("isMetric", show_metric);
            json.put("stsCountAuto", project.getStsCountAutoManual());
            json.put("stsBodyEven", project.getStsCountEvenBody());
            json.put("stsSleeveEven", project.getStsCountEvenSleeve());
            json.put("neckType", project.getNeckType());
            json.put("shoulderType", project.getBodyShoulderType());
            json.put("cropType", project.getCropType());
            json.put("stsPerInch", project.getSwStsPerInch());
            json.put("rowsPerInch", project.getSwRowsPerInch());
            json.put("selvedgeSts", project.getSwSelvedgeSts());
            json.put("shoulderWidth", project.getBodyShoulderWidth());
            json.put("bust", project.getBodyChestBust());
            json.put("bustEase", project.getBodyChestBustEase());
            json.put("armholeDepth", project.getBodyArmholeDepth());
            json.put("armholeDepthEase", project.getBodyArmholeDepthEase());
            json.put("waist", project.getBodyWaist());
            json.put("waistEase", project.getBodyWaistEase());
            json.put("hips", project.getBodyHips());
            json.put("hipsEase", project.getBodyHipsEase());
            json.put("neckDepth", project.getBodyNeckDepth());
            json.put("upperArm", project.getBodyUpperArm());
            json.put("upperArmEase", project.getBodyUpperArmEase());
            json.put("waistToUnderarm", project.getBodyLenWaistToUnderarm());
            json.put("hipToWaist", project.getBodyLenWaistToHip());
            json.put("hipHeight", project.getBodyHipHeight());
            return json.toString(2);
        } catch (JSONException je) {
            return "Error creating JSON.";
        }
    }
}
