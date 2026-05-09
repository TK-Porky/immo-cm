package cm.immo.backend.service.impl;

import cm.immo.backend.entity.Agent;
import cm.immo.backend.entity.Client;
import cm.immo.backend.entity.Property;
import cm.immo.backend.entity.Transaction;
import cm.immo.backend.mapper.TransactionMapper;
import cm.immo.backend.repository.AgentRepository;
import cm.immo.backend.repository.ClientRepository;
import cm.immo.backend.repository.PropertyRepository;
import cm.immo.backend.repository.TransactionRepository;
import cm.immo.backend.service.api.TransactionService;
import cm.immo.common.dto.TransactionDTO;
import cm.immo.common.enums.PropertyStatus;
import cm.immo.common.enums.TransactionType;
import cm.immo.common.exceptions.BusinessException;
import cm.immo.common.exceptions.EntityNotFoundException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;
import java.util.stream.Collectors;

/**
 * EJB Stateless — Service métier pour les transactions immobilières.
 * Applique les règles métier :
 *   - Un bien déjà SOLD ne peut pas être revendu.
 *   - La création d'une transaction met à jour le statut du bien.
 */
@Stateless
public class TransactionServiceImpl implements TransactionService {

    @Inject private TransactionRepository transactionRepo;
    @Inject private PropertyRepository propertyRepo;
    @Inject private ClientRepository clientRepo;
    @Inject private AgentRepository agentRepo;
    @Inject private TransactionMapper mapper;

    @Override
    public TransactionDTO createTransaction(TransactionDTO dto) throws BusinessException {
        // Résoudre les relations
        Property property = propertyRepo.findById(dto.getPropertyId())
                .orElseThrow(() -> new EntityNotFoundException("Bien", dto.getPropertyId()));
        Client client = clientRepo.findById(dto.getClientId())
                .orElseThrow(() -> new EntityNotFoundException("Client", dto.getClientId()));

        // Règle métier : un bien SOLD ne peut plus être vendu
        if (property.getStatus() == PropertyStatus.SOLD && dto.getTransactionType() == TransactionType.SALE) {
            throw new BusinessException("PROPERTY_ALREADY_SOLD",
                    "Le bien '" + property.getTitle() + "' est déjà vendu.");
        }

        Transaction transaction = mapper.toEntity(dto);
        transaction.setProperty(property);
        transaction.setClient(client);

        // Agent optionnel
        if (dto.getAgentId() != null) {
            Agent agent = agentRepo.findById(dto.getAgentId())
                    .orElseThrow(() -> new EntityNotFoundException("Agent", dto.getAgentId()));
            transaction.setAgent(agent);
        }

        // Mettre à jour le statut du bien
        if (dto.getTransactionType() == TransactionType.SALE) {
            property.setStatus(PropertyStatus.SOLD);
        } else if (dto.getTransactionType() == TransactionType.RENTAL) {
            property.setStatus(PropertyStatus.RENTED);
        }
        propertyRepo.save(property);

        return mapper.toDTO(transactionRepo.save(transaction));
    }

    @Override
    public TransactionDTO updateTransaction(Long id, TransactionDTO dto) throws BusinessException {
        Transaction transaction = findOrThrow(id);
        transaction.setAmountXAF(dto.getAmountXAF());
        transaction.setPaymentMethod(dto.getPaymentMethod());
        transaction.setPaymentStatus(dto.getPaymentStatus());
        transaction.setNotes(dto.getNotes());
        if (dto.getTransactionDate() != null) {
            transaction.setTransactionDate(dto.getTransactionDate());
        }
        return mapper.toDTO(transactionRepo.save(transaction));
    }

    @Override
    public void deleteTransaction(Long id) throws BusinessException {
        transactionRepo.delete(findOrThrow(id));
    }

    @Override
    public TransactionDTO getTransactionById(Long id) throws BusinessException {
        return mapper.toDTO(findOrThrow(id));
    }

    @Override
    public List<TransactionDTO> getAllTransactions() {
        return transactionRepo.findAll().stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<TransactionDTO> getTransactionsByClient(Long clientId) {
        return transactionRepo.findByClient(clientId).stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<TransactionDTO> getTransactionsByProperty(Long propertyId) {
        return transactionRepo.findByProperty(propertyId).stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    private Transaction findOrThrow(Long id) throws EntityNotFoundException {
        return transactionRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transaction", id));
    }
}
