package cm.immo.backend.service.impl;

import cm.immo.backend.entity.Agent;
import cm.immo.backend.mapper.AgentMapper;
import cm.immo.backend.repository.AgentRepository;
import cm.immo.common.dto.AgentDTO;
import cm.immo.common.exceptions.BusinessException;
import cm.immo.common.exceptions.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("AgentServiceImpl — Tests unitaires")
class AgentServiceImplTest {

    @Mock private AgentRepository repository;
    @Mock private AgentMapper mapper;
    @InjectMocks private AgentServiceImpl service;

    private AgentDTO validDTO;
    private Agent entity;
    private AgentDTO expectedDTO;

    @BeforeEach
    void setUp() {
        validDTO = new AgentDTO();
        validDTO.setFirstName("Jean");
        validDTO.setLastName("Kamga");
        validDTO.setEmail("jean.kamga@immo.cm");
        validDTO.setPhone("+237690000001");

        entity = new Agent();
        entity.setId(1L);
        entity.setFirstName("Jean");
        entity.setLastName("Kamga");
        entity.setEmail("jean.kamga@immo.cm");

        expectedDTO = new AgentDTO();
        expectedDTO.setId(1L);
        expectedDTO.setFirstName("Jean");
        expectedDTO.setLastName("Kamga");
        expectedDTO.setEmail("jean.kamga@immo.cm");
    }

    @Test
    @DisplayName("createAgent — succès")
    void createAgent_success() throws BusinessException {
        when(repository.findByEmail("jean.kamga@immo.cm")).thenReturn(Optional.empty());
        when(mapper.toEntity(validDTO)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        AgentDTO result = service.createAgent(validDTO);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("createAgent — email en doublon → BusinessException")
    void createAgent_duplicateEmail_throwsException() {
        when(repository.findByEmail("jean.kamga@immo.cm")).thenReturn(Optional.of(entity));

        BusinessException ex = assertThrows(BusinessException.class,
                () -> service.createAgent(validDTO));
        assertEquals("DUPLICATE_EMAIL", ex.getErrorCode());
        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("updateAgent — mise à jour réussie")
    void updateAgent_success() throws BusinessException {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(repository.findByEmail("jean.kamga@immo.cm")).thenReturn(Optional.of(entity)); // même agent
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        AgentDTO result = service.updateAgent(1L, validDTO);

        assertNotNull(result);
        verify(mapper).updateEntity(entity, validDTO);
    }

    @Test
    @DisplayName("updateAgent — email pris par un autre agent → BusinessException")
    void updateAgent_emailTakenByOther_throwsException() {
        Agent otherAgent = new Agent();
        otherAgent.setId(2L);
        otherAgent.setEmail("jean.kamga@immo.cm");

        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(repository.findByEmail("jean.kamga@immo.cm")).thenReturn(Optional.of(otherAgent));

        BusinessException ex = assertThrows(BusinessException.class,
                () -> service.updateAgent(1L, validDTO));
        assertEquals("DUPLICATE_EMAIL", ex.getErrorCode());
    }

    @Test
    @DisplayName("getAgentById — trouvé")
    void getAgentById_found() throws BusinessException {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        AgentDTO result = service.getAgentById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    @DisplayName("getAgentById — non trouvé → EntityNotFoundException")
    void getAgentById_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> service.getAgentById(99L));
    }

    @Test
    @DisplayName("deleteAgent — succès")
    void deleteAgent_success() throws BusinessException {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));

        service.deleteAgent(1L);

        verify(repository).delete(entity);
    }

    @Test
    @DisplayName("getAllAgents — retourne la liste")
    void getAllAgents_returnsList() {
        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        List<AgentDTO> results = service.getAllAgents();

        assertEquals(1, results.size());
    }

    @Test
    @DisplayName("getAgentByEmail — trouvé")
    void getAgentByEmail_found() throws BusinessException {
        when(repository.findByEmail("jean.kamga@immo.cm")).thenReturn(Optional.of(entity));
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        AgentDTO result = service.getAgentByEmail("jean.kamga@immo.cm");

        assertEquals("jean.kamga@immo.cm", result.getEmail());
    }

    @Test
    @DisplayName("getAgentByEmail — non trouvé → EntityNotFoundException")
    void getAgentByEmail_notFound() {
        when(repository.findByEmail("inconnu@test.cm")).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> service.getAgentByEmail("inconnu@test.cm"));
    }
}
