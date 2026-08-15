package com.UfukS.automationexercise;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TestCase04_Logout_User {
    private WebDriver driver;
    private WebDriverWait wait;
    private final String userName = "ufukSenyurek";
    private final String userMailName = "ufuksenyurek@outlook.com";
    private final String userMailPassWord = "ufukSenyurek";
    @BeforeEach
    public void setUp() {
        System.out.println("--- TEST CASE : Login_User_with_correct_email_and_password initiating ---");


        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
    }
    @Test
    public void Login_User_with_correct_email_and_password() throws InterruptedException {

        //Use already declared case
         TestCase02_Login_User_with_correct_email_and_password LoginSteps =
                new TestCase02_Login_User_with_correct_email_and_password();
        TestCase02_Login_User_with_correct_email_and_password.driver = driver;
        TestCase02_Login_User_with_correct_email_and_password.wait = wait;

        LoginSteps.Login_User_with_correct_email_and_password();

        // Click 'Logout' button
        WebElement logoutButtonElement = wait.until
                (ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Logout')]")));
        logoutButtonElement.click();


        // Verify Login Page
        WebElement loginHeaderAfterLogout = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='Login to your account']")));
        Assertions.assertTrue(loginHeaderAfterLogout.isDisplayed(), "'Login to your account' text is not visible!");


    }
    @AfterEach
    public void tearDown() {
        // Ensure browser always closes even if the test fails halfway through
        if (driver != null) {
            driver.quit();
            System.out.println("--- TestCase4LogoutTest done. Browser Closed ---");
        }
    }
}