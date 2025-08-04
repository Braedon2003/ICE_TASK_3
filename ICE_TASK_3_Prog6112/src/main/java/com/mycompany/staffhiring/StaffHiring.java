/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.staffhiring;

public class StaffHiring extends Staff {

    public StaffHiring(int staffNums, String location) {
        super(staffNums, location);
    }

    @Override
    public String getStaffHiringProcess() {
        if (staffNums < 20) {
            return "Yes, hiring needed.";
        } else {
            return "No hiring needed.";
        }
    }
}
