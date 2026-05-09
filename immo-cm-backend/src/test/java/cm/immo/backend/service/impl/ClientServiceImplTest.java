package cm.immo.backend.service.impl;

import cm.immo.backend.entity.Client;
import cm.immo.backend.mapper.ClientMapper;
import cm.immo.backend.repository.ClientRepository;
import cm.immo.common.dto.ClientDTO;
import cm.immo.common.exceptions.BusinessException;
import cm.immo.common.exceptions.EntityNotFoundException;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ClientServiceImpl — Tests unitaires")
class ClientServiceImplTest {

    @Mock private ClientRepository repository;
    @Mock private ClientMapper mapper;
    @InjectMocks private ClientServiceImpl service;

    private ClientDTO validDTO;
    private Client entity;
    private ClientDTO expectedDTO;

    @BeforeEach
    void setUp() {
        validDTO = new ClientDTO();
        validDTO.setFirstName("Marie");
        validDTO.setLastName("Ngoufack");
        validDTO.setEmail("marie@mail.cm");

        entity = new Client();
        entity.setId(1L);
        entity.setEmail("marie@mail.cm");

        expectedDTO = new ClientDTO();
        expectedDTO.setId(1L);
        expectedDTO.setEmail("marie@mail.cm");
    }

    @Test void createClient_success() throws BusinessException {
        when(repository.findByEmail("marie@mail.cm")).thenReturn(Optional.empty());
        when(mapper.toEntity(validDTO)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);
        assertEquals(1L, service.createClient(validDTO).getId());
    }

    @Test void createClient_duplicateEmail() {
        when(repository.findByEmail("marie@mail.cm")).thenReturn(Optional.of(entity));
        assertEquals("DUPLICATE_EMAIL",
            assertThrows(BusinessException.class, () -> service.createClient(validDTO)).getErrorCode());
    }

    @Test void getClientById_found() throws BusinessException {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);
        assertEquals(1L, service.getClientById(1L).getId());
    }

    @Test void getClientById_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> service.getClientById(99L));
    }

    @Test void deleteClient_success() throws BusinessException {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        service.deleteClient(1L);
        verify(repository).delete(entity);
    }

    @Test void getAllClients() {
        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);
        assertEquals(1, service.getAllClients().size());
    }
}
