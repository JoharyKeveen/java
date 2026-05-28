package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.models.ModAddressWrite;
import com.client.lib.cms.services.ServiceAddressWrite;
import com.client.lib.cms.services.ServiceFinancialTransactionSearch;
import com.client.lib.ericsson.ws_cil_5.addresswrite.AddressWriteResponse;
import com.client.lib.ericsson.ws_cmi_3.financialtransactionsearch.FinancialTransactionSearchResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import java.util.Date;

public class FinancialTransactionSearchClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;


    public FinancialTransactionSearchClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }


    public FinancialTransactionSearchResponse setfinancialTransactionSearch(String transactionRefnum, Date entryDateFrom, Date entryDateUntil, HttpServerRequest request) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration =System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceFinancialTransactionSearch.createSOAPRequest(transactionRefnum,entryDateFrom,entryDateUntil,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|FinancialTransactionSearchResponse",
                request.host(),
                request.headers().get("ORIGIN")
        );
        return (FinancialTransactionSearchResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection, FinancialTransactionSearchResponse.class);
    }
}
