package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.contract.ContractsSearchService;
import com.client.lib.cms.services.ServiceContractServicesWrite;
import com.client.lib.ericsson.ws_cil_5.contractserviceswrite.ContractServicesWriteResponse;
import com.client.lib.ericsson.ws_cil_5.contractserviceswrite.ServicesListpartRequest;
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

public class ContractServicesWriteClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    String ORIGINHOSTNAME;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public ContractServicesWriteClient(String CMSUrl, String CMSUser, String CMSPassword, String originHostname) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
        this.ORIGINHOSTNAME =originHostname;

    }


    public ContractServicesWriteResponse contractServicesWriteResponseByMsisdn (String msisdn,List<ServicesListpartRequest> servicesListpartRequests, HttpServerRequest request) throws Exception {
        ContractServicesWriteResponse contractServicesWriteResponse = new ContractServicesWriteResponse();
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
            return setContractServicesWriteResponseByInputAttribut(contractListpartResponse.getCoId(), servicesListpartRequests,request);
        }
        return null;
    }

    public ContractServicesWriteResponse setContractServicesWriteResponseByInputAttribut(Long coId, List<ServicesListpartRequest> servicesListpartRequests, HttpServerRequest request) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceContractServicesWrite.createSOAPRequest(coId,servicesListpartRequests,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractServicesWrite",
                request.host(),
                request.headers().get("ORIGIN")
        );
        return (ContractServicesWriteResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection, ContractServicesWriteResponse.class);
    }
}
