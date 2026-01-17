package ru.gaunter.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ArticlesBoardPage extends BasePage{

    @FindBy(xpath = "//a[@data-test='articlesCreateButtonContainer']")
    private WebElement newArticleButton;
    @FindBy(xpath = "//input[@data-test='summary']")
    private WebElement titleField;
    @FindBy(xpath = "//button[@data-test='publish-button']")
    private WebElement createButton;

    public ArticlesBoardPage(WebDriver driver) {
        super(driver, 5);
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