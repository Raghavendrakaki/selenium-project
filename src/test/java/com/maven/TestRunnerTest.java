package com.maven;



import org.testng.TestNG;

public class TestRunnerTest {

    public static void main(String[] args) {

        TestNG testng = new TestNG();

        // Run specific test classes
        Class[] testClasses = new Class[] {
        		LaunchMercuryToursTest.class,
        };

        testng.setTestClasses(testClasses);
        testng.run();
    }
}
