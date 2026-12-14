package com.example.employeeProjects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testEmployeeId() {
        int employeeId = 101;
        assertEquals(101, employeeId);
    }

    @Test
    public void testEmployeeName() {
        String employeeName = "Madhu";
        assertEquals("Madhu", employeeName);
    }

    @Test
    public void testMonthlySalary() {
        double salary = 30000;
        assertEquals(30000, salary);
    }

    @Test
    public void testAnnualSalary() {
        double monthlySalary = 30000;
        double annualSalary = monthlySalary * 12;

        assertEquals(360000, annualSalary);
    }

    @Test
    public void testAppCreation() {
        App app = new App();
        assertNotNull(app);
    }
}