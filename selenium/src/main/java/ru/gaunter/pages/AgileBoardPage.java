package ru.gaunter.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AgileBoardPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//button[@data-test='Новая карточка']")
    private WebElement newCardButton;
    @FindBy(xpath = "//textarea[@data-test='summary']")
    private WebElement titleField;
    @FindBy(xpath = "//button[@data-test='submit-button']")
    private WebElement createButton;
    @FindBy(css = "span[class='yt-agile-board__title']")
    private WebElement agileBoardTitle;

    public AgileBoardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,10), this);
    }


    public void createCard(String title) {

        newCardButton.click();

        titleField.sendKeys(title);

        createButton.click();
    }

    public boolean isCardCreated() {
        return agileBoardTitle.isDisplayed();
    }

}