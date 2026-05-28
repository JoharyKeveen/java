package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.MsisdnHelper;
import com.client.ContractWriteClient;
import com.client.CustomerInfoWriteClient;
import com.client.lib.cms.models.ModContractWrite;
import com.client.lib.cms.models.ModCustomerInfoWrite;
import com.client.lib.ericsson.ws_cmi_5.contractwrite.ContractWriteResponse;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class ContractWriteService {

    ContractWriteClient cmsClient;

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
        cmsClient = new ContractWriteClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public ContractWriteResponse contractWriteServices (ModContractWrite mod, HttpServerRequest request) throws Exception {

        init();
        String msisdn = MsisdnHelper.msisdn32To261(mod.getMsisdn());
        String stmedno = mod.getStmedno();
        ContractWriteResponse contractWrite = new ContractWriteResponse();
        if(msisdn == null && stmedno ==null) {
            contractWrite = cmsClient.setContractWriteByInputAttribut(mod,request);
        }else {
            contractWrite = cmsClient.setContractWriteResponse(msisdn,stmedno,mod,request);
        }
        return contractWrite;

    }
}
