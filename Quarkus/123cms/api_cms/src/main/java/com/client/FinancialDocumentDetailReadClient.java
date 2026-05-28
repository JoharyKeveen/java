package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.services.ServiceFinancialDocumentDetailRead;
import com.client.lib.ericsson.ws_cil_5.financialdocumentdetailread.FinancialDocumentDetailReadResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

public class FinancialDocumentDetailReadClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public FinancialDocumentDetailReadClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {

        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;

    }

    public FinancialDocumentDetailReadResponse getFinancialDocumentDetailRead(Long documentId, HttpServerRequest request) throws Exception {

        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceFinancialDocumentDetailRead.createSOAPRequest(documentId,CMSUser,CMSPassword),CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|FinancialDocumentDetail",
                request.host(),
                request.headers().get("ORIGIN")
        );
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        return (FinancialDocumentDetailReadResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,FinancialDocumentDetailReadResponse.class);

    }

}
