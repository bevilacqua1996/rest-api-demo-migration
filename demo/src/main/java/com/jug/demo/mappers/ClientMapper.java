package com.jug.demo.mappers;

import com.jug.demo.dto.ClientRequest;
import com.jug.demo.dto.ClientResponse;
import com.jug.demo.entities.ClientEntity;

public class ClientMapper {

    public static ClientEntity toEntity(ClientRequest clientRequest) {
        ClientEntity clientEntity = new ClientEntity();
        clientEntity.setName(clientRequest.getName());
        clientEntity.setEmail(clientRequest.getEmail());
        if (clientRequest.getId() != null) {
            clientEntity.setId(Long.valueOf(clientRequest.getId()));
        }
        return clientEntity;
    }

    public static ClientResponse toResponse(ClientEntity clientEntity) {
        ClientResponse clientResponse = new ClientResponse();
        if (clientEntity.getId() != null) {
            clientResponse.setId(Math.toIntExact(clientEntity.getId()));
        }
        clientResponse.setName(clientEntity.getName());
        clientResponse.setEmail(clientEntity.getEmail());
        return clientResponse;
    }
}
