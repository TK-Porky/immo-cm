package cm.immo.backend.repository;

import cm.immo.backend.entity.Agent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class AgentRepositoryImpl implements AgentRepository {

    @PersistenceContext(unitName = "immoCmPU")
    private EntityManager em;

    @Override
    public Agent save(Agent agent) {
        if (agent.getId() == null) {
            em.persist(agent);
            return agent;
        }
        return em.merge(agent);
    }

    @Override
    public Optional<Agent> findById(Long id) {
        return Optional.ofNullable(em.find(Agent.class, id));
    }

    @Override
    public List<Agent> findAll() {
        return em.createNamedQuery(Agent.FIND_ALL, Agent.class).getResultList();
    }

    @Override
    public Optional<Agent> findByEmail(String email) {
        List<Agent> results = em.createNamedQuery(Agent.FIND_BY_EMAIL, Agent.class)
                .setParameter("email", email)
                .getResultList();
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    @Override
    public void delete(Agent agent) {
        em.remove(em.contains(agent) ? agent : em.merge(agent));
    }

    @Override
    public long count() {
        return em.createNamedQuery(Agent.COUNT_ALL, Long.class).getSingleResult();
    }
}
