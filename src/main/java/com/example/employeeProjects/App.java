package com.example.employeeProjects;

public class App {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Management System");

        int employeeId = 101;
        String employeeName = "Madhu";
        double monthlySalary = 30000;

        double annualSalary = monthlySalary * 12;

        System.out.println("-----------------------------");
        System.out.println("Employee Details");
        System.out.println("-----------------------------");

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Monthly Salary: Rs. " + monthlySalary);
        System.out.println("Annual Salary: Rs. " + annualSalary);

        System.out.println("-----------------------------");
        System.out.println("Employee Details Displayed Successfully!");
    }
}