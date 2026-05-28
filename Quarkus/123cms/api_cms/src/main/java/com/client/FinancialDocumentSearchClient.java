package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.contract.ContractsSearchService;
import com.client.lib.cms.services.ServiceFinancialDocumentSearch;
import com.client.lib.ericsson.ws_cil_4.financialdocumentsearch.FinancialDocumentSearchResponse;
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

public class FinancialDocumentSearchClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public FinancialDocumentSearchClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {

        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;

    }

    public FinancialDocumentSearchResponse getFinancialDocumentSearchByMsisdn(String msisdn, Integer resultLimit, String ref, String documentStatus, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(null,msisdn,null, null,null,null,
                null,null,null,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractSearchCurrent",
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
        if(!contractsSearchResponse.getContracts().getItem().isEmpty()){
            contractListpartResponse = contractsSearchResponse.getContracts().getItem().get(0);
        }
        System.out.println("index: "+contractListpartResponse);
        for (ContractsListpartResponse currentContractListpartResponse : contractsListpartResponseList) {
            if (currentContractListpartResponse.isCurrentDn()) {
                contractListpartResponse = currentContractListpartResponse;
                break;
            }
        }
        soapConnection.close();
        if (contractListpartResponse.getCoId() != null) {
            return getFinancialDocumentSearchByAttribut(contractListpartResponse.getCsId(),resultLimit,ref,documentStatus,request);
        }
        return null;
    }

    public FinancialDocumentSearchResponse getFinancialDocumentSearchByAttribut(Long csId, Integer resultLimit, String ref, String documentStatus,HttpServerRequest request) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
        SOAPConnection soapConnection = soapConnectionFactory.createConnection();
        long duration = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceFinancialDocumentSearch.createSOAPRequest(csId,resultLimit,ref,documentStatus, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|FinancialDocumentSearch",
                request.host(),
                request.headers().get("ORIGIN")
        );
        return (FinancialDocumentSearchResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,FinancialDocumentSearchResponse.class);
    }
}
