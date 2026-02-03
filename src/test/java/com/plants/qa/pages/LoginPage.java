package com.plants.qa.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

import static com.plants.qa.config.TestConfig.getBaseUrl;

public class LoginPage extends PageObject {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(name = "username")
    private WebElementFacade usernameField;

    @FindBy(name = "password")
    private WebElementFacade passwordField;

    @FindBy(css = "button[type='submit'], input[type='submit'], .btn-login")
    private WebElementFacade loginButton;

    public void openLoginPage() {
        getDriver().get(getBaseUrl() + "/ui/login");
    }

    public void enterUsername(String username) {
        usernameField.type(username);
    }

    public void enterPassword(String password) {
        passwordField.type(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public void loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isOnLoginPage() {
        return getDriver().getCurrentUrl().contains("/ui/login");
    }
}
