package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.contract.ContractsSearchService;
import com.client.lib.cms.services.ServiceUsageDataRecords;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsListpartResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsSearchResponse;
import com.client.lib.ericsson.ws_cmi_5.usagedatarecordsread.UsageDataRecordsReadResponse;
import io.vertx.core.http.HttpServerRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import java.util.Date;
import java.util.List;

public class UsageDataRecordsClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public UsageDataRecordsClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }


    public UsageDataRecordsReadResponse getUsageDataRecordsByMsisdn(String msisdn, Long coId, Long csId, Long searchLimit, Date startFromDate, Date startToDate, HttpServerRequest request) throws Exception {
        UsageDataRecordsReadResponse usageDataRecordsReadResponse = new UsageDataRecordsReadResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(null,msisdn,null, null,null,null,
                null,null,null,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                msisdn,
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractsSearchCurrent",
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
            return getUsageDataRecordsByAttribut(null,contractListpartResponse.getCsId(),searchLimit,startFromDate,startToDate, request);
        }
        return null;
    }

    public UsageDataRecordsReadResponse getUsageDataRecordsByAttribut(Long coId, Long csId , Long searchLimit, Date startFromDate, Date startToDate,HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceUsageDataRecords.createSOAPRequest(coId,csId,searchLimit,startFromDate,startToDate,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                csId.toString(),
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|UsageDataRecordsRead",
                request.host(),
                request.headers().get("ORIGIN")
        );

        SoapCallResponse soapCallResponse = new SoapCallResponse();
        return (UsageDataRecordsReadResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,UsageDataRecordsReadResponse.class);
    }
}
