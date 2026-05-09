package cm.immo.backend.service.impl;

import cm.immo.backend.entity.Property;
import cm.immo.backend.mapper.PropertyMapper;
import cm.immo.backend.repository.PropertyRepository;
import cm.immo.backend.service.api.PropertyService;
import cm.immo.common.dto.PagedResult;
import cm.immo.common.dto.PropertyDTO;
import cm.immo.common.enums.PropertyStatus;
import cm.immo.common.exceptions.BusinessException;
import cm.immo.common.exceptions.EntityNotFoundException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;
import java.util.stream.Collectors;

/** EJB Stateless — Service métier pour les biens immobiliers, avec transaction JTA. */
@Stateless
public class PropertyServiceImpl implements PropertyService {

    @Inject private PropertyRepository repository;
    @Inject private PropertyMapper mapper;

    @Override
    public PropertyDTO createProperty(PropertyDTO dto) throws BusinessException {
        if (dto.getPriceXAF() == null || dto.getPriceXAF().signum() < 0) {
            throw new BusinessException("INVALID_PRICE", "Le prix doit être un montant FCFA positif.");
        }
        return mapper.toDTO(repository.save(mapper.toEntity(dto)));
    }

    @Override
    public PropertyDTO updateProperty(Long id, PropertyDTO dto) throws BusinessException {
        Property p = findOrThrow(id);
        mapper.updateEntity(p, dto);
        return mapper.toDTO(repository.save(p));
    }

    @Override
    public void deleteProperty(Long id) throws BusinessException {
        repository.delete(findOrThrow(id));
    }

    @Override
    public PropertyDTO getPropertyById(Long id) throws BusinessException {
        return mapper.toDTO(findOrThrow(id));
    }

    @Override
    public List<PropertyDTO> getAllProperties() {
        return repository.findAll().stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public PagedResult<PropertyDTO> getAllProperties(int page, int pageSize) {
        List<PropertyDTO> items = repository.findAll(page, pageSize).stream()
                .map(mapper::toDTO).collect(Collectors.toList());
        long total = repository.count();
        return new PagedResult<>(items, page, pageSize, total);
    }

    @Override
    public List<PropertyDTO> getPropertiesByCity(String city) {
        return repository.findByCity(city).stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<PropertyDTO> getPropertiesByStatus(PropertyStatus status) {
        return repository.findByStatus(status).stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public PropertyDTO updateStatus(Long id, PropertyStatus newStatus) throws BusinessException {
        Property p = findOrThrow(id);
        p.setStatus(newStatus);
        return mapper.toDTO(repository.save(p));
    }

    // ── Private helpers ───────────────────────────────────────────────────────

    private Property findOrThrow(Long id) throws EntityNotFoundException {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Bien", id));
    }
}
