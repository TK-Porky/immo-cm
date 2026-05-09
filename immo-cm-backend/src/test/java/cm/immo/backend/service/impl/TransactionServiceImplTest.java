package cm.immo.backend.service.impl;

import cm.immo.backend.entity.*;
import cm.immo.backend.mapper.TransactionMapper;
import cm.immo.backend.repository.*;
import cm.immo.common.dto.TransactionDTO;
import cm.immo.common.enums.*;
import cm.immo.common.exceptions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("TransactionServiceImpl — Tests unitaires")
class TransactionServiceImplTest {

    @Mock private TransactionRepository transactionRepo;
    @Mock private PropertyRepository propertyRepo;
    @Mock private ClientRepository clientRepo;
    @Mock private AgentRepository agentRepo;
    @Mock private TransactionMapper mapper;
    @InjectMocks private TransactionServiceImpl service;

    private TransactionDTO validDTO;
    private Transaction entity;
    private TransactionDTO expectedDTO;
    private Property property;
    private Client client;

    @BeforeEach
    void setUp() {
        property = new Property();
        property.setId(10L);
        property.setTitle("Villa Bonapriso");
        property.setStatus(PropertyStatus.AVAILABLE);

        client = new Client();
        client.setId(20L);
        client.setFirstName("Paul");
        client.setLastName("Biya");

        validDTO = new TransactionDTO();
        validDTO.setTransactionType(TransactionType.SALE);
        validDTO.setPropertyId(10L);
        validDTO.setClientId(20L);
        validDTO.setAmountXAF(new BigDecimal("50000000"));
        validDTO.setPaymentMethod(PaymentMethod.MTN_MOBILE_MONEY);

        entity = new Transaction();
        entity.setId(1L);
        entity.setTransactionType(TransactionType.SALE);
        entity.setProperty(property);
        entity.setClient(client);

        expectedDTO = new TransactionDTO();
        expectedDTO.setId(1L);
        expectedDTO.setTransactionType(TransactionType.SALE);
    }

    @Test void createTransaction_success() throws BusinessException {
        when(propertyRepo.findById(10L)).thenReturn(Optional.of(property));
        when(clientRepo.findById(20L)).thenReturn(Optional.of(client));
        when(mapper.toEntity(validDTO)).thenReturn(entity);
        when(transactionRepo.save(entity)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);
        when(propertyRepo.save(property)).thenReturn(property);

        TransactionDTO result = service.createTransaction(validDTO);
        assertNotNull(result);
        assertEquals(PropertyStatus.SOLD, property.getStatus());
    }

    @Test void createTransaction_propertyAlreadySold() {
        property.setStatus(PropertyStatus.SOLD);
        when(propertyRepo.findById(10L)).thenReturn(Optional.of(property));
        when(clientRepo.findById(20L)).thenReturn(Optional.of(client));

        BusinessException ex = assertThrows(BusinessException.class,
                () -> service.createTransaction(validDTO));
        assertEquals("PROPERTY_ALREADY_SOLD", ex.getErrorCode());
    }

    @Test void createTransaction_propertyNotFound() {
        when(propertyRepo.findById(10L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> service.createTransaction(validDTO));
    }

    @Test void createTransaction_clientNotFound() {
        when(propertyRepo.findById(10L)).thenReturn(Optional.of(property));
        when(clientRepo.findById(20L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> service.createTransaction(validDTO));
    }

    @Test void createTransaction_rental_setsRentedStatus() throws BusinessException {
        validDTO.setTransactionType(TransactionType.RENTAL);
        when(propertyRepo.findById(10L)).thenReturn(Optional.of(property));
        when(clientRepo.findById(20L)).thenReturn(Optional.of(client));
        when(mapper.toEntity(validDTO)).thenReturn(entity);
        when(transactionRepo.save(entity)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);
        when(propertyRepo.save(property)).thenReturn(property);

        service.createTransaction(validDTO);
        assertEquals(PropertyStatus.RENTED, property.getStatus());
    }

    @Test void getTransactionById_found() throws BusinessException {
        when(transactionRepo.findById(1L)).thenReturn(Optional.of(entity));
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);
        assertEquals(1L, service.getTransactionById(1L).getId());
    }

    @Test void getTransactionById_notFound() {
        when(transactionRepo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> service.getTransactionById(99L));
    }

    @Test void deleteTransaction_success() throws BusinessException {
        when(transactionRepo.findById(1L)).thenReturn(Optional.of(entity));
        service.deleteTransaction(1L);
        verify(transactionRepo).delete(entity);
    }

    @Test void getAllTransactions() {
        when(transactionRepo.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);
        assertEquals(1, service.getAllTransactions().size());
    }
}
