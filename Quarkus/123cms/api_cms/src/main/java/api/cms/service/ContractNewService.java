package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import com.client.ContractNewClient;
import com.client.lib.ericsson.ws_cil_5.contractnew.ContractNewResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class ContractNewService {
    ContractNewClient cmsClient;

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
        cmsClient = new ContractNewClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public ContractNewResponse contractNewService(String msisdn,Long csId, Long contractTypeId, Long sccode, Long submId,Long plcode,
                                                  String chargingPeriodAdjustmentReference,
                                                  Long rpcode, Long sdpid, HttpServerRequest request) throws Exception {


        init();
        ContractNewResponse contractNewResponse;

        if(msisdn==null || msisdn.isEmpty()) {
            contractNewResponse = cmsClient.contractNewResponseByinputAtttributes(csId, contractTypeId, sccode, submId, plcode, chargingPeriodAdjustmentReference, rpcode, sdpid, request);
        }else {
            contractNewResponse = cmsClient.contractNewResponseByMsisdn(msisdn, request);
        }
        return contractNewResponse;

    }
}
