package com.maven;



import org.testng.TestNG;

public class TestRunner {

    public static void main(String[] args) {

        TestNG testng = new TestNG();

        // Run specific test classes
        Class[] testClasses = new Class[] {
        		LaunchMercuryTours.class,
        };

        testng.setTestClasses(testClasses);
        testng.run();
    }
}
