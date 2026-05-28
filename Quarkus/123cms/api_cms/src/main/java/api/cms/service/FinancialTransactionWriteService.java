package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import com.client.FinancialTransactionWriteClient;
import com.client.lib.cms.models.ModFinancialTransactionWrite;
import com.client.lib.ericsson.ws_cil_4.financialtransactionwrite.FinancialTransactionWriteResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class FinancialTransactionWriteService {

    FinancialTransactionWriteClient cmsClient;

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
        cmsClient = new FinancialTransactionWriteClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public FinancialTransactionWriteResponse financialTransactionWr (ModFinancialTransactionWrite mod, HttpServerRequest request) throws Exception {

        init();
        FinancialTransactionWriteResponse financialTransactionWriteResponse = cmsClient.setFinancialTransactionWrite(mod,request);

        return financialTransactionWriteResponse;

    }


}
