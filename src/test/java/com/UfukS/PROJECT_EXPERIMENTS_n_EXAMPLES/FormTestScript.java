package com.UfukS.PROJECT_EXPERIMENTS_n_EXAMPLES;

import com.GLOBAL_ENUM.LocatorTypeENUM;
import com.GLOBAL_ENUM.SelectedActionENUM;
import com.GLOBAL_ENUM.WebElementTypeENUM;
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

public class FormTestScript {
    public static WebDriver driver;
    public static WebDriverWait wait;

    private final LocatorTypeENUM fieldLocatorType = LocatorTypeENUM.XPATH;
    private final String keyPath = "//a";
    private final WebElementTypeENUM formFieldtype = WebElementTypeENUM.FIELD_Mutable;
    //---
    private final SelectedActionENUM fieldActionValue = SelectedActionENUM.OVERWRITE_or_SELECT;
    private final String fieldStringValue = "ufukSenyurek";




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
    public void FormTestScript() throws InterruptedException {

        // Get Login page
        driver.get("https://www.automationexercise.com/signup");
        System.out.println(" https://www.automationexercise.com/signup sayfasi aciliyor" );
        System.out.println(" Pagetitle / Sayfa Basligi : " + driver.getTitle());

        // Verify Login Page
        WebElement homeLogo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//img[@alt='Website for automation practice']")));
        Assertions.assertTrue(homeLogo.isDisplayed(), "Home page logo is not visible!");
        WebElement homeSymbolActive = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[@class='nav navbar-nav']//a[contains(text(),' Signup / Login') and contains(@style, 'orange')]")));
        Assertions.assertTrue(homeSymbolActive.isDisplayed(), "Home Login Symbol is not in selected state");


        //Enter 'name' and 'email address' fields
        WebElement formUserNameField = driver.findElement(By.cssSelector("input[data-qa='signup-name']"));
        formUserNameField.sendKeys("ufuk_test001");
        //TO-DO try to get the info from the field after setting it up

        WebElement formUserPassWordField = driver.findElement(By.cssSelector("input[data-qa='signup-email']"));
        formUserPassWordField.sendKeys("ufuk_test001_@gmail.com");


        // Click 'signup' button
        WebElement loginButtonElement =
                wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-qa='signup-button']")));
        loginButtonElement.click();

        // Check sign up version of th =e page
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//b[contains(text(),'Enter Account Information')]")));

        // ------------------------------------------------------------------------------------------------------------

        // "Mr."
        //CLICKABLE_SelectOnly
        WebElement form_GenderMR = driver.findElement(By.xpath("//input[@id='id_gender1']"));
        form_GenderMR.click();
        Thread.sleep(5000);

        // "Mrs."
        //CLICKABLE_SelectOnly
        WebElement form_GenderMRS = driver.findElement(By.cssSelector("input[name='title'][value='Mrs']"));
        form_GenderMRS.click();

        Thread.sleep(5000);
        form_GenderMR.click();
        form_GenderMR.click();
        Thread.sleep(5000);
        form_GenderMR.click();


        //"Name *"
        //FIELD
        WebElement form_Name = driver.findElement(By.xpath("//input[@id='name']"));
        form_Name.sendKeys("ufuk_test0011212");
        String current = form_Name.getText() + "deneme" ;
        System.out.println("--- field value ---"+form_Name.getText());
        form_Name.clear();
        form_Name.sendKeys(current);



        //"Email *"
        //FIELD
       // WebElement form_EmailName = driver.findElement(By.xpath("//input[@id='email']"));
        //form_EmailName.sendKeys("ufuk_test001_@gmail.com");
        //System.out.println(" THE SEND KEYS DIDNT CASUSE ERROR ");
        //form_EmailName.clear();
       // System.out.println(" THE CLEAR DIDNT CASUSE ERROR ");




        // "Password *"
        //FIELD
        WebElement form_passWord = driver.findElement(By.xpath("//input[@id='password']"));
        form_passWord.sendKeys("ufuk_test001_pasWord");






        // ------------------------------
        Thread.sleep(15000);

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
