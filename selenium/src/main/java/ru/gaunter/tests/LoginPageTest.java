package ru.gaunter.tests;


import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.gaunter.BaseTest;
import ru.gaunter.pages.DashboardPage;
import ru.gaunter.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LoginPageTest extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @BeforeEach
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        dashboardPage = new DashboardPage(getDriver());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/data.csv", numLinesToSkip = 1)
    @DisplayName("Вход в систему")
    public void testSuccessfulLogin(String username,String password) {

        loginPage.login(username, password);
        assertTrue(dashboardPage.isDashboardDisplayed(),
                "После успешного входа должен отображаться дашборд");

        dashboardPage.logout();

        assertTrue(loginPage.isLoginFormDisplayed(), "При неуспешном входе должна отображаться форма логина");
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/data.csv", numLinesToSkip = 1)
    @DisplayName("Выход из системы")
    public void testLogout(String username,String password) {
        loginPage.login(username, password);
        assertTrue(dashboardPage.isDashboardDisplayed(),
                "После успешного входа должен отображаться дашборд");
    }

    @Test
    @DisplayName("Неуспешный вход с неверными данными")
    public void testFailedLogin() {
        loginPage.login("wrong", "data");

        assertTrue(loginPage.isLoginFormDisplayed(),
                "При неуспешном входе должна отображаться форма логина");

    }

}
