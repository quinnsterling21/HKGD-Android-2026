package com.shirleypaden.android.handknitgarmentdesign.domains;

/**
 * Created by johnkennedy on 2/14/17.
 */

public class Project {
    private String projName;
    private String projDetail;
    private Long projCreated; // Unix time
    private Long projModified; // Unix time

    public Project(String projName, String projDetail, Long projCreated, Long projModified) {
        this.projName = projName;
        this.projDetail = projDetail;
        this.projCreated = projCreated;
        this.projModified = projModified;
    }

    public String getProjName() {
        return projName;
    }

    public void setProjName(String projName) {
        this.projName = projName;
    }

    public String getProjDetail() {
        return projDetail;
    }

    public void setProjDetail(String projDetail) {
        this.projDetail = projDetail;
    }

    public Long getProjCreated() {
        return projCreated;
    }

    public void setProjCreated(Long projCreated) {
        this.projCreated = projCreated;
    }

    public Long getProjModified() {
        return projModified;
    }

    public void setProjModified(Long projModified) {
        this.projModified = projModified;
    }
}
