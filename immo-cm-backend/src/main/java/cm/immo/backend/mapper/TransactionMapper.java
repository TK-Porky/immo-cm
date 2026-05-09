package cm.immo.backend.mapper;

import cm.immo.backend.entity.Transaction;
import cm.immo.common.dto.TransactionDTO;
import cm.immo.common.enums.PaymentStatus;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * Mapper CDI pour les conversions Transaction ↔ TransactionDTO.
 */
@ApplicationScoped
public class TransactionMapper {

    public TransactionDTO toDTO(Transaction t) {
        if (t == null) return null;
        TransactionDTO d = new TransactionDTO();
        d.setId(t.getId());
        d.setTransactionType(t.getTransactionType());
        d.setAmountXAF(t.getAmountXAF());
        d.setPaymentMethod(t.getPaymentMethod());
        d.setPaymentStatus(t.getPaymentStatus());
        d.setTransactionDate(t.getTransactionDate());
        d.setNotes(t.getNotes());
        d.setCreatedAt(t.getCreatedAt());
        d.setUpdatedAt(t.getUpdatedAt());

        if (t.getProperty() != null) {
            d.setPropertyId(t.getProperty().getId());
            d.setPropertyTitle(t.getProperty().getTitle());
        }
        if (t.getClient() != null) {
            d.setClientId(t.getClient().getId());
            d.setClientFullName(t.getClient().getFirstName() + " " + t.getClient().getLastName());
        }
        if (t.getAgent() != null) {
            d.setAgentId(t.getAgent().getId());
            d.setAgentFullName(t.getAgent().getFirstName() + " " + t.getAgent().getLastName());
        }
        return d;
    }

    /**
     * Crée une entité Transaction à partir du DTO.
     * Note : les relations (property, client, agent) doivent être résolues par le service.
     */
    public Transaction toEntity(TransactionDTO d) {
        if (d == null) return null;
        Transaction t = new Transaction();
        t.setTransactionType(d.getTransactionType());
        t.setAmountXAF(d.getAmountXAF());
        t.setPaymentMethod(d.getPaymentMethod());
        t.setPaymentStatus(d.getPaymentStatus() != null ? d.getPaymentStatus() : PaymentStatus.PENDING);
        t.setTransactionDate(d.getTransactionDate());
        t.setNotes(d.getNotes());
        return t;
    }
}
