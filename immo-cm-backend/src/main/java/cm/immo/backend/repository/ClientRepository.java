package cm.immo.backend.repository;

import cm.immo.backend.entity.Client;
import java.util.List;
import java.util.Optional;

/** Contrat d'accès aux données pour les clients. */
public interface ClientRepository {
    Client save(Client client);
    Optional<Client> findById(Long id);
    List<Client> findAll();
    Optional<Client> findByEmail(String email);
    void delete(Client client);
    long count();
}
