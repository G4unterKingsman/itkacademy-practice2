package ru.gaunter.tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.Extensions;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import ru.gaunter.api.ProjectApi;
import ru.gaunter.dto.Project;
import ru.gaunter.spec.ResponseSpecs;
import ru.gaunter.utils.YouTrackClient;

import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.*;


@Execution(ExecutionMode.CONCURRENT)
class ProjectTests {

    private static final String TEST_PROJECT_ID = YouTrackClient.PROJECT_ID;

    @Test
    @DisplayName("POS Получение всех проектов")
    void getAllProjects() {
        Project[] projects = ProjectApi.getProjects("id", "name", "shortName");

        assertTrue(projects.length > 0, "Должен быть хотя бы один проект");

        for (Project project : projects) {
            assertNotNull(project.getId(), "ID проекта не должен быть null");
            assertNotNull(project.getName(), "Имя проекта не должно быть null");
        }
    }

    @Test
    @DisplayName("POS Получение проекта по существующему ID")
    void getProjectById() {
        Project project = ProjectApi.getProject(TEST_PROJECT_ID, "id", "name", "shortName");

        assertEquals(TEST_PROJECT_ID, project.getId(), "ID проекта должен совпадать");
        assertNotNull(project.getName(), "Имя проекта не должно быть null");
    }

    @Test
    @DisplayName("POS Получение проекта по ID с минимальным набором полей")
    void getProjectByIdWithMinimalFields() {
        Project project = ProjectApi.getProject(TEST_PROJECT_ID, "id");

        assertEquals(TEST_PROJECT_ID, project.getId(), "ID проекта должен совпадать");
    }

    @Test
    @DisplayName("NEG Запрос с невалидным токеном авторизации")
    void requestWithInvalidToken() {
        ProjectApi.getProjectsWithInvalidToken()
                .then()
                .spec(ResponseSpecs.unauthorizedResponse());
    }
}