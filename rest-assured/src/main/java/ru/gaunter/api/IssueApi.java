package ru.gaunter.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ru.gaunter.dto.Issue;
import ru.gaunter.spec.IssueRequestSpecs;
import ru.gaunter.spec.ResponseSpecs;

import static io.restassured.RestAssured.given;

public class IssueApi {

    public static RequestSpecification getBaseSpec() {
        return IssueRequestSpecs.baseRequest();
    }

    public static Issue createIssue(Issue issue) {
        return given()
                .spec(IssueRequestSpecs.baseRequest())
                .body(issue)
                .queryParam("fields", "id,summary,description")
                .when()
                .post("/issues")
                .then()
                .spec(ResponseSpecs.successResponse())
                .extract()
                .as(Issue.class);
    }

    public static Issue getIssue(String issueId, String... fields) {
        return given()
                .spec(IssueRequestSpecs.requestWithFields(fields))
                .when()
                .get("/issues/{id}", issueId)
                .then()
                .spec(ResponseSpecs.successResponse())
                .extract()
                .as(Issue.class);
    }

    public static void deleteIssue(String issueId) {
        given()
                .spec(IssueRequestSpecs.baseRequest())
                .when()
                .delete("/issues/{id}", issueId)
                .then()
                .statusCode(200);
    }

    public static Issue updateIssue(String issueId, Issue issue, String... fields) {
        return given()
                .spec(IssueRequestSpecs.requestWithFields(fields))
                .body(issue)
                .when()
                .post("/issues/{id}", issueId)
                .then()
                .spec(ResponseSpecs.successResponse())
                .extract()
                .as(Issue.class);
    }

    public static Response createIssueRaw(Issue issue) {
        return given()
                .spec(IssueRequestSpecs.baseRequest())
                .body(issue)
                .when()
                .post("/issues");
    }
}
