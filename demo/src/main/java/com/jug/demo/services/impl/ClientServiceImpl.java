package com.jug.demo.services.impl;

import com.jug.demo.dto.ClientRequest;
import com.jug.demo.dto.ClientResponse;
import com.jug.demo.entities.ClientEntity;
import com.jug.demo.mappers.ClientMapper;
import com.jug.demo.repositories.ClientRepository;
import com.jug.demo.services.ClientService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
public class ClientServiceImpl implements ClientService {

    @Inject
    ClientRepository clientRepository;

    @Override
    @Transactional
    public ClientResponse createClient(ClientRequest clientRequest) {
        ClientEntity entity = ClientMapper.toEntity(clientRequest);
        clientRepository.persist(entity);
        return ClientMapper.toResponse(entity);
    }

    @Override
    public List<ClientResponse> getAllClients() {
        return clientRepository.listAll().stream()
                .map(ClientMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ClientResponse> getClientById(Integer id) {
        return clientRepository.findByIdOptional(Long.valueOf(id)).map(ClientMapper::toResponse);
    }

    @Override
    @Transactional
    public ClientResponse updateClient(Integer id, ClientRequest clientRequest) {
        if (clientRepository.findByIdOptional(Long.valueOf(id)).isEmpty()) {
            return null;
        }
        ClientEntity entity = ClientMapper.toEntity(clientRequest);
        entity.setId(Long.valueOf(id));
        clientRepository.getEntityManager().merge(entity);
        return ClientMapper.toResponse(entity);
    }

    @Override
    @Transactional
    public void deleteClient(Integer id) {
        clientRepository.deleteById(Long.valueOf(id));
    }
}
