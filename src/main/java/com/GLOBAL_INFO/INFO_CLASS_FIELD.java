package com.GLOBAL_INFO;

import com.GLOBAL_ENUM.Locator;
import com.GLOBAL_ENUM.WebElementTypeENUM;
import com.GLOBAL_ENUM.LocatorTypeENUM;

public class INFO_CLASS_FIELD {

    String fieldRefCode ;
    String webPageURL ;
    String fieldName ;

    Locator fieldLocator;

    String fieldValue;
    boolean isAdditive;



    public INFO_CLASS_FIELD
            (String fieldRefCode, String webPageURL, String fieldName, LocatorTypeENUM locatorType , String locatorKeyPath, WebElementTypeENUM formFieldType, String fieldValue, boolean isAdditive)
    {
        this.fieldRefCode = fieldRefCode;
        this.webPageURL=webPageURL;
        this.fieldName = fieldName;
        this.fieldLocator = new Locator(locatorType, locatorKeyPath,formFieldType);
        //---------
        this.fieldValue = fieldValue;
        this.isAdditive = isAdditive;

    }

    public INFO_CLASS_FIELD(String fieldRefCode, String webPageURL, String fieldName, LocatorTypeENUM locatorType, String locatorKeyPath, WebElementTypeENUM formFieldType, String fieldValue) {
        this(fieldRefCode,webPageURL,fieldName,locatorType, locatorKeyPath,formFieldType, fieldValue,false);
    }
}
