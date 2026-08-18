package com.GLOBAL_INFO;
import com.GLOBAL_ENUM.VerifyingCondition;
import com.GLOBAL_ENUM.Locator;
import com.GLOBAL_ENUM.LocatorTypeENUM;
import com.GLOBAL_ENUM.WebElementTypeENUM;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class UiComponent {
    private final String name;
    private final VerifyingCondition verifyingCondition;
    private final List<Locator> locators = new ArrayList<>();
    public UiComponent(String name, VerifyingCondition condition) {
        this.name = name;
        this.verifyingCondition = condition;

    }
    // --- Copy Constructor ---
    public UiComponent(UiComponent original) {
        this(original, true);          // default: “keep the WebElement”
    }
    public UiComponent(UiComponent original, boolean keepAquiredWebElement) {
        // 1. copy primitive / immutable fields
        this.name        = original.name;          // final field
        this.verifyingCondition   = original.verifyingCondition;     // final field

        // 2. deep‑copy the list of locators
        original.locators.forEach(l -> {
            Locator copy;
            if (keepAquiredWebElement) {
                // share the same WebElement reference
                copy = new Locator(l.type(), l.locatorKeyPath(),l.webElementType(),
                        new AtomicReference<>(l.getAquiredWebElement()));
            } else {
                // do NOT copy the WebElement – start with “null”
                copy = new Locator(l.type(), l.locatorKeyPath(),l.webElementType());
            }
            this.locators.add(copy);
        });
    }

    // --- Semantic Locator Helpers ---


    public UiComponent xpath(String expression, WebElementTypeENUM webElementType ) {
        this.locators.add(new Locator(LocatorTypeENUM.XPATH, expression,webElementType));
        return this;
    }
    public UiComponent id(String id, WebElementTypeENUM webElementType) {
        this.locators.add(new Locator(LocatorTypeENUM.ID, id,webElementType));
        return this;
    }
    public UiComponent css(String selector, WebElementTypeENUM webElementType) {
        this.locators.add(new Locator(LocatorTypeENUM.CSS, selector,webElementType));
        return this;
    }
    public UiComponent name(String nameAttr, WebElementTypeENUM webElementType) {
        this.locators.add(new Locator(LocatorTypeENUM.NAME, nameAttr,webElementType));
        return this;
    }


    public UiComponent className(String className, WebElementTypeENUM webElementType) {
        this.locators.add(new Locator(LocatorTypeENUM.CLASS_NAME, className,webElementType));
        return this;
    }
    // --- Getters ---


    public String getName() { return name; }
    public VerifyingCondition getCondition() { return verifyingCondition; }
    public List<Locator> getLocators() { return locators; }

    // --- Print Methods ---
    public void print() {
        System.out.printf("UiComponent[name=%s]%n", name);
        System.out.printf("  Condition : %s%n", verifyingCondition == null ? "null" : verifyingCondition);

        System.out.println("  Locators:");
        if (locators.isEmpty()) {
            System.out.println("    (none)");
        } else {
            for (Locator l : locators) {
                // If Locator overrides toString() we use it.
                // Otherwise, we fall back to a type/value representation.
                String representation = l.toString();
                if (representation == null || representation.isEmpty()) {
                    representation = String.format("%s: %s",
                            // we use reflection in case needed fields aren't public,
                            // but usually your Locator will expose getType()/getValue().
                            getLocatorFieldValue(l, "type"),
                            getLocatorFieldValue(l, "value"));
                }
                System.out.println("    - " + representation);
            }
        }
    }
    //CHECK-OUT-LATER
    private String getLocatorFieldValue(Locator l, String fieldName) {
        try {
            java.lang.reflect.Field f = l.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            Object val = f.get(l);
            return val == null ? "null" : val.toString();
        } catch (Exception e) {
            return "??";
        }
    }
    //CHECK-OUT-LATER
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("UiComponent[name=").append(name)
                .append(", condition=").append(verifyingCondition)
                .append(", locators=").append(locators).append(']');
        return sb.toString();
    }

}