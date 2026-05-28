package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.models.ModContractCreate;
import com.client.lib.cms.services.ServiceContractCreate;
import com.client.lib.cms.services.utils.SoapUtils;
import com.client.lib.ericsson.ws_cil_5.contractcreate.ContractCreateResponse;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

public class ContractCreateClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public ContractCreateClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }


    public ContractCreateResponse getContractCreate(ModContractCreate mod, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration =System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceContractCreate.createSOAPRequest(mod, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP ContractCreateResponse",
                request.host(),
                request.headers().get("ORIGIN")
        );
        SoapCallResponse soapCallResponse= new SoapCallResponse();
        return (ContractCreateResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,ContractCreateResponse.class);
    }
}
