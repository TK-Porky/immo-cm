package cm.immo.backend.mapper;

import cm.immo.backend.entity.Property;
import cm.immo.common.dto.PropertyDTO;
import cm.immo.common.enums.PropertyStatus;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * Mapper CDI pour les conversions Property ↔ PropertyDTO.
 */
@ApplicationScoped
public class PropertyMapper {

    /** Convertit une entité Property vers un PropertyDTO (lecture). */
    public PropertyDTO toDTO(Property p) {
        if (p == null) return null;
        PropertyDTO d = new PropertyDTO();
        d.setId(p.getId());
        d.setTitle(p.getTitle());
        d.setDescription(p.getDescription());
        d.setType(p.getType());
        d.setStatus(p.getStatus());
        d.setPriceXAF(p.getPriceXAF());
        d.setCity(p.getCity());
        d.setDistrict(p.getDistrict());
        d.setAddress(p.getAddress());
        d.setSurfaceM2(p.getSurfaceM2());
        d.setRooms(p.getRooms());
        d.setCreatedAt(p.getCreatedAt());
        d.setUpdatedAt(p.getUpdatedAt());
        if (p.getOwner() != null) {
            d.setOwnerFullName(p.getOwner().getFirstName() + " " + p.getOwner().getLastName());
        }
        if (p.getAgent() != null) {
            d.setAgentFullName(p.getAgent().getFirstName() + " " + p.getAgent().getLastName());
        }
        return d;
    }

    /** Convertit un PropertyDTO vers une nouvelle entité Property (création). */
    public Property toEntity(PropertyDTO d) {
        if (d == null) return null;
        Property p = new Property();
        p.setTitle(d.getTitle());
        p.setDescription(d.getDescription());
        p.setType(d.getType());
        p.setStatus(d.getStatus() != null ? d.getStatus() : PropertyStatus.AVAILABLE);
        p.setPriceXAF(d.getPriceXAF());
        p.setCity(d.getCity());
        p.setDistrict(d.getDistrict());
        p.setAddress(d.getAddress());
        p.setSurfaceM2(d.getSurfaceM2());
        p.setRooms(d.getRooms());
        return p;
    }

    /** Met à jour les champs d'une entité existante à partir d'un DTO (modification). */
    public void updateEntity(Property p, PropertyDTO d) {
        p.setTitle(d.getTitle());
        p.setDescription(d.getDescription());
        p.setType(d.getType());
        p.setPriceXAF(d.getPriceXAF());
        p.setCity(d.getCity());
        p.setDistrict(d.getDistrict());
        p.setAddress(d.getAddress());
        p.setSurfaceM2(d.getSurfaceM2());
        p.setRooms(d.getRooms());
    }
}
