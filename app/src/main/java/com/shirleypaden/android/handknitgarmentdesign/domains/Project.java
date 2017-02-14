package com.shirleypaden.android.handknitgarmentdesign.domains;

import java.util.Date;

/**
 * Created by johnkennedy on 2/14/17.
 */

public class Project {
    private String name;
    private String desc;
    private Date created;
    private Date modified;

    public Project(String name, String desc, Date created, Date modified) {
        this.name = name;
        this.desc = desc;
        this.created = created;
        this.modified = modified;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public Date getModified() {
        return modified;
    }

    public void setModified(Date modified) {
        this.modified = modified;
    }
}
