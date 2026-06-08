package com.company.project.assertions;

import com.microsoft.playwright.Locator;
import static org.junit.jupiter.api.Assertions.assertTrue;

public final class UiAssertions {
    private UiAssertions() {}

    public static void shouldBeVisible(Locator locator, String message) {
        assertTrue(locator.isVisible(), message);
    }
}
