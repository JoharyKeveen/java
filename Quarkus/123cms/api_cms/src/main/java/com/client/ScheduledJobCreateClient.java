package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.contract.ContractsSearchService;
import com.client.lib.cms.models.ModScheduleJobCreate;
import com.client.lib.cms.services.ServiceAddressWrite;
import com.client.lib.cms.services.ServiceScheduledJobCreate;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsListpartResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsSearchResponse;
import com.client.lib.ericsson.ws_cil_5.scheduledjobcreate.InputAttributes;
import com.client.lib.ericsson.ws_cil_5.scheduledjobcreate.ScheduledJobCreateRequest;
import com.client.lib.ericsson.ws_cil_5.scheduledjobcreate.ScheduledJobCreateResponse;
import com.client.lib.ericsson.ws_cmi_5.balancehistoryread.BalanceHistoryReadResponse;
import io.vertx.core.http.HttpServerRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

public class ScheduledJobCreateClient {

    static String CMSUrl;
    static String CMSUser;
    static String CMSPassword;
    static SOAPConnectionFactory soapConnectionFactory;
    static SOAPConnection soapConnection;

    public ScheduledJobCreateClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }

    public ScheduledJobCreateResponse setScheduledJobCreate(ModScheduleJobCreate modScheduleJobCreate,HttpServerRequest request) throws Exception {

        ScheduledJobCreateResponse scheduledJobCreateResponse = new ScheduledJobCreateResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration = System.currentTimeMillis();

        SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(null, modScheduleJobCreate.getMsisdn(),null, null,null,null,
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
        contractListpartResponse = contractsSearchResponse.getContracts().getItem().get(0);
        for (ContractsListpartResponse currentContractListpartResponse : contractsListpartResponseList) {
            if (currentContractListpartResponse.isCurrentDn()) {
                contractListpartResponse = currentContractListpartResponse;
                break;
            }
        }

        soapConnection.close();
        if(contractListpartResponse != null && (contractListpartResponse.getResponseCode().equals(0) || contractListpartResponse.getResponseCode() == 0)){
            modScheduleJobCreate.setCoId(contractListpartResponse.getCoId());
            modScheduleJobCreate.setCsId(contractListpartResponse.getCsId());
            return setScheduledJobCreateAttribut(modScheduleJobCreate,request);
        }
        return null;

    }
    private static ScheduledJobCreateResponse setScheduledJobCreateAttribut(ModScheduleJobCreate modScheduleJobCreate, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        InputAttributes inputAttributes = new InputAttributes();
        inputAttributes.setCommandList(modScheduleJobCreate.getCommandList());
        inputAttributes.setDescription(modScheduleJobCreate.getDescription());
        inputAttributes.setExecutionDate(getXMLGregorianCalendarFromDate(modScheduleJobCreate.getExecutionDate()));
        inputAttributes.setCoId(modScheduleJobCreate.getCoId());
        inputAttributes.setCsId(modScheduleJobCreate.getCsId());
        inputAttributes.setState(modScheduleJobCreate.getState());
        inputAttributes.setRemarks(modScheduleJobCreate.getRemarks());

        SOAPMessage soapResponse = soapConnection.call(ServiceScheduledJobCreate.createSOAPRequest(inputAttributes,CMSUser, CMSPassword), CMSUrl);
        SoapCallResponse soapCallResponse =new SoapCallResponse();
        return (ScheduledJobCreateResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,ScheduledJobCreateResponse.class);

    }
    public final static XMLGregorianCalendar getXMLGregorianCalendarFromDate(Date date) throws DatatypeConfigurationException {
        if(date != null){

            GregorianCalendar c = new GregorianCalendar();
            c.setTime(date);
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(c);

        }
        return null;
    }

}
