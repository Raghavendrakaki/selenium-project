package com.maven;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchMercuryToursTest {

	@Test
    public static void myTest() throws InterruptedException {

        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        // Selenium 4 implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();

        driver.get("http://demo.guru99.com/test/newtours/index.php");

        String expectedTitle = "Welcome: Mercury Tours";
        String actualTitle = driver.getTitle();

        if (actualTitle.equalsIgnoreCase(expectedTitle)) {
            System.out.println("Title matched");
        } else {
            System.out.println("Title not matched");
        }

        String tagName = driver.findElement(By.xpath("//input[@name='userName']")).getTagName();
        System.out.println("Tagname : " + tagName);

        driver.findElement(By.xpath("//input[@name='userName']")).sendKeys("Nlurm");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("123welcome");

        Thread.sleep(5000);

        driver.findElement(By.xpath("//input[@name='submit']")).click();

        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.findElement(By.xpath("//a[@href='index.php']")).getText());

        Thread.sleep(5000);

        driver.quit();
    }
}