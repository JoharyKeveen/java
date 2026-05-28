package api.cms.service;

import api.cms.config.CmsApplicationProperties;

import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.FinancialDocumentDetailReadClient;
import com.client.lib.ericsson.ws_cil_5.addressread.AddressReadResponse;
import com.client.lib.ericsson.ws_cil_5.financialdocumentdetailread.FinancialDocumentDetailReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.net.http.HttpRequest;
import java.util.StringJoiner;

@ApplicationScoped
public class FinancialDocumentDetailReadService {
        com.client.FinancialDocumentDetailReadClient cmsClient;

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
                cmsClient = new FinancialDocumentDetailReadClient(
                        cmsApplicationProperties.CMSUrl(),
                        cmsApplicationProperties.CMSUser(),
                        cmsApplicationProperties.CMSPassword());
        }
        public FinancialDocumentDetailReadResponse financialDocumentDetailRead (Long documentId , HttpServerRequest request) throws Exception {

                init();
                FinancialDocumentDetailReadResponse financialDocumentDetailReadResponse;
                financialDocumentDetailReadResponse = cmsClient.getFinancialDocumentDetailRead(documentId,request);


                return financialDocumentDetailReadResponse;
        }
}
