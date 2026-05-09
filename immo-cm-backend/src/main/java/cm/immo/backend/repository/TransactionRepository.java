package cm.immo.backend.repository;

import cm.immo.backend.entity.Transaction;
import java.util.List;
import java.util.Optional;

/** Contrat d'accès aux données pour les transactions immobilières. */
public interface TransactionRepository {
    Transaction save(Transaction transaction);
    Optional<Transaction> findById(Long id);
    List<Transaction> findAll();
    List<Transaction> findByClient(Long clientId);
    List<Transaction> findByProperty(Long propertyId);
    void delete(Transaction transaction);
    long count();
}
