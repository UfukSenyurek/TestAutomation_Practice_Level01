package com.GLOBAL_INFO;

import com.GLOBAL_ENUM.LocatorType;

public class INFO_CLASS_FIELD {
    String webPageURL ;
    String fieldName ;
    LocatorType type;
    String locatorKeyPath ;
    String fieldValue;
    boolean isAdditive;



    public INFO_CLASS_FIELD
            (String webPageURL,String fieldName, LocatorType type ,String keyPath, String fieldValue, boolean isAdditive)
    {
        this.webPageURL=webPageURL;
        this.fieldName = fieldName;
        this.type = type;
        this.locatorKeyPath = keyPath;
        this.fieldValue = fieldValue;
        this.isAdditive = isAdditive;

    }

    public INFO_CLASS_FIELD(String webPageURL, String fieldName, LocatorType type, String keyPath, String fieldValue) {

        this(webPageURL,fieldName,type,keyPath,fieldValue,false);
    }
}
