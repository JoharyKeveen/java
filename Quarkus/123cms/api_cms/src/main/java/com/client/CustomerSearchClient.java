package com.client;

import api.cms.config.LogWrite;
import core.ResponseCode;
import com.client.lib.cms.contract.ContractsSearchService;
import com.client.lib.cms.services.ServiceCustomerSearch;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsListpartResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsSearchResponse;
import com.client.lib.ericsson.ws_cil_5.customerssearch.CustomersSearchResponse;
import io.vertx.core.http.HttpServerRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import java.util.List;

public class CustomerSearchClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public CustomerSearchClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }


    public CustomersSearchResponse getCustomerSearchByMsisdn(String msisdn, HttpServerRequest request) throws Exception {

            CustomersSearchResponse customersSearchResponse= new CustomersSearchResponse();
            System.out.println("msisdn "+msisdn);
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

            if(contractsSearchResponse.getContracts().getItem().stream().toArray().length > 0) { //check for geting the last contract
                contractListpartResponse = contractsSearchResponse.getContracts().getItem().get(0);

                for (ContractsListpartResponse currentContractListpartResponse : contractsListpartResponseList) {
                    if (currentContractListpartResponse.isCurrentDn()) {
                        contractListpartResponse = currentContractListpartResponse;
                        break;
                    }
                }
            }
            soapConnection.close();


                if (contractListpartResponse.getCsCode() != null) {
                    return getCustomerSearchByAttribut(null, contractListpartResponse.getCsCode(), null, null, null, null, null, null, null, request);
                }else{
                    customersSearchResponse.setResponseCode(0);
                    customersSearchResponse.setFaultString("Successful");
                    return customersSearchResponse;
                }

       // return null;
    }

    public CustomersSearchResponse getCustomerSearchByAttribut(String adrIdno,String csCode,String csIdPub, String adrLname,String adrFname,
                                                               Boolean flagCase,String partyType,String csStatus,Long srchCount,HttpServerRequest request) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
        SOAPConnection soapConnection = soapConnectionFactory.createConnection();
        long duration = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceCustomerSearch.createSOAPRequest(adrIdno,csCode,csIdPub,adrLname,adrFname,flagCase,partyType,csStatus,srchCount, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|CustomerSearch",
                request.host(),
                request.headers().get("ORIGIN")
        );
        return (CustomersSearchResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,CustomersSearchResponse.class);

    }
}
