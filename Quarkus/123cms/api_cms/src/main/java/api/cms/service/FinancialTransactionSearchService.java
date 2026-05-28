package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import com.client.AddressWriteClient;
import com.client.FinancialTransactionSearchClient;
import com.client.lib.cms.models.ModAddressWrite;
import com.client.lib.ericsson.ws_cil_5.addresswrite.AddressWriteResponse;
import com.client.lib.ericsson.ws_cmi_3.financialtransactionsearch.FinancialTransactionSearchResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Date;

@ApplicationScoped
public class FinancialTransactionSearchService {
    FinancialTransactionSearchClient cmsClient;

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
        cmsClient = new FinancialTransactionSearchClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public FinancialTransactionSearchResponse financialTransactionSearch (String transactionRefnum, Date entryDateFrom, Date entryDateUntil , HttpServerRequest request) throws Exception {

        init();
        FinancialTransactionSearchResponse financialTransactionSearchResponse =cmsClient.setfinancialTransactionSearch(transactionRefnum,entryDateFrom,entryDateUntil,request);
        return financialTransactionSearchResponse;

    }
}
