package ru.gaunter.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.gaunter.BaseTest;
import ru.gaunter.pages.ArticlesBoardPage;
import ru.gaunter.pages.DashboardPage;
import ru.gaunter.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


@Execution(ExecutionMode.CONCURRENT)
public class ArticlesBoardTest extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private ArticlesBoardPage articlesBoardPage;

    @BeforeEach
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        dashboardPage = new DashboardPage(getDriver());
        articlesBoardPage = new ArticlesBoardPage(getDriver());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/data.csv", numLinesToSkip = 1)
    @DisplayName("Выход")
    public void testSuccessfulLogin(String username,String password) {
        loginPage.login(username, password);
        dashboardPage.goToAgiles();

        dashboardPage.logout();

        assertTrue(loginPage.isLoginFormDisplayed(), "Должна отобразиться форма логина");
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/data.csv", numLinesToSkip = 1)
    @DisplayName("Создание новой статьи")
    public void testCreateNewAgileCard(String username, String password, String summary) {
        loginPage.login(username, password);
        dashboardPage.goToArticles();

        articlesBoardPage.createArticle(summary);

        assertTrue(articlesBoardPage.isArticleCreated(),"Должна создастся новая статья ");
        assertEquals(articlesBoardPage.getArticleCreatedText(),summary,"Название статьи должно совпадать");
    }

}
