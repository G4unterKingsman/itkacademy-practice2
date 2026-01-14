package ru.gaunter.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Issue {

    @JsonProperty("id")
    private String id;

    @JsonProperty("summary")
    private String summary;

    @JsonProperty("description")
    private String description;

    @JsonProperty("project")
    private Project project;

    @JsonProperty("$type")
    private String type;

    public Issue(String summary, String description, Project project) {
        this.summary = summary;
        this.description = description;
        this.project = project;
    }
}
