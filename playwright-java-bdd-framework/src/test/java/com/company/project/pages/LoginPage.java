package com.company.project.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitUntilState;

public class LoginPage {

    private final Page page;

    private static final String LOGIN_EMAIL_INPUT = "//input[@data-qa='login-email']";
    private static final String PASSWORD_INPUT = "(//input[@placeholder='Password'])[1]";
    private static final String LOGIN_BUTTON = "//button[normalize-space()='Login']";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void openLoginPage(String url) {
        page.navigate(url, new Page.NavigateOptions()
                .setTimeout(60000)
                .setWaitUntil(WaitUntilState.DOMCONTENTLOADED));

        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }

    public void enterUsername(String username) {
        page.locator(LOGIN_EMAIL_INPUT).waitFor();
        page.locator(LOGIN_EMAIL_INPUT).fill(username);
    }

    public void enterPassword(String password) {
        page.locator(PASSWORD_INPUT).waitFor();
        page.locator(PASSWORD_INPUT).fill(password);
    }

    public void clickLoginButton() {
        page.locator(LOGIN_BUTTON).waitFor();
        page.locator(LOGIN_BUTTON).click();
    }

    public void loginSuccessfully(String url, String username, String password) {
        openLoginPage(url);
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
}