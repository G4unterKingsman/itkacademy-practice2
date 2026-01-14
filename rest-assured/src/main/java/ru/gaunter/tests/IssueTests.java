package ru.gaunter.tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.gaunter.dto.Issue;
import ru.gaunter.dto.Project;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
@DisplayName("Тесты управления задачами в YouTrack")
public class IssueTests extends BaseTest {

    private static String generateUniqueTestId() {
        return String.valueOf(System.currentTimeMillis());
    }

    @DisplayName("POS Создание задачи с валидными данными")
    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    void createIssueWithValidData(String summary, String description) {
        String testId = generateUniqueTestId();

        Issue createdIssue = given()
                .spec(requestSpec)
                .body(new Issue(summary + testId, description + testId, testProject))
                .when()
                .post("/issues")
                .then()
                .statusCode(200)
                .extract()
                .as(Issue.class);

        assertNotNull(createdIssue.getId(), "ID задачи не должен быть null");

        cleanupIssue(createdIssue.getId());
    }

    @Test
    @DisplayName("POS Получение задачи по существующему ID")
    void getIssueById() {
        String testId = generateUniqueTestId();
        String issueId = createIssueForTest("Test_" + testId, "Description_" + testId);
        Issue retrievedIssue = given()
                .spec(requestSpec)
                .queryParam("fields", "id,summary")
                .when()
                .get("/issues/" + issueId)
                .then()
                .statusCode(200)
                .body("id", equalTo(issueId))
                .body("summary", equalTo("Test_" + testId))
                .extract()
                .as(Issue.class);

        assertEquals(issueId, retrievedIssue.getId());

        cleanupIssue(issueId);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    @DisplayName("POS Удаление задачи по существующему ID")
    void deleteIssueById(String summary, String description) {
        String testId = generateUniqueTestId();
        String issueId = createIssueForTest(summary + testId, description + testId);

        given()
                .spec(requestSpec)
                .when()
                .delete("/issues/" + issueId)
                .then()
                .statusCode(200);

        given()
                .spec(requestSpec)
                .when()
                .get("/issues/" + issueId)
                .then()
                .statusCode(404);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    @DisplayName("POS Обновление summary существующей задачи")
    void updateIssueSummary(String summary, String description) {
        String testId = generateUniqueTestId();
        String newSummary = "NEW_" + summary + testId;

        String issueId = createIssueForTest(summary + testId, description + testId);
        Issue updateRequest = new Issue(newSummary,description,testProject);

        Issue updatedIssue = given()
                .spec(requestSpec)
                .body(updateRequest)
                .queryParam("fields", "id,summary")
                .when()
                .post("/issues/" + issueId)
                .then()
                .statusCode(200)
                .extract()
                .as(Issue.class);

        assertEquals(newSummary, updatedIssue.getSummary(), "Summary задачи должен обновиться");

        given()
                .spec(requestSpec)
                .queryParam("fields", "id,summary")
                .when()
                .get("/issues/" + issueId)
                .then()
                .statusCode(200)
                .body("summary", equalTo(newSummary));

        cleanupIssue(issueId);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    @DisplayName("NEG Создание задачи без summary")
    void createIssueWithoutSummary(String description) {
        String testId = generateUniqueTestId();
        given()
                .spec(requestSpec)
                .body(new Issue(null, description + testId, testProject))
                .when()
                .post("/issues")
                .then()
                .statusCode(400)
                .body(not(emptyString()));
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    @DisplayName("NEG Создание задачи с пустым summary")
    void createIssueWithEmptySummary(String description) {
        String testId = generateUniqueTestId();
        Issue invalidIssue = new Issue("", description + testId, testProject);
        given()
                .spec(requestSpec)
                .body(invalidIssue)
                .when()
                .post("/issues")
                .then()
                .statusCode(400);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/issue.csv", numLinesToSkip = 1)
    @DisplayName("NEG Создание задачи в несуществующем проекте")
    void createIssueWithNotExistProject(String summary, String description) {
        String testId = generateUniqueTestId();
        Issue invalidIssue = new Issue(summary + testId, description + testId,
                new Project("NOT_EXIST_PROJECT"));

        given()
                .spec(requestSpec)
                .body(invalidIssue)
                .when()
                .post("/issues")
                .then()
                .statusCode(400);
    }

    @Test
    @DisplayName("NEG Получение задачи с несуществующим ID")
    void getIssueByIdWithNotExistId() {
        String nonExistentId = "NON_EXISTENT_" + generateUniqueTestId();

        given()
                .spec(requestSpec)
                .when()
                .get("/issues/" + nonExistentId)
                .then()
                .statusCode(404);
    }

    @Test
    @DisplayName("NEG Запрос с невалидным токеном авторизации")
    void requestWithInvalidToken() {
        given()
                .header("Authorization", "Bearer INVALID_TOKEN_" + generateUniqueTestId())
                .when()
                .get("/issues")
                .then()
                .statusCode(401);
    }


    private String createIssueForTest(String summary, String description) {
        return given()
                .spec(requestSpec)
                .body(new Issue(summary, description, testProject))
                .when()
                .post("/issues")
                .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getString("id");
    }

    private void cleanupIssue(String issueId) {
        try {
            given()
                    .spec(requestSpec)
                    .when()
                    .delete("/issues/" + issueId)
                    .then()
                    .statusCode(anyOf(is(200), is(204)));
        } catch (Exception e) {
            System.err.println("Не удалось удалить задачу " + issueId + ": " + e.getMessage());
        }
    }

}