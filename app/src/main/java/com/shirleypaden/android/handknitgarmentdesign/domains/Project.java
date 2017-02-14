package com.shirleypaden.android.handknitgarmentdesign.domains;

import java.util.Date;

/**
 * Created by johnkennedy on 2/14/17.
 */

public class Project {
    private String projName;
    private String projDetail;
    private Date projCreated;
    private Date projModified;

    public Project(String projName, String projDetail, Date projCreated, Date projModified) {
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

    public Date getProjCreated() {
        return projCreated;
    }

    public void setProjCreated(Date projCreated) {
        this.projCreated = projCreated;
    }

    public Date getProjModified() {
        return projModified;
    }

    public void setProjModified(Date projModified) {
        this.projModified = projModified;
    }
}
