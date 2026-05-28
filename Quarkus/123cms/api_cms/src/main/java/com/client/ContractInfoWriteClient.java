package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.models.ModContractInfoWrite;
import com.client.lib.cms.services.ServiceContractInfoWrite;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;

import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

public class ContractInfoWriteClient {

    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public ContractInfoWriteClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }


    public WsReponse setContractInfoWrite(ModContractInfoWrite modContractInfoWrite, HttpServerRequest request) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration=System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceContractInfoWrite.createSOAPRequest(modContractInfoWrite,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractInfoWrite",
                request.host(),
                request.headers().get("ORIGIN")
        );
        return soapCallResponse.callSoapResponse(soapResponse,soapConnection, WsReponse.class);
    }
}
