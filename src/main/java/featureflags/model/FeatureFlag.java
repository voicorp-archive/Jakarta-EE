package featureflags.model;

import featureflags.validation.FlagKey;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "feature_flags")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class FeatureFlag implements Serializable {

    @Id
    private UUID id;

    @Version
    private Long version;

    @NotBlank
    @Size(max = 50)
    @FlagKey
    @Column(name = "flag_key")
    private String key;

    @Size(max = 200)
    private String description;

    private boolean enabled;

    @NotNull
    @Enumerated(EnumType.STRING)
    private FlagPurpose purpose;

    private LocalDate reviewOn;

    private LocalDateTime creationDateTime;

    private LocalDateTime updateDateTime;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    @PrePersist
    void updateCreationDateTime() {
        creationDateTime = LocalDateTime.now();
    }

    @PreUpdate
    void updateUpdateDateTime() {
        updateDateTime = LocalDateTime.now();
    }

}
