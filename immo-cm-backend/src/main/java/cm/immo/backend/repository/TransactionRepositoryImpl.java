package cm.immo.backend.repository;

import cm.immo.backend.entity.Transaction;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class TransactionRepositoryImpl implements TransactionRepository {

    @PersistenceContext(unitName = "immoCmPU")
    private EntityManager em;

    @Override
    public Transaction save(Transaction transaction) {
        if (transaction.getId() == null) {
            em.persist(transaction);
            return transaction;
        }
        return em.merge(transaction);
    }

    @Override
    public Optional<Transaction> findById(Long id) {
        return Optional.ofNullable(em.find(Transaction.class, id));
    }

    @Override
    public List<Transaction> findAll() {
        return em.createNamedQuery(Transaction.FIND_ALL, Transaction.class).getResultList();
    }

    @Override
    public List<Transaction> findByClient(Long clientId) {
        return em.createNamedQuery(Transaction.FIND_BY_CLIENT, Transaction.class)
                .setParameter("clientId", clientId)
                .getResultList();
    }

    @Override
    public List<Transaction> findByProperty(Long propertyId) {
        return em.createNamedQuery(Transaction.FIND_BY_PROPERTY, Transaction.class)
                .setParameter("propertyId", propertyId)
                .getResultList();
    }

    @Override
    public void delete(Transaction transaction) {
        em.remove(em.contains(transaction) ? transaction : em.merge(transaction));
    }

    @Override
    public long count() {
        return em.createNamedQuery(Transaction.COUNT_ALL, Long.class).getSingleResult();
    }
}
