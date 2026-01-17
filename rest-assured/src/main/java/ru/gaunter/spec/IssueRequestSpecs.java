package ru.gaunter.spec;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import ru.gaunter.dto.Project;
import ru.gaunter.utils.YouTrackClient;

public class IssueRequestSpecs {

    private static final String AUTH_TOKEN = YouTrackClient.PERMANENT_TOKEN;
    private static final Project TEST_PROJECT = new Project(YouTrackClient.PROJECT_ID);

    public static RequestSpecification baseRequest() {
        return new RequestSpecBuilder()
                .setBaseUri(YouTrackClient.BASE_URL)
                .setBasePath(YouTrackClient.API_PATH)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + AUTH_TOKEN)
                .log(LogDetail.ALL)
                .build();
    }

    public static RequestSpecification requestWithFields(String... fields) {
        RequestSpecBuilder builder = new RequestSpecBuilder().addRequestSpecification(baseRequest());

        if (fields.length > 0) {
            builder.addQueryParam("fields", String.join(",", fields));
        }
        return builder.build();
    }

    public static Project getTestProject() {
        return TEST_PROJECT;
    }
}
