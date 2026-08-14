package com.GLOBAL_ENUM;

import org.openqa.selenium.WebElement;

//CHECK-OUT-LATER why a record ?
import java.util.concurrent.atomic.AtomicReference;

public record Locator(LocatorType type, String value,
                      AtomicReference<WebElement> aquiredWebElementRef) {

    public Locator(LocatorType type, String value) {
        this(type, value, new AtomicReference<>(null));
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