package ru.gaunter.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import ru.gaunter.api.IssueApi;
import ru.gaunter.dto.Issue;
import ru.gaunter.dto.Project;
import ru.gaunter.spec.IssueRequestSpecs;

import java.util.ArrayList;
import java.util.List;

public class BaseTest {

    protected static Project testProject;
    protected List<String> createdIssues = new ArrayList<>();

    @BeforeAll
    public static void setUp() {
        testProject = IssueRequestSpecs.getTestProject();
    }

    @AfterEach
    public void cleanup() {
        for (String issueId : createdIssues) {
            try {
                IssueApi.deleteIssue(issueId);
            } catch (Exception e) {
                System.err.println("Не удалось удалить задачу " + issueId + ": " + e.getMessage());
            }
        }
        createdIssues.clear();
    }

    protected String createTestIssue(String summary, String description) {
        Issue issue = new Issue(summary, description, testProject);
        Issue created = IssueApi.createIssue(issue);

        createdIssues.add(created.getId());

        return created.getId();
    }
}