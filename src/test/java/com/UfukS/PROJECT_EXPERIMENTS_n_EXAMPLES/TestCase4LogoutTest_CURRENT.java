package com.UfukS.PROJECT_EXPERIMENTS_n_EXAMPLES;

import com.GLOBAL_ENUM.CheckCondition;
import com.GLOBAL_ENUM.LocatorType;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import com.GLOBAL_INFO.INFO_CLASS_PAGE_PROFILE ;

import java.util.List;


public class TestCase4LogoutTest_CURRENT {

    @Test
    public void testLogoutUser() {

        INFO_CLASS_PAGE_PROFILE pageProfile_HomePage = new INFO_CLASS_PAGE_PROFILE();

        pageProfile_HomePage.PageIdentifiers.add(new INFO_CLASS_PAGE_PROFILE.PageIdentifier("HomePage_Natural", CheckCondition.ALL )) ;
        List<INFO_CLASS_PAGE_PROFILE.Page_search_Pair> HomePage_HomePage_Natural =  pageProfile_HomePage.GetCorrectPair("HomePage_Natural");
        HomePage_HomePage_Natural.add(new INFO_CLASS_PAGE_PROFILE.Page_search_Pair(LocatorType.XPATH,"//a[1]"));// the img
        HomePage_HomePage_Natural.add(new INFO_CLASS_PAGE_PROFILE.Page_search_Pair(LocatorType.XPATH,"//a[2]"));// the orange home icon

        //------------
        pageProfile_HomePage.PageIdentifiers.add(new INFO_CLASS_PAGE_PROFILE.PageIdentifier("Login_Button", CheckCondition.ANY )) ;
        pageProfile_HomePage.GetCorrectPair("Login_Button").add(new INFO_CLASS_PAGE_PROFILE.Page_search_Pair(LocatorType.XPATH,"//li[1]"));
        //------------
        pageProfile_HomePage.PageIdentifiers.add(new INFO_CLASS_PAGE_PROFILE.PageIdentifier("HomePage_AfterLogin", CheckCondition.ANY )) ;
        pageProfile_HomePage.GetCorrectPair("HomePage_AfterLogin").add(new INFO_CLASS_PAGE_PROFILE.Page_search_Pair(LocatorType.XPATH,"//li[2]"));

        //------------------------------------------------------------------------------------------------------------
        INFO_CLASS_PAGE_PROFILE pageProfile_LoginPage = new INFO_CLASS_PAGE_PROFILE();

        pageProfile_LoginPage.PageIdentifiers.add(new INFO_CLASS_PAGE_PROFILE.PageIdentifier("LoginPage_Natural", CheckCondition.ALL )) ;
        pageProfile_LoginPage.GetCorrectPair("LoginPage_Natural").add(new INFO_CLASS_PAGE_PROFILE.Page_search_Pair(LocatorType.XPATH,"//div[1]"));
        //------------
        pageProfile_LoginPage.PageIdentifiers.add(new INFO_CLASS_PAGE_PROFILE.PageIdentifier("LoginPage_FORM_is_present", CheckCondition.ALL )) ;
        pageProfile_LoginPage.GetCorrectPair("LoginPage_FORM_is_present").add(new INFO_CLASS_PAGE_PROFILE.Page_search_Pair(LocatorType.XPATH,"//div[2]"));

        //-----------------------------------------------------------------------------------------------------------------------------------------------------





        //-----------------------------------------------------------------------------------------------------------------------------------------------------

        System.out.println("---  TestCase4LogoutTest initiating ---\n====================================\n");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");


        WebDriver driver = new ChromeDriver(options);  // STEP 01  un utilized

        String userName = "ufukSenyurek";
        String userMailName = "ufuksenyurek@outlook.com";
        String userMailPassWord = "ufukSenyurek";

        try {

            System.out.println(" http://automationexercise.com sayfasi aciliyor" );
            driver.get("http://automationexercise.com");// STEP 02 web sitesi https e yonlendiriyor 2. adima uygun olarak http olmasi icin zorlamayi kabul etmedi
            System.out.println(" http://automationexercise.com sayfasi aciliyor" );
            Thread.sleep(1000);

            System.out.println(" Pagetitle / Sayfa Basligi : " + driver.getTitle());
            driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//a[contains(text(),'Home') and contains(@style, 'orange')]")).isDisplayed(); // STEP 03_v1 (web site icinde farkli sayfaya yonlendirlmedigimizin kontrolu)
            System.out.println(" Gosterilen sayfa = Ana Sayfa  ");
            driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed() ; // STEP 03_v2
            System.out.println(" Sayfa Goruntulemesi Basarili  " );


            driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//a[contains(text(),'Signup / Login')]")).click(); // STEP 04
            System.out.println(" Signup / Login bar ikonuna tiklandi" );
            Thread.sleep(1000);

            driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//a[contains(text(),'Signup / Login') and contains(@style, 'orange')]")).isDisplayed();
            System.out.println(" Gosterilen sayfa = Login Sayfasi  " );
            driver.findElement(By.xpath("//h2[contains(text(),'Login to your account')]")).isDisplayed() ;   // STEP 05
            System.out.println(" Login to your account' yazısı görünür durumda");


            driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys(userMailName); // STEP 06_v1
            String userGirilenMail = driver.findElement(By.xpath("//input[@data-qa='login-email']")).getText();
            System.out.println(" Login icin email girildi : " + userGirilenMail);

            driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys(userMailPassWord); // STEP 06_v2
            String userGirilenSifre = driver.findElement(By.xpath("//input[@data-qa='login-password']")).getText();
            System.out.println(" Login icin email sifresi girildi : " + userGirilenSifre);

            driver.findElement(By.xpath("//button[@data-qa='login-button']")).click(); // STEP 07
            System.out.println("Login butonuna tiklandi" );
            Thread.sleep(1000);


            driver.findElement(By.xpath("(//a[contains(text(), 'Logged in as')])//b[contains(text(), " +userName+")]")).isDisplayed() ;// STEP 08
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
