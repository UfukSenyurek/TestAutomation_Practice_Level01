package com.UfukS.PROJECT_EXPERIMENTS_n_EXAMPLES;


import com.GLOBAL_ENUM.WebElementTypeENUM;
import com.GLOBAL_INFO.PageProfile;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;



public class TestCase4LogoutTest_CURRENT2 {

    @Test
    public void testLogoutUser() {

        PageProfile homePage = PageProfile.create()
                .setUrl_page("https://myapp.com/home")
                .requireAll("HomePage_Natural", c -> c
                        .xpath("//a[1]", WebElementTypeENUM.FIELD_Mutable)
                        .xpath("//a[2]", WebElementTypeENUM.FIELD_Mutable)
                )
                .requireAny("Login_Button", c -> c
                        .xpath("btn-login", WebElementTypeENUM.FIELD_Mutable)
                        //.css(".login-wrapper")
                );

        homePage.requireAny("HomePage_AfterLogin", c -> c
                .xpath("//li[2]", WebElementTypeENUM.FIELD_Mutable)
                //.id("user-avatar")
        );
        homePage.extend("Login_Button", c -> c
                .xpath("//button[@class='mobile-login-btn']", WebElementTypeENUM.FIELD_Mutable)
                //.name("loginSubmit")
        );
        //-------
        PageProfile loginPage = PageProfile.create()
                .setUrl_page("a")
                .requireAll("LoginPage_Natural",c -> c
                        .xpath("//bc", WebElementTypeENUM.FIELD_Mutable)
                );

        //-----------------------------------------------------------------------------------------------------------------------------------------------------


        System.out.println("---  print all ---\n====================================\n");
        homePage.printComponents();
        System.out.println("---  ============---\n====================================\n");

        loginPage.printComponent("LoginPage_Natural");
        //loginPage.printComponent("asdasd");
        System.out.println("---  ============---\n====================================\n");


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
