package ru.gaunter.utils;

import io.restassured.RestAssured;

public class YouTrackClient {
    public static final String BASE_URL = "http://localhost:8080";
    public static final String PERMANENT_TOKEN = "perm-YWRtaW4=.NDEtMA==.ugZMCDMAMQNVEfRENNJV8bZXb7kqBL";
    public static final String PROJECT_NAME = "TEST";
    public static final String PROJECT_ID = "0-1";
    public static final String API_PATH = "/api";

    static {
        RestAssured.baseURI = BASE_URL;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

}
