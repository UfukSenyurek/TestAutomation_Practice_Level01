package com.GLOBAL_ENUM;

import org.openqa.selenium.WebElement;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

/**
 * A mutable holder for an optional {@link WebElement}.
 *
 * <p>Typical usage:
 * <pre>
 *     OptionalWebElement button = new OptionalWebElement();   // start unset
 *     if (driver.findElements(By.id("submit")).size() == 1) {
 *         button.set(driver.findElement(By.id("submit")));
 *     }
 *
 *     if (button.isPresent()) {
 *         button.get().click();
 *     }
 * </pre>
 */
public final class OptionalWebElement {

    /**
     * Underlying thread‑safe container.  The reference can be {@code null}
     * until {@link #set(WebElement)} is called.
     */
    private final AtomicReference<WebElement> ref = new AtomicReference<>();

    /** No‑arg constructor – starts “unset”. */
    public OptionalWebElement() {
    }

    /** Optional shortcut – start with an element already present. */
    public OptionalWebElement(WebElement element) {
        set(element);
    }

    /** Replaces the contained element (may be {@code null}). */
    public void set(WebElement element) {
        ref.set(element);
    }

    /** Clears the reference so it becomes “unset” again. */
    public void clear() {
        ref.set(null);
    }

    /** Returns {@code true} if a non‑null element has been set. */
    public boolean isPresent() {
        return ref.get() != null;
    }

    /**
     * Returns the element wrapped in {@link Optional}.  If the element
     * has not been set yet, {@code Optional.empty()} is returned.
     */
    public Optional<WebElement> get() {
        return Optional.ofNullable(ref.get());
    }

    /** Convenience proxy for {@link WebElement#getText()}.  Returns
     * {@code null} if the element has not been set. */
    public String getText() {
        WebElement el = ref.get();
        return (el != null) ? el.getText() : null;
    }

    /** Proxy for {@link WebElement#isDisplayed()}.  Returns {@code false}
     * if the element has not been set. */
    public boolean isDisplayed() {
        WebElement el = ref.get();
        return (el != null) && el.isDisplayed();
    }

    @Override
    public String toString() {
        return "OptionalWebElement[" + (ref.get() == null ? "unset" : ref.get()) + "]";
    }
}