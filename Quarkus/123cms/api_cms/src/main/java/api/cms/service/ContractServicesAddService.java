package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.MsisdnHelper;
import com.client.ContractServicesAddClient;
import com.client.lib.ericsson.ws_cil_5.contractservicesadd.ServicesRequest;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.StringJoiner;

@ApplicationScoped
public class ContractServicesAddService {
    ContractServicesAddClient cmsClient;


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
        cmsClient = new ContractServicesAddClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }
    public WsReponse contractServicesAdd (String msisdn, Long coId, ServicesRequest servicesRequest, HttpServerRequest request) throws Exception {

        init();
        WsReponse wsReponse;

        if(msisdn==null || msisdn.isEmpty()){
            wsReponse = cmsClient.getContractServicesAddByAttribut(coId,servicesRequest,request);
        }else {
            wsReponse = cmsClient.getContractServicesAddByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
        }

        return wsReponse;

    }
}
