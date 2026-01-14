package ru.gaunter.tests;


import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.gaunter.BaseTest;
import ru.gaunter.pages.DashboardPage;
import ru.gaunter.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;


@Execution(ExecutionMode.CONCURRENT)
public class DashboardTest extends BaseTest {
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @BeforeEach
    public void initPages() {
        loginPage = new LoginPage(getDriver());
        dashboardPage = new DashboardPage(getDriver());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/data.csv", numLinesToSkip = 1)
    @DisplayName("Выход из системы")
    public void testLogout(String username,String password) {
        loginPage.login(username, password);

        assertTrue(dashboardPage.isDashboardDisplayed());
        dashboardPage.logout();
        assertTrue(loginPage.isLoginFormDisplayed());
    }
}
