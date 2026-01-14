package ru.gaunter.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private final WebDriver driver;
    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;
    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    @FindBy(linkText = "Log in")
    private WebElement loginLink;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String username, String password) {
        try {
            if (loginLink.isDisplayed()) {
                loginLink.click();
            }
        } catch (Exception ignored) {
        }

        usernameField.sendKeys(username);

        passwordField.sendKeys(password);

        loginButton.click();
    }

    public boolean isLoginFormDisplayed() {
        try {
            return usernameField.isDisplayed() && passwordField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
