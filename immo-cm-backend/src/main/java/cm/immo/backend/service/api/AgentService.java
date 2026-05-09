package cm.immo.backend.service.api;

import cm.immo.common.dto.AgentDTO;
import cm.immo.common.exceptions.BusinessException;
import jakarta.ejb.Local;
import java.util.List;

/** Contrat de service métier pour les agents immobiliers. */
@Local
public interface AgentService {
    AgentDTO createAgent(AgentDTO dto) throws BusinessException;
    AgentDTO updateAgent(Long id, AgentDTO dto) throws BusinessException;
    void deleteAgent(Long id) throws BusinessException;
    AgentDTO getAgentById(Long id) throws BusinessException;
    List<AgentDTO> getAllAgents();
    AgentDTO getAgentByEmail(String email) throws BusinessException;
}
