package api.cms.adapters.resources;

import api.cms.adapters.services.AddressWriteService;
import api.cms.domain.AddressWrite.AddressWriteResponse;
import api.cms.domain.AddressWrite.ModAddressWrite;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/cms")
public class AddressWriteResource {

    @Inject
    AddressWriteService addressWriteService;

    @POST
    @Path("/addressWrite")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Tag(name = "AddressWrite")
    public AddressWriteResponse addressWrite(ModAddressWrite modAddressWrite) {
        AddressWriteResponse addressWriteResponse = new AddressWriteResponse();

        try{
            addressWriteResponse = addressWriteService.addressWriteService(modAddressWrite);
        }
        catch (Exception e){
            e.printStackTrace();
        }

        return addressWriteResponse;
    }

}
