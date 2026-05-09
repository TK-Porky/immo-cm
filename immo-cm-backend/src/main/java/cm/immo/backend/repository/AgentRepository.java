package cm.immo.backend.repository;

import cm.immo.backend.entity.Agent;
import java.util.List;
import java.util.Optional;

/** Contrat d'accès aux données pour les agents immobiliers. */
public interface AgentRepository {
    Agent save(Agent agent);
    Optional<Agent> findById(Long id);
    List<Agent> findAll();
    Optional<Agent> findByEmail(String email);
    void delete(Agent agent);
    long count();
}
