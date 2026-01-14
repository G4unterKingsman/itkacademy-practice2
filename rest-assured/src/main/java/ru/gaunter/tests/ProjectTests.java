package ru.gaunter.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import ru.gaunter.dto.Project;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.*;


@Execution(ExecutionMode.CONCURRENT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProjectTests extends BaseTest {

    @Test
    @DisplayName("POS Получение всех проектов")
    void getAllIssue() {
        Project[] projects = given()
                .spec(requestSpec)
                .queryParam("fields", "id,name,shortName")
                .when()
                .get("/admin/projects")
                .then()
                .statusCode(200)
                .extract()
                .as(Project[].class);

        for (Project project : projects) {
            assertNotNull(project.getId());
        }

    }

    @Test
    @DisplayName("POS Получение проекта по ID")
    void getProjectById() {
        given()
                .spec(requestSpec)
                .queryParam("fields", "id")
                .when()
                .get("/admin/projects/" + testProject.getId())
                .then()
                .statusCode(200)
                .body("id", equalTo(testProject.getId()))
                .extract()
                .as(Project.class);
    }

    @Test
    @DisplayName("NEG Получение проекта с несуществующим ID")
    void getProjectByInvalidId() {
        given()
                .spec(requestSpec)
                .queryParam("fields", "id")
                .when()
                .get("/admin/projects/" + "INVALID_ID")
                .then()
                .statusCode(404)
                .extract()
                .response();
    }

    @Test
    @DisplayName("NEG Запрос с невалидным токеном авторизации")
    void requestWithInvalidToken() {
        Response response = given()
                .header("Authorization", "Bearer INVALID_TOKEN")
                .get("/projects")
                .then()
                .statusCode(401)
                .extract()
                .response();

    }

}