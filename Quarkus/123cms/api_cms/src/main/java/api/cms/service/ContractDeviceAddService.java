package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import com.client.ContractDeviceAddClient;
import com.client.lib.ericsson.ws_cil_5.contractdeviceadd.ContractDeviceAddResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class ContractDeviceAddService {
        ContractDeviceAddClient cmsClient;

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
            cmsClient = new ContractDeviceAddClient(
                    cmsApplicationProperties.CMSUrl(),
                    cmsApplicationProperties.CMSUser(),
                    cmsApplicationProperties.CMSPassword());
        }

        public ContractDeviceAddResponse contractDeviceAddServices(Long resType, long resId, HttpServerRequest request) throws Exception {


            init();
            return cmsClient.contractDeviceAddResponseByInputAttribut(resType,resId,request);

        }
}
