package com.company.project.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public abstract class BasePage {
    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }

    protected Locator byRole(AriaRole role, String name) {
        return page.getByRole(role, new Page.GetByRoleOptions().setName(name));
    }

    protected void click(Locator locator) {
        locator.scrollIntoViewIfNeeded();
        locator.click();
    }

    protected void fill(Locator locator, String value) {
        locator.fill(value);
    }

    protected String text(Locator locator) {
        return locator.innerText().trim();
    }
}
