package com.GLOBAL_METHOD;

import com.GLOBAL_INFO.PageProfile;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CHECK_STATE_PAGE {

    public boolean CHECK_STATE_PAGE (WebDriver driver, PageProfile thePage, String desiredIdentifierComponent) {


        driver.findElement(By.xpath("//img[@alt='Website for automation practice']")).isDisplayed() ; // STEP 03_v2

        return true;
    }

}

/*
Proposition 1: (CHECK_STATE_PAGE)
A Global method that will accept some parameters to check currently displayed pages url/and Xpaths

Proposition 8:
All global methods especialy 'CHECK_STATE_PAGE' should accept a string value for printing onto the console after
whole methods succesfully completes also in the uses INFO-CLASSes for confirmation of states the info classes could
hold a string value that has a declaration of what they are the confirmation for this string
could also can be printed
 */
