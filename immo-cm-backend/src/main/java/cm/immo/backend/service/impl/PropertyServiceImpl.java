package cm.immo.backend.service.impl;

import cm.immo.backend.entity.Property;
import cm.immo.backend.repository.PropertyRepository;
import cm.immo.backend.service.api.PropertyService;
import cm.immo.common.dto.PropertyDTO;
import cm.immo.common.enums.PropertyStatus;
import cm.immo.common.exceptions.BusinessException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;
import java.util.stream.Collectors;

/** Stateless EJB — JTA transaction inherited from container. */
@Stateless
public class PropertyServiceImpl implements PropertyService {

    @Inject
    private PropertyRepository repository;

    @Override
    public PropertyDTO createProperty(PropertyDTO dto) throws BusinessException {
        if (dto.getPriceXAF() == null || dto.getPriceXAF().signum() < 0)
            throw new BusinessException("INVALID_PRICE", "Le prix doit être un montant FCFA positif.");
        return toDTO(repository.save(toEntity(dto)));
    }

    @Override
    public PropertyDTO updateProperty(Long id, PropertyDTO dto) throws BusinessException {
        Property p = findOrThrow(id);
        p.setTitle(dto.getTitle()); p.setDescription(dto.getDescription());
        p.setType(dto.getType()); p.setPriceXAF(dto.getPriceXAF());
        p.setCity(dto.getCity()); p.setDistrict(dto.getDistrict());
        p.setAddress(dto.getAddress()); p.setSurfaceM2(dto.getSurfaceM2());
        p.setRooms(dto.getRooms());
        return toDTO(repository.save(p));
    }

    @Override
    public void deleteProperty(Long id) throws BusinessException {
        repository.delete(findOrThrow(id));
    }

    @Override
    public PropertyDTO getPropertyById(Long id) throws BusinessException {
        return toDTO(findOrThrow(id));
    }

    @Override
    public List<PropertyDTO> getAllProperties() {
        return repository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<PropertyDTO> getPropertiesByCity(String city) {
        return repository.findByCity(city).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<PropertyDTO> getPropertiesByStatus(PropertyStatus status) {
        return repository.findByStatus(status).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public PropertyDTO updateStatus(Long id, PropertyStatus newStatus) throws BusinessException {
        Property p = findOrThrow(id);
        p.setStatus(newStatus);
        return toDTO(repository.save(p));
    }

    // ── Private helpers ───────────────────────────────────────────────────────

    private Property findOrThrow(Long id) throws BusinessException {
        return repository.findById(id)
            .orElseThrow(() -> new BusinessException("NOT_FOUND", "Bien introuvable : " + id));
    }

    private PropertyDTO toDTO(Property p) {
        PropertyDTO d = new PropertyDTO();
        d.setId(p.getId()); d.setTitle(p.getTitle()); d.setDescription(p.getDescription());
        d.setType(p.getType()); d.setStatus(p.getStatus()); d.setPriceXAF(p.getPriceXAF());
        d.setCity(p.getCity()); d.setDistrict(p.getDistrict()); d.setAddress(p.getAddress());
        d.setSurfaceM2(p.getSurfaceM2()); d.setRooms(p.getRooms());
        if (p.getOwner() != null)
            d.setOwnerFullName(p.getOwner().getFirstName() + " " + p.getOwner().getLastName());
        return d;
    }

    private Property toEntity(PropertyDTO d) {
        Property p = new Property();
        p.setTitle(d.getTitle()); p.setDescription(d.getDescription());
        p.setType(d.getType());
        p.setStatus(d.getStatus() != null ? d.getStatus() : PropertyStatus.AVAILABLE);
        p.setPriceXAF(d.getPriceXAF()); p.setCity(d.getCity());
        p.setDistrict(d.getDistrict()); p.setAddress(d.getAddress());
        p.setSurfaceM2(d.getSurfaceM2()); p.setRooms(d.getRooms());
        return p;
    }
}
