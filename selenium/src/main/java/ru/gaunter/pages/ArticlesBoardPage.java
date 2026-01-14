package ru.gaunter.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ArticlesBoardPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//a[@data-test='articlesCreateButtonContainer']")
    private WebElement newArticleButton;
    @FindBy(xpath = "//input[@data-test='summary']")
    private WebElement titleField;
    @FindBy(xpath = "//button[@data-test='publish-button']")
    private WebElement createButton;

    public ArticlesBoardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,10), this);
    }


    public void createArticle(String title) {

        newArticleButton.click();

        titleField.sendKeys(title);

        createButton.click();
    }

    public boolean isArticleCreated() {
        return titleField.isDisplayed();
    }


    public String  getArticleCreatedText() {
        return titleField.getAttribute("value");
    }
}