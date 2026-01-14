package ru.gaunter.tests;


import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.gaunter.BaseTest;
import ru.gaunter.pages.DashboardPage;
import ru.gaunter.pages.IssuePage;
import ru.gaunter.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


@Execution(ExecutionMode.CONCURRENT)
public class IssueTest extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private IssuePage issuePage;

    @BeforeEach
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        dashboardPage = new DashboardPage(getDriver());
        issuePage = new IssuePage(getDriver());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/data.csv", numLinesToSkip = 1)
    @DisplayName("Выход из системы")
    public void testLogout(String username,String password) {
        loginPage.login(username, password);

        dashboardPage.goToIssues();

        dashboardPage.logout();

        assertTrue(loginPage.isLoginFormDisplayed());

    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/data.csv", numLinesToSkip = 1)
    @DisplayName("Создание новой задачи")
    public void testCreateNewIssue(String username, String password, String summary) {
        loginPage.login(username, password);

        dashboardPage.goToIssues();
        String issueTitle = summary + System.currentTimeMillis();
        issuePage.createIssue(issueTitle);

        assertTrue(issuePage.isIssueCreated(issueTitle));
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/data.csv", numLinesToSkip = 1)
    @DisplayName("Поиск созданной задачи")
    public void testFindIssueByTitle(String username, String password, String summary) {
        loginPage.login(username, password);

        dashboardPage.goToIssues();

        String issueTitle = summary + System.currentTimeMillis();
        issuePage.createIssue(issueTitle);

        issuePage.closeDialog();
        String findIssue = issuePage.findIssueByTittle(issueTitle);
        assertEquals(issueTitle,findIssue,"Названия задач должны совпасть");

    }

}
