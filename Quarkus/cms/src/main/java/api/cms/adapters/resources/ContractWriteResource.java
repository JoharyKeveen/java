package api.cms.adapters.resources;

import api.cms.adapters.services.ContractWriteService;
import api.cms.domain.ContractWrite.ContractWriteResponse;
import api.cms.domain.ContractWrite.ModContractWrite;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/cms")
public class ContractWriteResource {

    @Inject
    ContractWriteService contractWriteService;

    @PUT
    @Path("/contractWrite")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractWrite")
    public ContractWriteResponse contractWrite(ModContractWrite modContractWrite) {
        ContractWriteResponse contractWriteResponse =new ContractWriteResponse();
        try {
            contractWriteResponse = contractWriteService.contractWriteServices(modContractWrite);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return contractWriteResponse;
    }
}
