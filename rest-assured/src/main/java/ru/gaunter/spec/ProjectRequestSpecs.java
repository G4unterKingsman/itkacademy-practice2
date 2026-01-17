package ru.gaunter.spec;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import ru.gaunter.utils.YouTrackClient;

public class ProjectRequestSpecs {

    private static final String AUTH_TOKEN = YouTrackClient.PERMANENT_TOKEN;

    public static RequestSpecification baseProjectRequest() {
        return new RequestSpecBuilder()
                .setBaseUri(YouTrackClient.BASE_URL)
                .setBasePath(YouTrackClient.API_PATH)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + AUTH_TOKEN)
                .log(LogDetail.ALL)
                .build();
    }

    public static RequestSpecification projectRequestWithFields(String... fields) {
        RequestSpecBuilder builder = new RequestSpecBuilder()
                .addRequestSpecification(baseProjectRequest());

        if (fields.length > 0) {
            builder.addQueryParam("fields", String.join(",", fields));
        }

        return builder.build();
    }

    public static RequestSpecification projectRequestWithInvalidToken() {
        return new RequestSpecBuilder()
                .setBaseUri(YouTrackClient.BASE_URL)
                .setBasePath(YouTrackClient.API_PATH)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer INVALID_TOKEN")
                .log(LogDetail.HEADERS)
                .build();
    }
}
