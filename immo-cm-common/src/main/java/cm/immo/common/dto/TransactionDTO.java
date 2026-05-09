package cm.immo.common.dto;

import cm.immo.common.enums.PaymentMethod;
import cm.immo.common.enums.PaymentStatus;
import cm.immo.common.enums.TransactionType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** DTO pour une transaction immobilière (vente ou location). */
public class TransactionDTO implements Serializable {

    private Long id;

    @NotNull(message = "Le type de transaction est obligatoire")
    private TransactionType transactionType;

    @NotNull(message = "Le bien immobilier est obligatoire")
    private Long propertyId;
    private String propertyTitle;   // lecture seule

    @NotNull(message = "Le client est obligatoire")
    private Long clientId;
    private String clientFullName;  // lecture seule

    private Long agentId;
    private String agentFullName;   // lecture seule

    @NotNull(message = "Le montant est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le montant doit être supérieur à zéro")
    private BigDecimal amountXAF;

    @NotNull(message = "Le moyen de paiement est obligatoire")
    private PaymentMethod paymentMethod;

    private PaymentStatus paymentStatus;

    private LocalDateTime transactionDate;

    @Size(max = 500, message = "Les notes ne doivent pas dépasser 500 caractères")
    private String notes;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // ── Accessors ───────────────────────────────────────────────────────────

    public Long getId()                                  { return id; }
    public void setId(Long id)                           { this.id = id; }
    public TransactionType getTransactionType()          { return transactionType; }
    public void setTransactionType(TransactionType tt)   { this.transactionType = tt; }
    public Long getPropertyId()                          { return propertyId; }
    public void setPropertyId(Long propertyId)           { this.propertyId = propertyId; }
    public String getPropertyTitle()                     { return propertyTitle; }
    public void setPropertyTitle(String pt)              { this.propertyTitle = pt; }
    public Long getClientId()                            { return clientId; }
    public void setClientId(Long clientId)               { this.clientId = clientId; }
    public String getClientFullName()                    { return clientFullName; }
    public void setClientFullName(String cfn)            { this.clientFullName = cfn; }
    public Long getAgentId()                             { return agentId; }
    public void setAgentId(Long agentId)                 { this.agentId = agentId; }
    public String getAgentFullName()                     { return agentFullName; }
    public void setAgentFullName(String afn)             { this.agentFullName = afn; }
    public BigDecimal getAmountXAF()                     { return amountXAF; }
    public void setAmountXAF(BigDecimal amountXAF)       { this.amountXAF = amountXAF; }
    public PaymentMethod getPaymentMethod()              { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod pm)       { this.paymentMethod = pm; }
    public PaymentStatus getPaymentStatus()              { return paymentStatus; }
    public void setPaymentStatus(PaymentStatus ps)       { this.paymentStatus = ps; }
    public LocalDateTime getTransactionDate()            { return transactionDate; }
    public void setTransactionDate(LocalDateTime td)     { this.transactionDate = td; }
    public String getNotes()                             { return notes; }
    public void setNotes(String notes)                   { this.notes = notes; }
    public LocalDateTime getCreatedAt()                  { return createdAt; }
    public void setCreatedAt(LocalDateTime ca)           { this.createdAt = ca; }
    public LocalDateTime getUpdatedAt()                  { return updatedAt; }
    public void setUpdatedAt(LocalDateTime ua)           { this.updatedAt = ua; }
}
