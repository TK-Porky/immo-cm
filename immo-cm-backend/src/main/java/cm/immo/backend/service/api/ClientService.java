package cm.immo.backend.service.api;

import cm.immo.common.dto.ClientDTO;
import cm.immo.common.exceptions.BusinessException;
import jakarta.ejb.Local;
import java.util.List;

/** Contrat de service métier pour les clients. */
@Local
public interface ClientService {
    ClientDTO createClient(ClientDTO dto) throws BusinessException;
    ClientDTO updateClient(Long id, ClientDTO dto) throws BusinessException;
    void deleteClient(Long id) throws BusinessException;
    ClientDTO getClientById(Long id) throws BusinessException;
    List<ClientDTO> getAllClients();
    ClientDTO getClientByEmail(String email) throws BusinessException;
}
