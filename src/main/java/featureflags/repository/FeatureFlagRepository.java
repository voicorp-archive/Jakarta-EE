package featureflags.repository;

import featureflags.model.FeatureFlag;
import featureflags.model.FeatureFlag_;
import featureflags.model.FlagFilter;
import featureflags.model.Project;
import featureflags.model.User_;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class FeatureFlagRepository {

    @Inject
    private EntityManager em;

    public List<FeatureFlag> findAll() {
        CriteriaQuery<FeatureFlag> query = em.getCriteriaBuilder().createQuery(FeatureFlag.class);
        query.select(query.from(FeatureFlag.class));
        return em.createQuery(query).getResultList();
    }

    public List<FeatureFlag> findAllByOwnerLogin(String login) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<FeatureFlag> query = cb.createQuery(FeatureFlag.class);
        Root<FeatureFlag> root = query.from(FeatureFlag.class);
        query.select(root).where(cb.equal(root.get(FeatureFlag_.owner).get(User_.login), login));
        return em.createQuery(query).getResultList();
    }

    public List<FeatureFlag> findAllByProject(Project project, String ownerLogin, FlagFilter filter) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<FeatureFlag> query = cb.createQuery(FeatureFlag.class);
        Root<FeatureFlag> root = query.from(FeatureFlag.class);
        List<Predicate> predicates = new ArrayList<>();
        predicates.add(cb.equal(root.get(FeatureFlag_.project), project));
        if (ownerLogin != null) {
            predicates.add(cb.equal(root.get(FeatureFlag_.owner).get(User_.login), ownerLogin));
        }
        if (filter.getKey() != null && !filter.getKey().isBlank()) {
            predicates.add(cb.like(cb.lower(root.get(FeatureFlag_.key)), "%" + filter.getKey().toLowerCase() + "%"));
        }
        if (filter.getDescription() != null && !filter.getDescription().isBlank()) {
            predicates.add(cb.like(cb.lower(root.get(FeatureFlag_.description)),
                    "%" + filter.getDescription().toLowerCase() + "%"));
        }
        if (filter.getEnabled() != null) {
            predicates.add(cb.equal(root.get(FeatureFlag_.enabled), filter.getEnabled()));
        }
        if (filter.getPurpose() != null) {
            predicates.add(cb.equal(root.get(FeatureFlag_.purpose), filter.getPurpose()));
        }
        if (filter.getReviewOn() != null) {
            predicates.add(cb.equal(root.get(FeatureFlag_.reviewOn), filter.getReviewOn()));
        }
        if (filter.getOwner() != null) {
            predicates.add(cb.equal(root.get(FeatureFlag_.owner), filter.getOwner()));
        }
        if (filter.getVersion() != null) {
            predicates.add(cb.equal(root.get(FeatureFlag_.version), filter.getVersion()));
        }
        if (filter.getCreationDate() != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get(FeatureFlag_.creationDateTime),
                    filter.getCreationDate().atStartOfDay()));
            predicates.add(cb.lessThan(root.get(FeatureFlag_.creationDateTime),
                    filter.getCreationDate().plusDays(1).atStartOfDay()));
        }
        if (filter.getUpdateDate() != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get(FeatureFlag_.updateDateTime),
                    filter.getUpdateDate().atStartOfDay()));
            predicates.add(cb.lessThan(root.get(FeatureFlag_.updateDateTime),
                    filter.getUpdateDate().plusDays(1).atStartOfDay()));
        }
        query.select(root)
                .where(predicates.toArray(Predicate[]::new))
                .orderBy(cb.asc(root.get(FeatureFlag_.key)));
        return em.createQuery(query).getResultList();
    }

    public Optional<FeatureFlag> find(UUID id) {
        return Optional.ofNullable(em.find(FeatureFlag.class, id));
    }

    public void create(FeatureFlag flag) {
        em.persist(flag);
    }

    public void update(FeatureFlag flag) {
        em.merge(flag);
        em.flush();
    }

    public void delete(FeatureFlag flag) {
        em.remove(em.merge(flag));
    }

}
