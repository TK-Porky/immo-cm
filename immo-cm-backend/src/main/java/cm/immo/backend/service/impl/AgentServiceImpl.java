package cm.immo.backend.service.impl;

import cm.immo.backend.entity.Agent;
import cm.immo.backend.mapper.AgentMapper;
import cm.immo.backend.repository.AgentRepository;
import cm.immo.backend.service.api.AgentService;
import cm.immo.common.dto.AgentDTO;
import cm.immo.common.exceptions.BusinessException;
import cm.immo.common.exceptions.EntityNotFoundException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/** EJB Stateless — Service métier pour les agents immobiliers. */
@Stateless
public class AgentServiceImpl implements AgentService {

    @Inject private AgentRepository repository;
    @Inject private AgentMapper mapper;

    @Override
    public AgentDTO createAgent(AgentDTO dto) throws BusinessException {
        // Vérifier l'unicité de l'email
        Optional<Agent> existing = repository.findByEmail(dto.getEmail());
        if (existing.isPresent()) {
            throw new BusinessException("DUPLICATE_EMAIL",
                    "Un agent avec l'email '" + dto.getEmail() + "' existe déjà.");
        }
        Agent agent = mapper.toEntity(dto);
        return mapper.toDTO(repository.save(agent));
    }

    @Override
    public AgentDTO updateAgent(Long id, AgentDTO dto) throws BusinessException {
        Agent agent = findOrThrow(id);
        // Vérifier que le nouvel email n'est pas déjà pris par un autre agent
        Optional<Agent> byEmail = repository.findByEmail(dto.getEmail());
        if (byEmail.isPresent() && !byEmail.get().getId().equals(id)) {
            throw new BusinessException("DUPLICATE_EMAIL",
                    "Un autre agent utilise déjà l'email '" + dto.getEmail() + "'.");
        }
        mapper.updateEntity(agent, dto);
        return mapper.toDTO(repository.save(agent));
    }

    @Override
    public void deleteAgent(Long id) throws BusinessException {
        repository.delete(findOrThrow(id));
    }

    @Override
    public AgentDTO getAgentById(Long id) throws BusinessException {
        return mapper.toDTO(findOrThrow(id));
    }

    @Override
    public List<AgentDTO> getAllAgents() {
        return repository.findAll().stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public AgentDTO getAgentByEmail(String email) throws BusinessException {
        return mapper.toDTO(
                repository.findByEmail(email)
                        .orElseThrow(() -> new EntityNotFoundException("Agent", "email", email)));
    }

    private Agent findOrThrow(Long id) throws EntityNotFoundException {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agent", id));
    }
}
