package com.GLOBAL_ENUM;

import org.openqa.selenium.WebElement;

//CHECK-OUT-LATER why a record ?
import java.util.concurrent.atomic.AtomicReference;

public record Locator(LocatorTypeENUM type, String locatorKeyPath,WebElementTypeENUM webElementType,
                      AtomicReference<WebElement> aquiredWebElementRef) {

    public Locator(LocatorTypeENUM type, String locatorKeyPath,WebElementTypeENUM webElementType ) {
        this(type, locatorKeyPath, webElementType, new AtomicReference<>(null));
    }

    public void setAquiredWebElement(WebElement we) {
        aquiredWebElementRef.set(we);
    }

    public WebElement getAquiredWebElement() {
        return aquiredWebElementRef.get();
    }

    public boolean hasAquiredWebElement() {
        return getAquiredWebElement() != null;
    }
 }