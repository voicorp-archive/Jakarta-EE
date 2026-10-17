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

    public List<FeatureFlag> findAllByProject(Project project) {
        return em.createQuery("SELECT f FROM FeatureFlag f WHERE f.project = :project", FeatureFlag.class)
                .setParameter("project", project)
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
