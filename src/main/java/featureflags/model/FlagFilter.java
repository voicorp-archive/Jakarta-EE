package featureflags.model;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

@Getter
@Setter
public class FlagFilter implements Serializable {

    private String key;

    private String description;

    private Boolean enabled;

    private FlagPurpose purpose;

    private LocalDate reviewOn;

    private User owner;

    private Long version;

    private LocalDate creationDate;

    private LocalDate updateDate;

}
