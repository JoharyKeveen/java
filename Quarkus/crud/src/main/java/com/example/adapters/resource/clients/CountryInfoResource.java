package com.example.adapters.resource.clients;

import com.example.adapters.service.clients.CountryInfoServiceClient;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("/countryinfo")
public class CountryInfoResource {
    @Inject
    CountryInfoServiceClient countryInfoServiceClient;

    @GET
    @RolesAllowed("admin")
    @Path("/continents")
    public Response getListOfContinents() {
        return Response.ok(countryInfoServiceClient.getListOfContinents()).build();
    }
}
