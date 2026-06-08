package com.company.project.steps;

import com.company.project.pages.LoginPage;
import com.company.project.utils.ConfigReader;
import com.company.project.utils.CsvUserReader;
import com.company.project.utils.User;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Given;
import com.company.project.hooks.Hooks;

public class LoginSteps {

    @Given("user {string} logs in successfully")
    public void userLogsInSuccessfully(String role) {
        Page page = Hooks.getPage();

        String url = ConfigReader.get("base.url");
        User user = CsvUserReader.getUserByRole(role);

        LoginPage loginPage = new LoginPage(page);

        loginPage.loginSuccessfully(
                url,
                user.getUsername(),
                user.getPassword()
        );
    }
}