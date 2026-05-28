package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.contract.ContractsSearchService;
import com.client.lib.cms.models.ModCustomerInfoWrite;
import com.client.lib.cms.services.ServiceCustomerInfoWrite;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsListpartResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsSearchResponse;
import com.client.lib.ericsson.ws_cil_5.customerinfowrite.InputAttributes;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import java.util.List;

public class CustomerInfoWriteClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    String ORIGINHOSTNAME;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public CustomerInfoWriteClient(String CMSUrl, String CMSUser, String CMSPassword, String originHostname) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
        this.ORIGINHOSTNAME =originHostname;

    }


    public WsReponse setCustomerInfoWriteByMsisdn(String msisdn, HttpServerRequest request) throws Exception {
        WsReponse wsReponse = new WsReponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(null, msisdn, null, null,null,null,
                null,null,null,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractSearch",
                request.host(),
                request.headers().get("ORIGIN")
        );
        JAXBContext jaxbContext = JAXBContext.newInstance(ContractsSearchResponse.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        Document document = soapResponse.getSOAPBody().extractContentAsDocument();
        ContractsSearchResponse contractsSearchResponse = (ContractsSearchResponse) unmarshaller.unmarshal(document);
        ContractsResponse contracts = contractsSearchResponse.getContracts();
        List<ContractsListpartResponse> contractsListpartResponseList = contracts.getItem();
        ContractsListpartResponse contractListpartResponse = new ContractsListpartResponse();
        contractListpartResponse = contractsSearchResponse.getContracts().getItem().get(0);
        for (ContractsListpartResponse currentContractListpartResponse : contractsListpartResponseList) {
            if (currentContractListpartResponse.isCurrentDn()) {
                contractListpartResponse = currentContractListpartResponse;
                break;
            }
        }
        soapConnection.close();
        if (contractListpartResponse.getCsId() != null) {
            ModCustomerInfoWrite modCustomerInfoWrite= new ModCustomerInfoWrite();
            InputAttributes inputAttributes = new InputAttributes();
            inputAttributes.setCsId(contractListpartResponse.getCsId());
            inputAttributes.setCsIdPub(contractListpartResponse.getCsIdPub());
            modCustomerInfoWrite.setInputAttributes(inputAttributes);
            return setCustomerInfoWriteByInputAttribut(modCustomerInfoWrite,request);
        }
        return null;
    }

    public WsReponse setCustomerInfoWriteByInputAttribut(ModCustomerInfoWrite modCustomerInfoWrite,HttpServerRequest request) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceCustomerInfoWrite.createSOAPRequest(modCustomerInfoWrite,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|CustomerInfoWrite",
                request.host(),
                request.headers().get("ORIGIN")
        );
        return soapCallResponse.callSoapResponse(soapResponse,soapConnection, WsReponse.class);
    }
}
