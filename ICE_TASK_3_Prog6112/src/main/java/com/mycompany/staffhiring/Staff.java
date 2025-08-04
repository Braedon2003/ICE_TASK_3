

package com.mycompany.staffhiring;

public abstract class Staff implements iStaff {

    protected int staffNums;
    protected String location;

    public Staff(int staffNums, String location) {
        this.staffNums = staffNums;
        this.location = location;
    }

    @Override
    public int getStaffNums() {
        return staffNums;
    }

    @Override
    public String getLocation() {
        return location;
    }

    public void setStaffNums(int staffNums) {
        this.staffNums = staffNums;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}

