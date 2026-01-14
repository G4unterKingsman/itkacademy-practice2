package ru.gaunter.tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.gaunter.BaseTest;
import ru.gaunter.pages.AgileBoardPage;
import ru.gaunter.pages.DashboardPage;
import ru.gaunter.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;


@Execution(ExecutionMode.CONCURRENT)
public class AgileBoardTest extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private AgileBoardPage agileBoardPage;

    @BeforeEach
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        dashboardPage = new DashboardPage(getDriver());
        agileBoardPage = new AgileBoardPage(getDriver());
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
    @DisplayName("Создание карточки")
    public void testCreateNewAgileCard(String username, String password, String summary) {

        loginPage.login(username, password);

        dashboardPage.goToAgiles();

        agileBoardPage.createCard(summary);

        assertTrue(agileBoardPage.isCardCreated(),"Должна создастся новая карточка ");
    }

}
