package ru.gaunter.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ru.gaunter.dto.Project;
import ru.gaunter.spec.ProjectRequestSpecs;
import ru.gaunter.spec.ResponseSpecs;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class ProjectApi {

    public static Project[] getProjects(String... fields) {
        return given()
                .spec(ProjectRequestSpecs.projectRequestWithFields(fields))
                .when()
                .get("/admin/projects")
                .then()
                .spec(ResponseSpecs.successResponse())
                .extract()
                .as(Project[].class);
    }

    public static Project getProject(String projectId, String... fields) {
        return given()
                .spec(ProjectRequestSpecs.projectRequestWithFields(fields))
                .when()
                .get("/admin/projects/{id}", projectId)
                .then()
                .spec(ResponseSpecs.successResponse())
                .body("id", equalTo(projectId))
                .extract()
                .as(Project.class);
    }

    public static Response getProjectsWithInvalidToken(String... fields) {
        return given()
                .spec(ProjectRequestSpecs.projectRequestWithInvalidToken())
                .when()
                .get("/admin/projects");
    }
}
