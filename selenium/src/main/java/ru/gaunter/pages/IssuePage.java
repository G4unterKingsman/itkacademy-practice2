package ru.gaunter.pages;


import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class IssuePage extends BasePage {
    @FindBy(xpath = "//textarea[@data-test='summary']")
    private WebElement titleField;

    @FindBy(xpath = "//button[@data-test='submit-button']")
    private WebElement createButton;

    @FindBy(xpath = "//button[@data-test='ring-dialog-close-button']")
    private WebElement closeDialogButton;

    @FindBy(xpath = "//a[@data-test='createIssueButton']")
    private WebElement newIssues;

    @FindBy(xpath = "//button[@data-test='ring-select__focus']")
    private WebElement searchIssueForm;

    @FindBy(css = ".summary__b71b a")
    private WebElement foundIssue;

    public IssuePage(WebDriver driver) {
        super(driver, 5);
    }

    public void createIssue(String title) {
        newIssues.click();
        titleField.sendKeys(title);
        createButton.click();
    }

    public boolean isIssueCreated(String expectedTitle) {
        WebElement issueElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-test='ticket-summary']")
                )
        );
        return issueElement.getText().contains(expectedTitle);
    }

    public String findIssueByTittle(String title) {
        searchIssueForm.sendKeys(title);
        searchIssueForm.sendKeys(Keys.ENTER);
        return foundIssue.getText();
    }

    public void closeDialog() {
        WebElement issueElement = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//button[@data-test='ring-dialog-close-button']")
                )
        );
        issueElement.click();
    }
}