package com.UfukS.automationexercise;

import com.GLOBAL_ENUM.UserCredential_Gender;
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

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Locale;

public class TestCase01_Register_User {
    public static boolean createRandomUserCredit=true;
    private static Date theDateNow ;
    public static WebDriver driver;
    public static WebDriverWait wait;
    public static UserCredential_Gender userGender = UserCredential_Gender.MALE ;
    public static String userName = "ufuk_test001"; // Name
    public static String userMailName = "ufuk_test001_@gmail.com"; // email
    public static String userMailPassWord = "ufukSenyurek"; //Password
    public static Date userTheDateOfBirth ;


    //TO-DO other reusable case classes will get this tpe aswell e.g.
    public void OutCallSetup(WebDriver Driver, WebDriverWait Wait , boolean CreateRandomUserCredit) throws ParseException {
        driver = Driver;
        wait = Wait;
        createRandomUserCredit = CreateRandomUserCredit;

        SharedSetup();

    }
    public void SharedSetup() throws ParseException {

        theDateNow = new Date();
        userTheDateOfBirth= new SimpleDateFormat("yyyyMMdd", Locale.ROOT).parse("19900101") ;
        getUserSignUpCredit(createRandomUserCredit);

    }
    // TO-DO this will be moved to a helper class and remade in a reUsableForm
    public void getUserSignUpCredit(boolean CreateRandomUserCredit) {

         if (CreateRandomUserCredit)
         {
             String DateString = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT).format(theDateNow) ;
         }
         else {
             //Get it from some data file
         }

    }


    @BeforeEach
    public void setUp() throws ParseException {
        System.out.println("--- TEST CASE : Login_User_with_correct_email_and_password initiating ---");


        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        //-----------------------------------------------------
        SharedSetup();

    }

    @Test
    public void Login_User_with_correct_email_and_password() throws InterruptedException {

        // Get Home page
        driver.get("http://automationexercise.com");
        System.out.println(" http://automationexercise.com sayfasi aciliyor" );
        System.out.println(" Pagetitle / Sayfa Basligi : " + driver.getTitle());
        // Verify Home Page
        WebElement homeLogo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//img[@alt='Website for automation practice']")));
        Assertions.assertTrue(homeLogo.isDisplayed(), "Home page logo is not visible!");
        WebElement homeSymbolActive = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[@class='nav navbar-nav']//a[contains(text(),'Home') and contains(@style, 'orange')]")));
        Assertions.assertTrue(homeSymbolActive.isDisplayed(), "Home page Symbol is not in selected state");


        // Click login page button
        WebElement signupLoginBtn = driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]"));
        signupLoginBtn.click();
        // Verify Login Page
        WebElement loginHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='Login to your account']")));
        Assertions.assertTrue(loginHeader.isDisplayed(), "'Login to your account' text is not visible!");


        //Enter email address and password fields
        WebElement formUserNameField = driver.findElement(By.cssSelector("input[data-qa='login-email']"));
        formUserNameField.sendKeys(userMailName);

        WebElement formUserPassWordField = driver.findElement(By.cssSelector("input[data-qa='login-password']"));
        formUserPassWordField.sendKeys(userMailPassWord);


        // Click 'login' button
        WebElement loginButtonElement =
                wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-qa='login-button']")));
        loginButtonElement.click();


        // Verify Home Page With logged in state
        String loggedInXPath = "//a[contains(text(), 'Logged in as')]/b[text()='" + userName + "']";
        WebElement loggedUserElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(loggedInXPath)));
        Assertions.assertTrue(loggedUserElement.isDisplayed(), "Logged in username is not visible!");
        // Just wanted to try '.getText()' and 'assertEquals'
        Assertions.assertEquals
                (userName,loggedUserElement.getText(), "userMailName couldn't inserted does not match!");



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
