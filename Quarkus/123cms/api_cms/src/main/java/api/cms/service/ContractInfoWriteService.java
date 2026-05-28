package api.cms.service;


import api.cms.config.CmsApplicationProperties;
import com.client.AddressWriteClient;
import com.client.ContractInfoWriteClient;
import com.client.lib.cms.models.ModContractInfoWrite;
import com.client.lib.ericsson.ws_cil_5.addresswrite.AddressWriteResponse;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class ContractInfoWriteService {
    ContractInfoWriteClient cmsClient;

    @Inject
    CmsApplicationProperties cmsApplicationProperties;

    void init() {
        try {
            cmsClientInit();
        }
        catch (SOAPException exception){
            System.out.println("CMS ERROR CAUSE: " + exception.getCause() + " WITH MESSAGE: " + exception.getMessage());
        }
    }

    void cmsClientInit() throws SOAPException {
        cmsClient = new ContractInfoWriteClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }
    public WsReponse contractInfoWriteService(ModContractInfoWrite modContractInfoWrite, HttpServerRequest request) throws Exception {
        init();
        WsReponse wsReponse=cmsClient.setContractInfoWrite(modContractInfoWrite,request);
        return wsReponse;
    }

}
