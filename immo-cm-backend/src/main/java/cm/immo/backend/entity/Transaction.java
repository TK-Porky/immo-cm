package cm.immo.backend.entity;

import cm.immo.common.enums.PaymentMethod;
import cm.immo.common.enums.PaymentStatus;
import cm.immo.common.enums.TransactionType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entité JPA représentant une transaction immobilière (vente ou location).
 */
@Entity
@Table(name = "transactions")
@NamedQueries({
    @NamedQuery(name = Transaction.FIND_ALL,
                query = "SELECT t FROM Transaction t ORDER BY t.transactionDate DESC"),
    @NamedQuery(name = Transaction.FIND_BY_CLIENT,
                query = "SELECT t FROM Transaction t WHERE t.client.id = :clientId ORDER BY t.transactionDate DESC"),
    @NamedQuery(name = Transaction.FIND_BY_PROPERTY,
                query = "SELECT t FROM Transaction t WHERE t.property.id = :propertyId ORDER BY t.transactionDate DESC"),
    @NamedQuery(name = Transaction.COUNT_ALL,
                query = "SELECT COUNT(t) FROM Transaction t")
})
public class Transaction extends BaseEntity {

    public static final String FIND_ALL         = "Transaction.findAll";
    public static final String FIND_BY_CLIENT   = "Transaction.findByClient";
    public static final String FIND_BY_PROPERTY = "Transaction.findByProperty";
    public static final String COUNT_ALL        = "Transaction.countAll";

    @NotNull @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type", nullable = false, length = 20)
    private TransactionType transactionType;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_id", nullable = false)
    private Property property;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agent_id")
    private Agent agent;

    @NotNull @DecimalMin("0.0")
    @Column(name = "amount_xaf", nullable = false, precision = 15, scale = 2)
    private BigDecimal amountXAF;

    @NotNull @Enumerated(EnumType.STRING)
    @Column(name = "payment_method", nullable = false, length = 30)
    private PaymentMethod paymentMethod;

    @NotNull @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false, length = 20)
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    @Column(name = "transaction_date", nullable = false)
    private LocalDateTime transactionDate;

    @Column(length = 500)
    private String notes;

    @PrePersist
    @Override
    protected void onPrePersist() {
        super.onPrePersist();
        if (transactionDate == null) {
            transactionDate = LocalDateTime.now();
        }
    }

    // ── Accessors ───────────────────────────────────────────────────────────

    public TransactionType getTransactionType()              { return transactionType; }
    public void setTransactionType(TransactionType tt)       { this.transactionType = tt; }
    public Property getProperty()                            { return property; }
    public void setProperty(Property property)               { this.property = property; }
    public Client getClient()                                { return client; }
    public void setClient(Client client)                     { this.client = client; }
    public Agent getAgent()                                  { return agent; }
    public void setAgent(Agent agent)                        { this.agent = agent; }
    public BigDecimal getAmountXAF()                         { return amountXAF; }
    public void setAmountXAF(BigDecimal amountXAF)           { this.amountXAF = amountXAF; }
    public PaymentMethod getPaymentMethod()                  { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod pm)           { this.paymentMethod = pm; }
    public PaymentStatus getPaymentStatus()                  { return paymentStatus; }
    public void setPaymentStatus(PaymentStatus ps)           { this.paymentStatus = ps; }
    public LocalDateTime getTransactionDate()                { return transactionDate; }
    public void setTransactionDate(LocalDateTime td)         { this.transactionDate = td; }
    public String getNotes()                                 { return notes; }
    public void setNotes(String notes)                       { this.notes = notes; }
}
