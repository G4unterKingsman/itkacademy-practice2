package ru.gaunter.tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.gaunter.api.IssueApi;
import ru.gaunter.dto.Issue;
import ru.gaunter.dto.Project;
import ru.gaunter.spec.ResponseSpecs;
import ru.gaunter.utils.YouTrackClient;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты управления задачами в YouTrack")
@Execution(ExecutionMode.CONCURRENT)
public class IssueTests extends BaseTest {

    private static String generateUniqueTestId() {
        return String.valueOf(System.currentTimeMillis());
    }

    @DisplayName("POS Создание задачи с валидными данными")
    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    void createIssueWithValidData(String summary, String description) {

        String testId = generateUniqueTestId();
        String expectedSummary = summary + testId;
        String expectedDescription = description + testId;

        Issue createdIssue = IssueApi.createIssue(new Issue(expectedSummary, expectedDescription, testProject));

        assertNotNull(createdIssue.getId(), "ID задачи не должен быть null");
        assertEquals(expectedSummary, createdIssue.getSummary());

        createdIssues.add(createdIssue.getId());
    }


    @DisplayName("POS Получение задачи по существующему ID")
    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    void getIssueById(String summary, String description) {
        String testId = generateUniqueTestId();
        String expectedSummary = summary + testId;

        String issueId = createTestIssue(expectedSummary, description + testId);
        Issue retrievedIssue = IssueApi.getIssue(issueId, "id", "summary");

        assertEquals(issueId, retrievedIssue.getId());
        assertEquals(expectedSummary, retrievedIssue.getSummary());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    @DisplayName("POS Удаление задачи по существующему ID")
    void deleteIssueById(String summary, String description) {
        String testId = generateUniqueTestId();
        String issueId = createTestIssue(summary + testId, description + testId);

        IssueApi.deleteIssue(issueId);

        // удаляет из списка очистки
        createdIssues.remove(issueId);

        given()
                .spec(IssueApi.getBaseSpec())
                .when()
                .get("/issues/{id}", issueId)
                .then()
                .spec(ResponseSpecs.notFoundResponse());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    @DisplayName("POS Обновление summary существующей задачи")
    void updateIssueSummary(String summary, String description) {
        String testId = generateUniqueTestId();
        String newSummary = "NEW_" + summary + testId;
        String issueId = createTestIssue(summary + testId, description + testId);

        Issue updatedIssue = IssueApi.updateIssue(
                issueId,
                new Issue(newSummary, description, testProject),
                "id", "summary"
        );

        assertEquals(newSummary, updatedIssue.getSummary(), "Summary задачи должен обновиться");

        Issue verifiedIssue = IssueApi.getIssue(issueId, "id", "summary");
        assertEquals(newSummary, verifiedIssue.getSummary());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    @DisplayName("NEG Создание задачи без summary")
    void createIssueWithoutSummary(String description) {
        String testId = generateUniqueTestId();

        IssueApi.createIssueRaw(new Issue(null, description + testId, testProject))
                .then()
                .spec(ResponseSpecs.badRequestResponse());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    @DisplayName("NEG Создание задачи с пустым summary")
    void createIssueWithEmptySummary(String description) {
        String testId = generateUniqueTestId();

        IssueApi.createIssueRaw(new Issue("", description + testId, testProject))
                .then()
                .spec(ResponseSpecs.badRequestResponse());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    @DisplayName("NEG Создание задачи в несуществующем проекте")
    void createIssueWithNotExistProject(String summary, String description) {
        String testId = generateUniqueTestId();

        IssueApi.createIssueRaw(
                        new Issue(summary + testId, description + testId, new Project("NOT_EXIST_PROJECT"))
                )
                .then()
                .spec(ResponseSpecs.badRequestResponse());
    }

    @Test
    @DisplayName("NEG Получение задачи с несуществующим ID")
    void getIssueByIdWithNotExistId() {
        String nonExistentId = "NON_EXIST_" + generateUniqueTestId();

        given()
                .spec(IssueApi.getBaseSpec())
                .when()
                .get("/issues/{id}", nonExistentId)
                .then()
                .spec(ResponseSpecs.notFoundResponse());
    }

    @Test
    @DisplayName("NEG Запрос с невалидным токеном авторизации")
    void requestWithInvalidToken() {
        given()
                .baseUri(YouTrackClient.BASE_URL)
                .basePath(YouTrackClient.API_PATH)
                .header("Authorization", "Bearer INVALID_TOKEN_" + generateUniqueTestId())
                .when()
                .get("/issues")
                .then()
                .spec(ResponseSpecs.unauthorizedResponse());
    }
}