package cm.immo.backend.repository;

import cm.immo.backend.entity.Client;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ClientRepositoryImpl implements ClientRepository {

    @PersistenceContext(unitName = "immoCmPU")
    private EntityManager em;

    @Override
    public Client save(Client client) {
        if (client.getId() == null) {
            em.persist(client);
            return client;
        }
        return em.merge(client);
    }

    @Override
    public Optional<Client> findById(Long id) {
        return Optional.ofNullable(em.find(Client.class, id));
    }

    @Override
    public List<Client> findAll() {
        return em.createNamedQuery(Client.FIND_ALL, Client.class).getResultList();
    }

    @Override
    public Optional<Client> findByEmail(String email) {
        List<Client> results = em.createNamedQuery(Client.FIND_BY_EMAIL, Client.class)
                .setParameter("email", email)
                .getResultList();
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    @Override
    public void delete(Client client) {
        em.remove(em.contains(client) ? client : em.merge(client));
    }

    @Override
    public long count() {
        return em.createNamedQuery(Client.COUNT_ALL, Long.class).getSingleResult();
    }
}
