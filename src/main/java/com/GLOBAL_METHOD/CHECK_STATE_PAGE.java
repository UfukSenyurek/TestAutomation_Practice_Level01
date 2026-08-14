package com.GLOBAL_METHOD;

import com.GLOBAL_ENUM.Locator;
import com.GLOBAL_ENUM.LocatorType;
import com.GLOBAL_INFO.PageProfile;
import com.GLOBAL_INFO.UiComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CHECK_STATE_PAGE {

    public boolean CHECK_STATE_PAGE (WebDriver driver, PageProfile thePage, String desiredIdentifierComponent ) {
        return CHECK_STATE_PAGE (driver,thePage,desiredIdentifierComponent,false,false,false);
    }
    public boolean CHECK_STATE_PAGE (WebDriver driver, PageProfile thePage, String desiredIdentifierComponent ,Boolean usePreExistingWebElement, Boolean updatePreExistingWebElement) {
        return CHECK_STATE_PAGE (driver,thePage,desiredIdentifierComponent,usePreExistingWebElement,updatePreExistingWebElement,false);
    }
    public boolean CHECK_STATE_PAGE (WebDriver driver, PageProfile thePage, String desiredIdentifierComponent, Boolean usePreExistingWebElement,  Boolean updatePreExistingWebElement, boolean printWebElementUpdates ) {

        UiComponent theComponent = thePage.getComponent("desiredIdentifierComponent");

        if (usePreExistingWebElement)
        {
            //NO-COPY UPDATES THE ORIGINAL finds the web elements if any missing and uploads them to the original
            if (updatePreExistingWebElement)
            theComponent = UPDATE_LOCATOR_ELEMENT(driver,theComponent,printWebElementUpdates);
            else
            {   //Creates a copy and finds the web elements later WON'T UPDATE ANTY OF THE ORIGINAL
                // NOT-FULLY newly found WEB ELEMENTS are in use IT uses already exist elements
                UiComponent copyOfTheComponent = new UiComponent(theComponent,true);
                theComponent = UPDATE_LOCATOR_ELEMENT(driver,copyOfTheComponent,printWebElementUpdates);
            }
        }
        else
        {   //Creates a copy and finds the web elements later  WON'T UPDATE ANTY OF THE ORIGINAL
            // FULLY newly found WEB ELEMENTS are in use
            UiComponent copyOfTheComponent = new UiComponent(theComponent,false);
            theComponent = UPDATE_LOCATOR_ELEMENT(driver,copyOfTheComponent,printWebElementUpdates);
        }

        for (Locator loc : theComponent.getLocators()) {

            if (loc.hasAquiredWebElement()) {
                System.out.printf("Classic For‑Each – %s:%s → %s%n",
                        loc.type(), loc.value(),
                        loc.getAquiredWebElement() /* .getTagName() … */);
            } else {
                System.out.printf("Classic For‑Each – %s:%s → NO ELEMENT%n",
                        loc.type(), loc.value());
            }

        }

        return true;

    }

    private UiComponent UPDATE_LOCATOR_ELEMENT(WebDriver driver, UiComponent theComponent , boolean printWebElementUpdates) {

        for (Locator loc : theComponent.getLocators()) {

            if (loc.hasAquiredWebElement()) {

                if (printWebElementUpdates)
                    System.out.printf("WEBELEMENT IS PRESET – %s:%s → %s%n",
                        loc.type(), loc.value(),
                        loc.getAquiredWebElement() /* .getTagName() … */);
            } else {
                    loc.setAquiredWebElement(findWebElementByType(driver,loc.type(),loc.value()) );

                    if (printWebElementUpdates)
                        System.out.printf("WEBELEMENT IS NOT PRESET – %s:%s → NO ELEMENT%n",
                            loc.type(), loc.value());
                        System.out.printf("NEW WEBELEMENT IS FINDED SET FOR THE FIRST TIME – %s:%s → %s%n",
                            loc.type(), loc.value(),
                            loc.getAquiredWebElement() /* .getTagName() … */);

            }

        }

        return theComponent;
    }

    private WebElement findWebElementByType(WebDriver driver,
                                            LocatorType locatorType,
                                            String searchValue) {
        switch (locatorType) {
            case XPATH:
                return driver.findElement(By.xpath(searchValue));
            case ID:
                return driver.findElement(By.id(searchValue));
            case CSS:
                return driver.findElement(By.cssSelector(searchValue));
            case CLASS_NAME:
                return driver.findElement(By.className(searchValue));
            case TAG_NAME:
                return driver.findElement(By.tagName(searchValue));
            case NAME:
                return driver.findElement(By.name(searchValue));
            case LINK_TEXT:
                return driver.findElement(By.linkText(searchValue));
            case PARTIAL_LINK_TEXT:
                return driver.findElement(By.partialLinkText(searchValue));
            default:
                throw new IllegalArgumentException(
                        "Unsupported locator type: " + locatorType);
        }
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
