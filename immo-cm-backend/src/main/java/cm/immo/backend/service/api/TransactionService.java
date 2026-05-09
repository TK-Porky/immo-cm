package cm.immo.backend.service.api;

import cm.immo.common.dto.TransactionDTO;
import cm.immo.common.exceptions.BusinessException;
import jakarta.ejb.Local;
import java.util.List;

/** Contrat de service métier pour les transactions immobilières. */
@Local
public interface TransactionService {
    TransactionDTO createTransaction(TransactionDTO dto) throws BusinessException;
    TransactionDTO updateTransaction(Long id, TransactionDTO dto) throws BusinessException;
    void deleteTransaction(Long id) throws BusinessException;
    TransactionDTO getTransactionById(Long id) throws BusinessException;
    List<TransactionDTO> getAllTransactions();
    List<TransactionDTO> getTransactionsByClient(Long clientId);
    List<TransactionDTO> getTransactionsByProperty(Long propertyId);
}
