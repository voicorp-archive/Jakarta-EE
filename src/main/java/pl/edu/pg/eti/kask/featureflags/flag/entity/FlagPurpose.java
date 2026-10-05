package pl.edu.pg.eti.kask.featureflags.flag.entity;

/**
 * Classification of why a feature flag is used.
 */
public enum FlagPurpose {

    /**
     * Introduces a new feature.
     */
    RELEASE,

    /**
     * Controls an existing feature's operation.
     */
    OPERATIONAL

}
