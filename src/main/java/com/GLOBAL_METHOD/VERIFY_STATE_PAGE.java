package com.GLOBAL_METHOD;

import com.GLOBAL_ENUM.VerifyingCondition;
import com.GLOBAL_ENUM.Locator;
import com.GLOBAL_ENUM.LocatorTypeENUM;
import com.GLOBAL_INFO.PageProfile;
import com.GLOBAL_INFO.UiComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class VERIFY_STATE_PAGE {

    public boolean VERIFY_STATE_PAGE (WebDriver driver, PageProfile thePage, String desiredIdentifierComponent ) {
        return VERIFY_STATE_PAGE (driver,thePage,desiredIdentifierComponent,false,false,false);
    }
    public boolean VERIFY_STATE_PAGE (WebDriver driver, PageProfile thePage, String desiredIdentifierComponent ,Boolean usePreExistingWebElement, Boolean updatePreExistingWebElement) {
        return VERIFY_STATE_PAGE (driver,thePage,desiredIdentifierComponent,usePreExistingWebElement,updatePreExistingWebElement,false);
    }
    // NOTE usePreExistingWebElement makes use of the preexisting webelements if some not present finds the missing ones
    // to use yet it won't update them to be further present and if it finds a preset one to be false it won't
    // correct it hold and catch fire
    // NOTE updatePreExistingWebElement this one both creates missing webElements in the presets and
    public boolean VERIFY_STATE_PAGE (WebDriver driver, PageProfile thePage, String desiredIdentifierComponent, Boolean usePreExistingWebElement,  Boolean updatePreExistingWebElement, boolean printWebElementUpdates ) {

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
        {
            if(updatePreExistingWebElement)
            {
                //TO-DO
                // This reWrites all the elements from scratch
               // theComponent.
                //theComponent = UPDATE_LOCATOR_ELEMENT(driver,theComponent,printWebElementUpdates);

            }
            else
            {
                //Creates a copy and finds the web elements later  WON'T UPDATE ANTY OF THE ORIGINAL
                // FULLY newly found WEB ELEMENTS are in use
                UiComponent copyOfTheComponent = new UiComponent(theComponent,false);
                theComponent = UPDATE_LOCATOR_ELEMENT(driver,copyOfTheComponent,printWebElementUpdates);
            }


        }

        boolean hasElenemet = false;
        WebElement newWebElement;

        for (Locator loc : theComponent.getLocators()) {

            hasElenemet = loc.getAquiredWebElement().isDisplayed() ;


            if (hasElenemet == false)
            {
                if (usePreExistingWebElement)
                {
                    System.out.printf("THE PRESET FOR THE WEB-ELEMENT WERE FALSE – %s:%s → %s%n",
                            loc.type(), loc.locatorKeyPath(),
                            loc.getAquiredWebElement() /* .getTagName() … */);


                    // Checks for a new element search as a safeguarding operation
                    newWebElement= findWebElementByType(driver,loc.type(),loc.locatorKeyPath()) ;

                    if (! (loc.getAquiredWebElement().equals(newWebElement) ) )
                    {
                        System.out.printf("THE PRESET ELEMENT IS NOT SAME WITH THE NEWLY FOUND ONE, OLD ONE: – %s:%s → %s%n",
                                loc.type(), loc.locatorKeyPath(),
                                loc.getAquiredWebElement()/* .getTagName() … */);
                        System.out.printf("NEWLY FOUND ONE: – %s:%s → %s%n",
                                loc.type(), loc.locatorKeyPath(),
                                newWebElement/* .getTagName() … */);
                    }


                    hasElenemet = newWebElement.isDisplayed();
                    if (hasElenemet =true )
                    {

                        System.out.printf("THE CORRECT FOR THE WEB-ELEMENT BEEN FOUND AND IS_DISPLAYED – %s:%s → %s%n",
                                loc.type(), loc.locatorKeyPath(),
                                newWebElement/* .getTagName() … */);

                        if(updatePreExistingWebElement)
                        {

                            loc.setAquiredWebElement(newWebElement );
                            System.out.printf("THE NEW ELEMENT ACCEPTED usePreExistingWebElement var is true  AND " +
                                            "THE OLD WEB-ELEMENT GET UPDATED WITH THE NEW ONE – %s:%s → %s%n",
                                    loc.type(), loc.locatorKeyPath(),
                                    newWebElement/* .getTagName() … */);
                            hasElenemet = true;

                        } else
                        {
                            System.out.printf("THE NEW ELEMENT FOUND BUT NOT ACCEPTED usePreExistingWebElement var is true " +
                                            "BUT updatePreExistingWebElement is false" +
                                            " – %s:%s → %s%n",
                                    loc.type(), loc.locatorKeyPath(),
                                    newWebElement/* .getTagName() … */);

                            hasElenemet = false;


                        }



                    }
                    else if (! (loc.getAquiredWebElement().equals(newWebElement) )){
                        System.out.printf("NEWLY FOUND ONE ALSO DONT WORK : – %s:%s → %s%n",
                                loc.type(), loc.locatorKeyPath(),
                                newWebElement/* .getTagName() … */);
                    }

                }
            }
            if ( hasElenemet==false & theComponent.getCondition()== VerifyingCondition.ALL  ){
                System.out.printf("ERROR NOT ALL LOCATORS ARE IS_DISPLAYED");
                return  false;
            }
            if (hasElenemet == true & (theComponent.getCondition()== VerifyingCondition.ANY )){
                System.out.printf("SUCCESS ANY ONE LOCATORS IS IS_DISPLAYED");
                return  true;
            }

        }

        // theComponent.getCondition()== CheckCondition.ALL AND in th for no iteration turn out to be false
        System.out.printf("SUCCESS ALL LOCATORS ARE IS_DISPLAYED");
        return true;

    }

    private UiComponent UPDATE_LOCATOR_ELEMENT(WebDriver driver, UiComponent theComponent , boolean printWebElementUpdates) {

        for (Locator loc : theComponent.getLocators()) {

            if (loc.hasAquiredWebElement()) {

                if (printWebElementUpdates)
                    System.out.printf("WEBELEMENT IS PRESET – %s:%s → %s%n",
                        loc.type(), loc.locatorKeyPath(),
                        loc.getAquiredWebElement() /* .getTagName() … */);
            } else {
                    loc.setAquiredWebElement(findWebElementByType(driver,loc.type(),loc.locatorKeyPath()) );

                    if (printWebElementUpdates)
                        System.out.printf("WEBELEMENT IS NOT PRESET – %s:%s → NO ELEMENT%n",
                            loc.type(), loc.locatorKeyPath());
                        System.out.printf("NEW WEBELEMENT IS FINDED SET FOR THE FIRST TIME – %s:%s → %s%n",
                            loc.type(), loc.locatorKeyPath(),
                            loc.getAquiredWebElement() /* .getTagName() … */);

            }

        }

        return theComponent;
    }

    private WebElement findWebElementByType(WebDriver driver,
                                            LocatorTypeENUM locatorType,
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
