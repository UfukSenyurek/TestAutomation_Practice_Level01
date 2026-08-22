package com.GLOBAL_INFO;
import com.GLOBAL_ENUM.VerifyingCondition;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
public class PageProfile {
    private String url_page;


    // LinkedHashMap preserves insertion order while allowing O(1) instant lookups    //CHECK-OUT-LATER

    private final Map<String, UiComponent> components = new LinkedHashMap<>();
    private PageProfile() {
        System.out.println("---  GLOBAL info is avaliable ---\n====================================\n");
    }
    public static PageProfile create() {
        return new PageProfile();
    }
    // --- Consumer API for adding and extending ---
    public PageProfile requireAll(String componentName, Consumer<UiComponent> config) {
        UiComponent component = new UiComponent(componentName, VerifyingCondition.ALL);
        config.accept(component);
        this.components.put(componentName, component);
        return this;
    }
    public PageProfile requireAny(String componentName, Consumer<UiComponent> config) {
        UiComponent component = new UiComponent(componentName, VerifyingCondition.ANY);
        config.accept(component);
        this.components.put(componentName, component);
        return this;
    }
    public PageProfile extend(String componentName, Consumer<UiComponent> config) {
        UiComponent component = this.components.get(componentName);


        if (component == null) {
            throw new IllegalArgumentException("Cannot extend: Component '" + componentName + "' does not exist.");
        }

        //CHECK-OUT-LATER
        config.accept(component); // Appends new locators to the existing component
        return this;
    }
    // --- Print methods for Components ---
    public void printComponents() {
        for (UiComponent comp : getComponents().values()) {
        comp.print();
        }
    }
    public void printComponent(String componentName) {
        getComponent(componentName).print();
    }

    // --- Standard Getters & Setters ---
    public PageProfile setUrl_page(String url_page) {
        this.url_page = url_page;
        return this;
    }
    public String getUrl_page() { return url_page; }
    public Map<String, UiComponent> getComponents() { return components; }
    public UiComponent getComponent(String componentName) {
        UiComponent component = this.components.get(componentName);

        if (component == null) {
            throw new IllegalArgumentException("Cannot extend: Component '" + componentName + "' does not exist.");
        }

        return component;
    }
}

/* EXAMPLE APPLICATION
package com.automation.tests;
import com.automation.core.PageProfile;
import org.junit.jupiter.api.Test;
public class ExampleTest {
    @Test
    public void testLogoutUser() {
        // ==========================================
        // SESSION 1: Creation & Core Definition
        // ==========================================
        PageProfile homePage = PageProfile.create()
            .setUrl("https://myapp.com/home")
            .requireAll("HomePage_Natural", c -> c
                .xpath("//a[1]")
                .xpath("//a[2]")
            )
            .requireAny("Login_Button", c -> c
                .id("btn-login")
                .css(".login-wrapper")
            );
        // ==========================================
        // SESSION 2: Adding a completely NEW component later
        // ==========================================
        homePage.requireAny("HomePage_AfterLogin", c -> c
            .xpath("//li[2]")
            .id("user-avatar")
        );


        // ==========================================
        // SESSION 3: EXTENDING an existing component
        // ==========================================
        // Let's say a mobile view kicks in, or a new A/B test modal appears.
        // We want to add a third valid locator to our existing "Login_Button".


        homePage.extend("Login_Button", c -> c
            .xpath("//button[@class='mobile-login-btn']")
            .name("loginSubmit")
        );


        // Now, if you check "Login_Button", it has 4 locators inside it (the 2 original + 2 new).
    }
}

 */