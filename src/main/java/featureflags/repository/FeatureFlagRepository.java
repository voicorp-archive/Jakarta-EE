package featureflags.repository;

import featureflags.model.FeatureFlag;
import featureflags.model.Project;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class FeatureFlagRepository {

    @Inject
    private EntityManager em;

    public List<FeatureFlag> findAll() {
        return em.createQuery("SELECT f FROM FeatureFlag f", FeatureFlag.class).getResultList();
    }

    public List<FeatureFlag> findAllByOwnerLogin(String login) {
        return em.createQuery("SELECT f FROM FeatureFlag f WHERE f.owner.login = :login", FeatureFlag.class)
                .setParameter("login", login)
                .getResultList();
    }

    public List<FeatureFlag> findAllByProjectAndOwnerLogin(Project project, String login) {
        return em.createQuery("SELECT f FROM FeatureFlag f WHERE f.project = :project AND f.owner.login = :login"
                        + " ORDER BY f.key", FeatureFlag.class)
                .setParameter("project", project)
                .setParameter("login", login)
                .getResultList();
    }

    public Optional<FeatureFlag> find(UUID id) {
        return Optional.ofNullable(em.find(FeatureFlag.class, id));
    }

    public void create(FeatureFlag flag) {
        em.persist(flag);
    }

    public void update(FeatureFlag flag) {
        em.merge(flag);
    }

    public void delete(FeatureFlag flag) {
        em.remove(em.merge(flag));
    }

}
