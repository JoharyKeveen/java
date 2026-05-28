package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.MsisdnHelper;
import com.client.FinancialDocumentSearchClient;
import com.client.lib.ericsson.ws_cil_4.financialdocumentsearch.FinancialDocumentSearchResponse;
import io.vertx.core.http.HttpServerRequest;
import org.apache.commons.lang3.StringUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;


@ApplicationScoped
public class FinancialDocumentSearchService {
    com.client.FinancialDocumentSearchClient cmsClient;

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
        cmsClient = new FinancialDocumentSearchClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public FinancialDocumentSearchResponse financialDocumentSearchService (String msisdn, Long csId, Integer resultLimit, String ref, String documentStatus, HttpServerRequest request) throws Exception {


        init();
        FinancialDocumentSearchResponse financialDocumentSearchResponse;

        if(StringUtils.isBlank(msisdn)){
            financialDocumentSearchResponse = cmsClient.getFinancialDocumentSearchByAttribut(csId,resultLimit,ref,documentStatus,request);
        }else {
            financialDocumentSearchResponse = cmsClient.getFinancialDocumentSearchByMsisdn(MsisdnHelper.msisdn32To261(msisdn),resultLimit,ref,documentStatus,request);
        }

        return financialDocumentSearchResponse;

    }
}
