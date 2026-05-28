package com.client;

import api.cms.config.LogWrite;

import com.client.lib.cms.contract.ContractsSearchService;
import com.client.lib.cms.services.ServiceContractRessourcesReplace;
import com.client.lib.ericsson.ws_cil_5.contractresourcesreplace.ContractResourcesReplaceRequest;
import com.client.lib.ericsson.ws_cil_5.contractresourcesreplace.ContractResourcesReplaceResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsListpartResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsSearchResponse;
import io.vertx.core.http.HttpServerRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import java.util.List;

public class ContractRessourcesReplaceClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    String ORIGINHOSTNAME;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public ContractRessourcesReplaceClient(String CMSUrl, String CMSUser, String CMSPassword, String originHostname) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
        this.ORIGINHOSTNAME =originHostname;

    }


    public ContractResourcesReplaceResponse setContractRessourcesReplaceClientByMsisdn (String msisdn, String oldResNum, Long resId, HttpServerRequest request) throws Exception {
        ContractResourcesReplaceResponse contractResourcesReplaceResponse = new ContractResourcesReplaceResponse();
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
            return setContractRessourcesReplaceClientByInputAttribut(contractListpartResponse.getCoId(), oldResNum,resId,request);
        }
        return null;
    }

    public ContractResourcesReplaceResponse setContractRessourcesReplaceClientByInputAttribut(Long coId, String oldResNum, Long resId, HttpServerRequest request) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceContractRessourcesReplace.createSOAPRequest(coId,oldResNum,resId,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractRessourcesReplace",
                request.host(),
                request.headers().get("ORIGIN")
        );
        return (ContractResourcesReplaceResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection, ContractResourcesReplaceResponse.class);
    }

}
