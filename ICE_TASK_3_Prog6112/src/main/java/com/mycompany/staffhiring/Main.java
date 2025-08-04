package com.mycompany.staffhiring;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the store location: ");
        String location = scanner.nextLine();

        System.out.print("Enter the current number of staff: ");
        int currentStaff = scanner.nextInt();

        StaffHiring report = new StaffHiring(currentStaff, location);

        System.out.println("\nStaff Hiring Report");
        System.out.println("-----------------------");
        System.out.println("Location: " + report.getLocation());
        System.out.println("Current Staff: " + report.getStaffNums());
        System.out.println("Hiring Decision: " + report.getStaffHiringProcess());
    }
}
