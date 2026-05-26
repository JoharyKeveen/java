package api.cms.adapters.resources;

import api.cms.adapters.services.AddressReadService;
import api.cms.domain.AddressRead.AddressReadRequest;
import api.cms.domain.AddressRead.AddressReadResponse;
import api.cms.domain.AddressRead.InputAttributes;
import io.vertx.core.http.HttpServerRequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/cms")
public class AddressReadResource {
    @Context
    HttpServerRequest request;

    @Inject
    AddressReadService addressReadService;

    @GET
    @Path("/addressRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "AddressRead")
    public AddressReadResponse addressRead(@QueryParam("csId") Long csId){
            InputAttributes inputAttributes = new InputAttributes();
            inputAttributes.setCsId(csId);
            AddressReadRequest addressReadRequest = new AddressReadRequest();
            addressReadRequest.setInputAttributes(inputAttributes);

            AddressReadResponse addressReadResponse = addressReadService.addressRead(addressReadRequest);
            return addressReadResponse;
    }

}
