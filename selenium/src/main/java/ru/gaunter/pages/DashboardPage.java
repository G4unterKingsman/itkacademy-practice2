package ru.gaunter.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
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
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,10), this);
    }

    public void goToIssues() {issuesLink.click();}


    public void goToAgiles() {agileLink.click();}

    public void goToArticles() {articlesLink.click();}

    public boolean isDashboardDisplayed() {
        try {
            return newWidgetButton.isDisplayed() || userMenu.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void logout() {
        userMenu.click();
        logoutButton.click();
    }
}