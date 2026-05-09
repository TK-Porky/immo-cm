package cm.immo.backend.service.impl;

import cm.immo.backend.entity.Client;
import cm.immo.backend.mapper.ClientMapper;
import cm.immo.backend.repository.ClientRepository;
import cm.immo.backend.service.api.ClientService;
import cm.immo.common.dto.ClientDTO;
import cm.immo.common.exceptions.BusinessException;
import cm.immo.common.exceptions.EntityNotFoundException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/** EJB Stateless — Service métier pour les clients. */
@Stateless
public class ClientServiceImpl implements ClientService {

    @Inject private ClientRepository repository;
    @Inject private ClientMapper mapper;

    @Override
    public ClientDTO createClient(ClientDTO dto) throws BusinessException {
        Optional<Client> existing = repository.findByEmail(dto.getEmail());
        if (existing.isPresent()) {
            throw new BusinessException("DUPLICATE_EMAIL",
                    "Un client avec l'email '" + dto.getEmail() + "' existe déjà.");
        }
        Client client = mapper.toEntity(dto);
        return mapper.toDTO(repository.save(client));
    }

    @Override
    public ClientDTO updateClient(Long id, ClientDTO dto) throws BusinessException {
        Client client = findOrThrow(id);
        Optional<Client> byEmail = repository.findByEmail(dto.getEmail());
        if (byEmail.isPresent() && !byEmail.get().getId().equals(id)) {
            throw new BusinessException("DUPLICATE_EMAIL",
                    "Un autre client utilise déjà l'email '" + dto.getEmail() + "'.");
        }
        mapper.updateEntity(client, dto);
        return mapper.toDTO(repository.save(client));
    }

    @Override
    public void deleteClient(Long id) throws BusinessException {
        repository.delete(findOrThrow(id));
    }

    @Override
    public ClientDTO getClientById(Long id) throws BusinessException {
        return mapper.toDTO(findOrThrow(id));
    }

    @Override
    public List<ClientDTO> getAllClients() {
        return repository.findAll().stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public ClientDTO getClientByEmail(String email) throws BusinessException {
        return mapper.toDTO(
                repository.findByEmail(email)
                        .orElseThrow(() -> new EntityNotFoundException("Client", "email", email)));
    }

    private Client findOrThrow(Long id) throws EntityNotFoundException {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Client", id));
    }
}
