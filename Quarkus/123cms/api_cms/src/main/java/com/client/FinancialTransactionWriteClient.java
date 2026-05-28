package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.models.ModFinancialTransactionWrite;
import com.client.lib.cms.services.ServiceFinancialTransactionSearch;
import com.client.lib.cms.services.ServiceFinancialTransactionWrite;
import com.client.lib.ericsson.ws_cil_4.financialtransactionwrite.FinancialTransactionWriteRequest;
import com.client.lib.ericsson.ws_cil_4.financialtransactionwrite.FinancialTransactionWriteResponse;
import com.client.lib.ericsson.ws_cmi_3.financialtransactionsearch.FinancialTransactionSearchResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import java.util.Date;

public class FinancialTransactionWriteClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;


    public FinancialTransactionWriteClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }


    public FinancialTransactionWriteResponse setFinancialTransactionWrite(ModFinancialTransactionWrite modFinancialTransactionWrite, HttpServerRequest request) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration =System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceFinancialTransactionWrite.createSOAPRequest(modFinancialTransactionWrite,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "FinancialTransactionWrite",
                request.host(),
                request.headers().get("ORIGIN")
        );
        return (FinancialTransactionWriteResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection, FinancialTransactionWriteResponse.class);
    }
}
