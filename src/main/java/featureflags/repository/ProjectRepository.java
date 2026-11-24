package featureflags.repository;

import featureflags.model.Project;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaQuery;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class ProjectRepository {

    @Inject
    private EntityManager em;

    public List<Project> findAll() {
        CriteriaQuery<Project> query = em.getCriteriaBuilder().createQuery(Project.class);
        query.select(query.from(Project.class));
        return em.createQuery(query).getResultList();
    }

    public Optional<Project> find(UUID id) {
        return Optional.ofNullable(em.find(Project.class, id));
    }

    public void create(Project project) {
        em.persist(project);
    }

    public void update(Project project) {
        em.merge(project);
    }

    public void delete(Project project) {
        em.remove(em.merge(project));
    }

}
