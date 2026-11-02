package featureflags.dto;

import featureflags.model.Project;

public record PatchProjectRequest(String name, String description, Boolean archived) {

    public void applyTo(Project project) {
        if (name != null) {
            project.setName(name);
        }
        if (description != null) {
            project.setDescription(description);
        }
        if (archived != null) {
            project.setArchived(archived);
        }
    }

}
