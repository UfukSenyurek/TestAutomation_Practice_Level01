package com.UfukS.PROJECT_EXPERIMENTS_n_EXAMPLES;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.Collections;
import java.util.Map;

public class FirstSelenium_02_Test {
    Map<String, String> turkishMonths = Map.ofEntries(
            Map.entry("1", "Ocak"),
            Map.entry("2", "Şubat"),
            Map.entry("3", "Mart"),
            Map.entry("4", "Nisan"),
            Map.entry("5", "Mayıs"),
            Map.entry("6", "Haziran"),
            Map.entry("7", "Temmuz"),
            Map.entry("8", "Ağustos"),
            Map.entry("9", "Eylül"),
            Map.entry("10", "Ekim"),
            Map.entry("11", "Kasım"),
            Map.entry("12", "Aralık")
    );
    private WebDriver driver;
    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }
    @Test
    void pageTitleShouldNotBeEmpty() throws InterruptedException {
        driver.get("https://www.google.com/");
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("random number");
        Thread.sleep(3000);
        searchBox.sendKeys(Keys.ENTER);
        Thread.sleep(3000);
        // --------------------------------------------
        WebElement randomElement = driver.findElement(By.cssSelector(".gws-csf-randomnumber__result"));
        String originalNumber = randomElement.getText();
        System.out.println("====================================");
        System.out.println("Original Random Number: " + originalNumber);
        System.out.println("====================================");
        // --------------------------------------------
        WebElement generateButton = driver.findElement(By.xpath("//*[contains(text(), 'Generate') or contains(text(), 'Oluştur')]"));
        generateButton.click();
        Thread.sleep(2000);
        WebElement resultElement = driver.findElement(By.cssSelector(".gws-csf-randomnumber__result"));
        String generatedNumber = resultElement.getText();
        System.out.println("====================================");
        System.out.println("Generated Random Number1 day : " + generatedNumber);
        System.out.println("====================================");
        Thread.sleep(2000);
        generateButton.click();
        Thread.sleep(2000);
        resultElement = driver.findElement(By.cssSelector(".gws-csf-randomnumber__result"));
        String generatedNumber2 = resultElement.getText();
        System.out.println("====================================");
        System.out.println("Generated Random Number2 months: " + generatedNumber2);
        System.out.println("====================================");
        String monthName = turkishMonths.get(generatedNumber2);
        Thread.sleep(4000);
        WebElement searchBox2 = driver.findElement(By.name("q"));
        searchBox2.clear();
        searchBox2.sendKeys(generatedNumber  + "  " + monthName  + " hangi gun");
        Thread.sleep(3000);
        searchBox2.sendKeys(Keys.ENTER);
        Thread.sleep(5000);
        int targetMonthNumber = 5;
        monthName = turkishMonths.get(targetMonthNumber);
        System.out.println("The selected month is: " + monthName); // Prints "Mayıs"
    }
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}