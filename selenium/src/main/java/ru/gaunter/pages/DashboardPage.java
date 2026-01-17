package ru.gaunter.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class DashboardPage extends BasePage {
    @FindBy(xpath = "//button[@data-test='add-widget-button']")
    private WebElement newWidgetButton;

    @FindBy(css = "[data-test='avatar']")
    private WebElement userMenu;

    @FindBy(xpath = ".//button[text()='Выйти']")
    private WebElement logoutButton;

    @FindBy(css = "a[href*='issues']")
    private WebElement issuesLink;

    @FindBy(css = "a[href*='agiles']")
    private WebElement agileLink;

    @FindBy(css = "a[href*='articles']")
    private WebElement articlesLink;

    public DashboardPage(WebDriver driver) {
        super(driver, 2);
    }

    public void goToIssues() {
        issuesLink.click();
    }

    public void goToAgiles() {
        agileLink.click();
    }

    public void goToArticles() {
        articlesLink.click();
    }

    public boolean isDashboardDisplayed() {
        return isElementDisplayed(newWidgetButton) || isElementDisplayed(userMenu);
    }

    public void logout() {
        userMenu.click();
        logoutButton.click();
    }
}