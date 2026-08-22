package com.GLOBAL_INFO;

import com.GLOBAL_ENUM.Locator;
import com.GLOBAL_ENUM.SelectedActionENUM;
import com.GLOBAL_ENUM.WebElementTypeENUM;
import com.GLOBAL_ENUM.LocatorTypeENUM;

public class INFO_CLASS_FIELD {

    String theNameOfTheField ;
    String RefCode_field ;

    Locator fieldLocator;

    SelectedActionENUM fieldActionValue;
    String fieldStringValue;



    public INFO_CLASS_FIELD
            (String theNameOfTheField, String RefCode_field, LocatorTypeENUM locatorType , String locatorKeyPath, WebElementTypeENUM formFieldType,  SelectedActionENUM fieldActionValue, String fieldStringValue)
    {
        this.theNameOfTheField = theNameOfTheField;
        this.RefCode_field = RefCode_field;

        //---------
        this.fieldLocator = new Locator(locatorType, locatorKeyPath,formFieldType);
        //---------
        this.fieldActionValue = fieldActionValue;
        this.fieldStringValue = fieldStringValue;


    }

    public INFO_CLASS_FIELD(String theNameOfTheField,String RefCode_field, LocatorTypeENUM locatorType, String locatorKeyPath, WebElementTypeENUM formFieldType,  SelectedActionENUM fieldActionValue) {
        this(theNameOfTheField,RefCode_field,locatorType, locatorKeyPath,formFieldType,fieldActionValue, "STRING VALUE NOT DEFINED");
    }

}
