package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import com.client.ContractInfoWriteClient;
import com.client.DirectoryNumberStatusWriteClient;
import com.client.lib.cms.models.ModContractInfoWrite;
import com.client.lib.ericsson.ws_cil_5.directorynumberstatuswrite.DirectoryNumberStatusWriteRequest;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class DirectoryNumberStatusWriteService {
    DirectoryNumberStatusWriteClient cmsClient;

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
        cmsClient = new DirectoryNumberStatusWriteClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }
    public WsReponse setDirectoryNumberStatusWriteServices (Long plcode, Long plnetId, String dnNum, String status , HttpServerRequest request) throws Exception {
        init();
        return  cmsClient.setDirectoryNumberStatusWriteClient(plcode, plnetId, dnNum, status, request);

    }
}
