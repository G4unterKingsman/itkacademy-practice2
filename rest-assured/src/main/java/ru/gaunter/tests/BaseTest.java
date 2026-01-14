package ru.gaunter.tests;


import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;
import ru.gaunter.dto.Project;
import ru.gaunter.utils.YouTrackClient;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.basePath;
public class BaseTest {

    protected static RequestSpecification requestSpec;
    protected static Project testProject;

    @BeforeAll
    public static void setUp() {
        baseURI = YouTrackClient.BASE_URL;
        basePath = YouTrackClient.API_PATH;

        String authToken = YouTrackClient.PERMANENT_TOKEN;
        testProject = new Project(YouTrackClient.PROJECT_ID);

        requestSpec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + authToken)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();
    }
}
