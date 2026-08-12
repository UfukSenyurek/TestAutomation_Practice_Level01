package com.GLOBAL_INFO;
import com.GLOBAL_ENUM.CheckCondition;
import com.GLOBAL_ENUM.Locator;
import com.GLOBAL_ENUM.LocatorType;

import java.util.ArrayList;
import java.util.List;
public class UiComponent {
    private final String name;
    private final CheckCondition condition;
    private final List<Locator> locators = new ArrayList<>();
    public UiComponent(String name, CheckCondition condition) {
        this.name = name;
        this.condition = condition;
    }
    // --- Semantic Locator Helpers ---


    public UiComponent xpath(String expression) {
        this.locators.add(new Locator(LocatorType.XPATH, expression));
        return this;
    }
    public UiComponent id(String id) {
        this.locators.add(new Locator(LocatorType.ID, id));
        return this;
    }
    public UiComponent css(String selector) {
        this.locators.add(new Locator(LocatorType.CSS, selector));
        return this;
    }
    public UiComponent name(String nameAttr) {
        this.locators.add(new Locator(LocatorType.NAME, nameAttr));
        return this;
    }


    public UiComponent className(String className) {
        this.locators.add(new Locator(LocatorType.CLASS_NAME, className));
        return this;
    }
    // --- Getters ---


    public String getName() { return name; }
    public CheckCondition getCondition() { return condition; }
    public List<Locator> getLocators() { return locators; }
}