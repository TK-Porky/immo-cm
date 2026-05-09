package cm.immo.backend.mapper;

import cm.immo.backend.entity.Client;
import cm.immo.common.dto.ClientDTO;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * Mapper CDI pour les conversions Client ↔ ClientDTO.
 */
@ApplicationScoped
public class ClientMapper {

    public ClientDTO toDTO(Client c) {
        if (c == null) return null;
        ClientDTO d = new ClientDTO();
        d.setId(c.getId());
        d.setFirstName(c.getFirstName());
        d.setLastName(c.getLastName());
        d.setEmail(c.getEmail());
        d.setPhone(c.getPhone());
        d.setCreatedAt(c.getCreatedAt());
        d.setUpdatedAt(c.getUpdatedAt());
        return d;
    }

    public Client toEntity(ClientDTO d) {
        if (d == null) return null;
        Client c = new Client();
        c.setFirstName(d.getFirstName());
        c.setLastName(d.getLastName());
        c.setEmail(d.getEmail());
        c.setPhone(d.getPhone());
        return c;
    }

    public void updateEntity(Client c, ClientDTO d) {
        c.setFirstName(d.getFirstName());
        c.setLastName(d.getLastName());
        c.setEmail(d.getEmail());
        c.setPhone(d.getPhone());
    }
}
