package ru.gaunter.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AgileBoardPage extends BasePage{

    @FindBy(xpath = "//button[@data-test='Новая карточка']")
    private WebElement newCardButton;
    @FindBy(xpath = "//textarea[@data-test='summary']")
    private WebElement titleField;
    @FindBy(xpath = "//button[@data-test='submit-button']")
    private WebElement createButton;
    @FindBy(css = "span[class='yt-agile-board__title']")
    private WebElement agileBoardTitle;

    public AgileBoardPage(WebDriver driver) {
        super(driver, 5);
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