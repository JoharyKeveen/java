package api.cms.adapters.services.clients;

import api.cms.adapters.services.clients.lib.ResponseCode;
import api.cms.domain.ContractsSearchService.ContractsListpartResponse;
import api.cms.domain.ContractsSearchService.ContractsSearchRequest;
import api.cms.domain.ContractsSearchService.ContractsSearchResponse;
import api.cms.domain.ContractsSearchService.InputAttributes;
import api.cms.domain.SessionChangeRequest;
import api.cms.domain.ValuesListpartRequest;
import api.cms.domain.ValuesRequest;
import api.cms.domain.WsReponse;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.soap.*;
import io.vertx.core.http.HttpServerRequest;
import org.w3c.dom.Document;

import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import java.math.BigInteger;

public class ContractSearchClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public ContractSearchClient(String CMSUrl, String CMSUser, String CMSPassword){
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }

    public final static SOAPMessage createSOAPRequest(String csIdPub,String msisdn,String stmedno,Long csId,Long coStatus,Long srchCount,String dirnum,String searcher, String adrEmail, String cmsUser, String cmsPassword) throws Exception {
        ContractsSearchRequest contractsSearchRequest = new ContractsSearchRequest();
        InputAttributes inputAttributes = new InputAttributes();
        if(msisdn != null) inputAttributes.setDirnum(msisdn);
        else if(stmedno != null) inputAttributes.setSmNum(stmedno);
        if(csId != null) inputAttributes.setCsId(csId);
        if(coStatus != null) inputAttributes.setCoStatus(BigInteger.valueOf(coStatus));
        if(srchCount != null) inputAttributes.setSrchCount(srchCount);
        if(dirnum != null) inputAttributes.setDirnum(dirnum);
        if(searcher != null) inputAttributes.setSearcher(searcher);
        if(csIdPub != null) inputAttributes.setCsIdPub(csIdPub);
        if(adrEmail != null) inputAttributes.setAdrEmail(adrEmail.trim());

        contractsSearchRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        contractsSearchRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(ContractsSearchRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(contractsSearchRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "http://ericsson.com/services/ws_CIL_5/contractssearch";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("con", serverURI);
        serverURI = "http://ericsson.com/services/ws_CIL_5/sessionchange";
        envelope.addNamespaceDeclaration("ses", serverURI);
        // SOAP Body
        SOAPBody soapBody = envelope.getBody();
        soapBody.addDocument(document);
        // SOAP Header
        SOAPHeader soapHeader = envelope.getHeader();
        SOAPElement security =
                soapHeader.addChildElement("Security", "wsse", "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd");
        SOAPElement usernameToken =
                security.addChildElement("UsernameToken", "wsse");
        usernameToken.addAttribute(new QName("xmlns:wsu"), "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd");
        SOAPElement username =
                usernameToken.addChildElement("Username", "wsse");
        username.addTextNode(cmsUser);
        SOAPElement password =
                usernameToken.addChildElement("Password", "wsse");
        password.setAttribute("Type", "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText");
        password.addTextNode(cmsPassword);
        soapMessage.saveChanges();
        return soapMessage;
    }

    public ContractsListpartResponse contractsSearchService(String csIdPub, String msisdn, String stmedno, Long csId, Long coStatus, Long srchCount, String dirnum, String searcher, String adrEmail) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(csIdPub,msisdn,stmedno,csId,coStatus,srchCount,dirnum,searcher, adrEmail, CMSUser, CMSPassword), CMSUrl);

        SoapCallResponse soapCallResponse = new SoapCallResponse();
        ContractsSearchResponse contractsSearchResponse    = (ContractsSearchResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,ContractsSearchResponse.class);
        WsReponse contractListPartResponse = new ContractsListpartResponse();
        try {
            contractListPartResponse = contractsSearchResponse.getContracts().getItem().get(0);
        }catch (Exception e){
            e.getCause();
        }
        for(ContractsListpartResponse contracts : contractsSearchResponse.getContracts().getItem())
        {
            if (contracts.isCurrentDn())
            {
                contractListPartResponse = contracts;
                break;
            }
        }

        soapConnection.close();
        contractListPartResponse.setFaultString(ResponseCode.OK.getDesc());
        contractListPartResponse.setResponseCode(ResponseCode.OK.getCode());

        return (ContractsListpartResponse) contractListPartResponse;
    }


    public ContractsSearchResponse contractsSearchAll(String csIdPub,String msisdn,String stmedno,Long csId,Long coStatus,Long srchCount,String dirnum,String searcher, String adrEmail) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(csIdPub,msisdn,stmedno,csId,coStatus,srchCount,dirnum,searcher, adrEmail, CMSUser, CMSPassword), CMSUrl);
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        return (ContractsSearchResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,ContractsSearchResponse.class);
    }
}
