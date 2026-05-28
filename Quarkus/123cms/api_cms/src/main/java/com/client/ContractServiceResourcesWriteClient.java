package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.models.ModContractServiceResourcesWrite;
import com.client.lib.cms.services.ServiceContractServiceResourcesWrite;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;

import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPException;

public class ContractServiceResourcesWriteClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnection soapConnection;

    public ContractServiceResourcesWriteClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;


    }

    public WsReponse contractServiceResourcesWriteByInputAttribut (ModContractServiceResourcesWrite mod, HttpServerRequest request) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        long duration = System.currentTimeMillis();
        WsReponse reponse = ServiceContractServiceResourcesWrite.getContractSErviceResourcesWrite(mod,CMSUrl,CMSUser,CMSPassword);
        LogWrite.writeLog(
                request.toString(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|contractServiceResourcesWrite",
                request.host(),
                request.headers().get("ORIGIN")
        );
        return reponse;
    }
}
