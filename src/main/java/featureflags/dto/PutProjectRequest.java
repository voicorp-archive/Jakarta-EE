package featureflags.dto;

import featureflags.model.Project;

import java.time.LocalDate;
import java.util.UUID;

public record PutProjectRequest(String name, String description, boolean archived) {

    public Project toProject(UUID id, LocalDate createdOn) {
        return Project.builder()
                .id(id)
                .name(name)
                .description(description)
                .createdOn(createdOn)
                .archived(archived)
                .build();
    }

}
