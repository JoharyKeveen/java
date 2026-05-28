package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.services.ServiceContractDeviceAdd;
import com.client.lib.ericsson.ws_cil_5.contractdeviceadd.ContractDeviceAddResponse;

import io.vertx.core.http.HttpServerRequest;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import java.util.List;

public class ContractDeviceAddClient {

    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public ContractDeviceAddClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;


    }

    public ContractDeviceAddResponse contractDeviceAddResponseByInputAttribut (long resType,long resId, HttpServerRequest request) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceContractDeviceAdd.createSOAPRequest(resType,resId,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.toString(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractDeviceAdd",
                request.host(),
                request.headers().get("ORIGIN")
        );
        return (ContractDeviceAddResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection, ContractDeviceAddResponse.class);
    }

}
