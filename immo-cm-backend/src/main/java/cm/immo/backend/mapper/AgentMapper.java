package cm.immo.backend.mapper;

import cm.immo.backend.entity.Agent;
import cm.immo.common.dto.AgentDTO;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * Mapper CDI pour les conversions Agent ↔ AgentDTO.
 */
@ApplicationScoped
public class AgentMapper {

    public AgentDTO toDTO(Agent a) {
        if (a == null) return null;
        AgentDTO d = new AgentDTO();
        d.setId(a.getId());
        d.setFirstName(a.getFirstName());
        d.setLastName(a.getLastName());
        d.setEmail(a.getEmail());
        d.setPhone(a.getPhone());
        d.setLicenseNumber(a.getLicenseNumber());
        d.setHireDate(a.getHireDate());
        d.setCreatedAt(a.getCreatedAt());
        d.setUpdatedAt(a.getUpdatedAt());
        return d;
    }

    public Agent toEntity(AgentDTO d) {
        if (d == null) return null;
        Agent a = new Agent();
        a.setFirstName(d.getFirstName());
        a.setLastName(d.getLastName());
        a.setEmail(d.getEmail());
        a.setPhone(d.getPhone());
        a.setLicenseNumber(d.getLicenseNumber());
        a.setHireDate(d.getHireDate());
        return a;
    }

    public void updateEntity(Agent a, AgentDTO d) {
        a.setFirstName(d.getFirstName());
        a.setLastName(d.getLastName());
        a.setEmail(d.getEmail());
        a.setPhone(d.getPhone());
        a.setLicenseNumber(d.getLicenseNumber());
        a.setHireDate(d.getHireDate());
    }
}
