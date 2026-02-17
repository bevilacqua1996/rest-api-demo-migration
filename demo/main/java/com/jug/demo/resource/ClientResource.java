package com.jug.demo.resource;

import com.jug.demo.dto.ClientRequest;
import com.jug.demo.dto.ClientResponse;
import com.jug.demo.services.ClientService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/demo/v1/client")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
public class ClientResource {

    @Inject
    ClientService clientService;

    @POST
    public Response createClient(ClientRequest clientRequest) {
        ClientResponse resp = clientService.createClient(clientRequest);
        return Response.status(Response.Status.CREATED).entity(resp).build();
    }

    @GET
    public Response getClientList() {
        List<ClientResponse> list = clientService.getAllClients();
        return Response.ok(list).build();
    }

    @GET
    @Path("{id}")
    public Response getClientById(@PathParam("id") Integer id) {
        return clientService.getClientById(id)
                .map(Response::ok)
                .map(Response.ResponseBuilder::build)
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @PUT
    @Path("{id}")
    public Response updateClient(@PathParam("id") Integer id, ClientRequest clientRequest) {
        if (clientService.getClientById(id).isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        clientRequest.setId(id);
        ClientResponse updated = clientService.updateClient(id, clientRequest);
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("{id}")
    public Response deleteClient(@PathParam("id") Integer id) {
        if (clientService.getClientById(id).isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        clientService.deleteClient(id);
        return Response.status(Response.Status.NO_CONTENT).build();
    }
}
