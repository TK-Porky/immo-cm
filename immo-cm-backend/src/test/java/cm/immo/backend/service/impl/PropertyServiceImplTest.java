package cm.immo.backend.service.impl;

import cm.immo.backend.entity.Property;
import cm.immo.backend.mapper.PropertyMapper;
import cm.immo.backend.repository.PropertyRepository;
import cm.immo.common.dto.PagedResult;
import cm.immo.common.dto.PropertyDTO;
import cm.immo.common.enums.PropertyStatus;
import cm.immo.common.enums.PropertyType;
import cm.immo.common.exceptions.BusinessException;
import cm.immo.common.exceptions.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("PropertyServiceImpl — Tests unitaires")
class PropertyServiceImplTest {

    @Mock private PropertyRepository repository;
    @Mock private PropertyMapper mapper;
    @InjectMocks private PropertyServiceImpl service;

    private PropertyDTO validDTO;
    private Property entity;
    private PropertyDTO expectedDTO;

    @BeforeEach
    void setUp() {
        validDTO = new PropertyDTO();
        validDTO.setTitle("Appartement Bastos");
        validDTO.setType(PropertyType.APARTMENT);
        validDTO.setPriceXAF(new BigDecimal("25000000"));
        validDTO.setCity("Yaoundé");

        entity = new Property();
        entity.setId(1L);
        entity.setTitle("Appartement Bastos");
        entity.setType(PropertyType.APARTMENT);
        entity.setPriceXAF(new BigDecimal("25000000"));
        entity.setCity("Yaoundé");

        expectedDTO = new PropertyDTO();
        expectedDTO.setId(1L);
        expectedDTO.setTitle("Appartement Bastos");
    }

    @Test
    @DisplayName("createProperty — succès avec données valides")
    void createProperty_success() throws BusinessException {
        when(mapper.toEntity(validDTO)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        PropertyDTO result = service.createProperty(validDTO);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("createProperty — prix null → BusinessException")
    void createProperty_nullPrice_throwsException() {
        validDTO.setPriceXAF(null);

        BusinessException ex = assertThrows(BusinessException.class,
                () -> service.createProperty(validDTO));
        assertEquals("INVALID_PRICE", ex.getErrorCode());
    }

    @Test
    @DisplayName("createProperty — prix négatif → BusinessException")
    void createProperty_negativePrice_throwsException() {
        validDTO.setPriceXAF(new BigDecimal("-100"));

        BusinessException ex = assertThrows(BusinessException.class,
                () -> service.createProperty(validDTO));
        assertEquals("INVALID_PRICE", ex.getErrorCode());
    }

    @Test
    @DisplayName("getPropertyById — entité existante")
    void getPropertyById_found() throws BusinessException {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        PropertyDTO result = service.getPropertyById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    @DisplayName("getPropertyById — entité inexistante → EntityNotFoundException")
    void getPropertyById_notFound_throwsException() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> service.getPropertyById(99L));
    }

    @Test
    @DisplayName("updateProperty — mise à jour réussie")
    void updateProperty_success() throws BusinessException {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        PropertyDTO result = service.updateProperty(1L, validDTO);

        assertNotNull(result);
        verify(mapper).updateEntity(entity, validDTO);
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("deleteProperty — suppression réussie")
    void deleteProperty_success() throws BusinessException {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));

        service.deleteProperty(1L);

        verify(repository).delete(entity);
    }

    @Test
    @DisplayName("deleteProperty — entité inexistante → exception")
    void deleteProperty_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> service.deleteProperty(99L));
    }

    @Test
    @DisplayName("getAllProperties — retourne la liste complète")
    void getAllProperties_returnsList() {
        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        List<PropertyDTO> results = service.getAllProperties();

        assertEquals(1, results.size());
    }

    @Test
    @DisplayName("getAllProperties(page, pageSize) — retourne un résultat paginé")
    void getAllProperties_paged() {
        when(repository.findAll(0, 10)).thenReturn(List.of(entity));
        when(repository.count()).thenReturn(1L);
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        PagedResult<PropertyDTO> result = service.getAllProperties(0, 10);

        assertEquals(1, result.getItems().size());
        assertEquals(0, result.getPage());
        assertEquals(10, result.getPageSize());
        assertEquals(1, result.getTotalItems());
        assertEquals(1, result.getTotalPages());
    }

    @Test
    @DisplayName("updateStatus — changement de statut réussi")
    void updateStatus_success() throws BusinessException {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        PropertyDTO result = service.updateStatus(1L, PropertyStatus.SOLD);

        assertEquals(PropertyStatus.SOLD, entity.getStatus());
        assertNotNull(result);
    }

    @Test
    @DisplayName("getPropertiesByCity — filtre par ville")
    void getPropertiesByCity() {
        when(repository.findByCity("Douala")).thenReturn(List.of(entity));
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        List<PropertyDTO> results = service.getPropertiesByCity("Douala");

        assertEquals(1, results.size());
        verify(repository).findByCity("Douala");
    }

    @Test
    @DisplayName("getPropertiesByStatus — filtre par statut")
    void getPropertiesByStatus() {
        when(repository.findByStatus(PropertyStatus.AVAILABLE)).thenReturn(List.of(entity));
        when(mapper.toDTO(entity)).thenReturn(expectedDTO);

        List<PropertyDTO> results = service.getPropertiesByStatus(PropertyStatus.AVAILABLE);

        assertEquals(1, results.size());
        verify(repository).findByStatus(PropertyStatus.AVAILABLE);
    }
}
