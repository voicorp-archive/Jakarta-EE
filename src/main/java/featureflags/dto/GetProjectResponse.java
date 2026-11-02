package featureflags.dto;

import featureflags.model.Project;

import java.time.LocalDate;
import java.util.UUID;

public record GetProjectResponse(UUID id, String name, String description, LocalDate createdOn, boolean archived) {

    public static GetProjectResponse from(Project project) {
        return new GetProjectResponse(project.getId(), project.getName(), project.getDescription(),
                project.getCreatedOn(), project.isArchived());
    }

}
