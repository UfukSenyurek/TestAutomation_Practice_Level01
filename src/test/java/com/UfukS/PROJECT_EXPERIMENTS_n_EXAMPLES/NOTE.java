package com.UfukS.PROJECT_EXPERIMENTS_n_EXAMPLES;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class NOTE {

    @Test
    public void testLogoutUser() {

        System.out.println("---  TestCase4LogoutTest initiating ---\n====================================\n");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");


        WebDriver driver = new ChromeDriver(options);

        String userName = "ufukSenyurek";
        String userMailName = "ufuksenyurek@outlook.com";
        String userMailPassWord = "ufukSenyurek";

        try {

            System.out.println(" http://automationexercise.com sayfasi aciliyor" );
            driver.get("http://automationexercise.com");
            Thread.sleep(1000);

            System.out.println(" Pagetitle / Sayfa Basligi : " + driver.getTitle());
            driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//a[contains(text(),'Home') and contains(@style, 'orange')]")).isDisplayed();
            driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed() ;
            System.out.println(" Sayfa Goruntulemesi Basarili  " );

            //ul[@class='nav navbar-nav']//a[contains(text(),'Home')
            //ul[@class='nav navbar-nav']//a[contains(text(),'Home')]
            //ul[@class='nav navbar-nav']//a[contains(test(), Home`)]


            driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//a[contains(text(),'Signup / Login')]")).click();
            System.out.println(" Signup / Login bar ikonuna tiklandi" );
            Thread.sleep(1000);

            driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//a[contains(text(),'Signup / Login') and contains(@style, 'orange')]")).isDisplayed();
            System.out.println(" Gosterilen sayfa = Login Sayfasi  " );
            driver.findElement(By.xpath("//h2[contains(text(),'Login to your account')]")).isDisplayed() ;
            System.out.println(" Login to your account' yazısı görünür durumda");


            driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys(userMailName);
            String userGirilenMail = driver.findElement(By.xpath("//input[@data-qa='login-email']")).getText();
            System.out.println(" Login icin email girildi : " + userGirilenMail);

            driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys(userMailPassWord);
            String userGirilenSifre = driver.findElement(By.xpath("//input[@data-qa='login-password']")).getText();
            System.out.println(" Login icin email sifresi girildi : " + userGirilenSifre);

            driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();
            System.out.println("Login butonuna tiklandi" );
            Thread.sleep(1000);


            driver.findElement(By.xpath("(//a[contains(text(), 'Logged in as')])//b[contains(text(), " +userName+")]")).isDisplayed() ;
            System.out.println("'Logged in as username' yazısı gorunur durumda" );


            driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//a[contains(text(),'Logout')]")).click(); // STEP 09
            System.out.println(" Logout bar ikonuna tiklandi" );
            Thread.sleep(1000);

            driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//a[contains(text(),'Signup / Login') and contains(@style, 'orange')]")).isDisplayed();
            driver.findElement(By.xpath("//h2[contains(text(),'Login to your account')]")).isDisplayed() ;   // STEP 10
            System.out.println("Login sayfasina Yonlendirildi \n Gosterilen sayfa = Login Sayfasi \n Sayfa Goruntulemesi Basarili ");



            Thread.sleep(2000);

        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }finally {
            driver.quit();
            System.out.println("====================================\n---  TestCase4LogoutTest done Browser Closed --- ");


        }

    }
}
