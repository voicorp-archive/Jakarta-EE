package pl.edu.pg.eti.kask.featureflags.model;

/**
 * Why a feature flag exists.
 */
public enum FlagPurpose {

    /**
     * Introduces a new feature.
     */
    RELEASE,

    /**
     * Controls how an existing feature operates.
     */
    OPERATIONAL

}
