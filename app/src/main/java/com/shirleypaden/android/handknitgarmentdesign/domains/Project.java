package com.shirleypaden.android.handknitgarmentdesign.domains;

/**
 * Created by johnkennedy on 2/14/17.
 */

public class Project {
    private Long projId;
    private String projName;
    private String projDetail;
    private String projType;
    private Long projCreated; // Unix time
    private Long projModified; // Unix time

    public Project(Long projId, String projName, String projDetail, String projType,
                   Long projCreated, Long projModified) {
        this.projId = projId;
        this.projName = projName;
        this.projType = projType;
        this.projDetail = projDetail;
        this.projCreated = projCreated;
        this.projModified = projModified;
    }

    @Override
    public String toString() {
        return this.projName + " | " + this.projDetail + " | " + this.projType;
    }

    public Long getProjId() {
        return projId;
    }

    public void setProjId(Long projId) {
        this.projId = projId;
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

    public String getProjType() {
        return projType;
    }

    public void setProjType(String projType) {
        this.projType = projType;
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
