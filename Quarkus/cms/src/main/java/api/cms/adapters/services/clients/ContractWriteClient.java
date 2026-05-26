package api.cms.adapters.services.clients;

import api.cms.domain.ContractWrite.ContractWriteRequest;
import api.cms.domain.ContractWrite.ContractWriteResponse;
import api.cms.domain.ContractWrite.InputAttributes;
import api.cms.domain.ContractWrite.ModContractWrite;
import api.cms.domain.SessionChangeRequest;
import api.cms.domain.ValuesListpartRequest;
import api.cms.domain.ValuesRequest;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.soap.*;
import org.w3c.dom.Document;

import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import java.math.BigInteger;

public class ContractWriteClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;


    public ContractWriteClient(String CMSUrl, String CMSUser, String CMSPassword){
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }

    public final static SOAPMessage createSOAPRequest(ModContractWrite mod, String cmsUser, String cmsPassword) throws Exception {
        ContractWriteRequest contractWriteRequest = new ContractWriteRequest();
        InputAttributes inputAttributes = new InputAttributes();
        if(mod.getIvrLangId() != null) inputAttributes.setIvrLangId(mod.getIvrLangId());
        if(mod.getCoStatus() != null) inputAttributes.setCoStatus(BigInteger.valueOf(mod.getCoStatus()));
        if(mod.getReason() != null) inputAttributes.setReason(Long.valueOf(mod.getReason()));
        if(mod.getCoDevRetention() != null) inputAttributes.setCoDevRetention(BigInteger.valueOf(mod.getCoDevRetention()));
        inputAttributes.setCoId(mod.getCoId());
        contractWriteRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesListpartRequest valuesListpartRequest1 = new ValuesListpartRequest();
        valuesListpartRequest1.setKey("PROCESS");
        valuesListpartRequest1.setValue("CX");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        valuesRequest.getItem().add(valuesListpartRequest1);
        sessionChangeRequest.setValues(valuesRequest);
        contractWriteRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(ContractWriteRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(contractWriteRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "http://ericsson.com/services/ws_CMI_5/contractwrite";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("con", serverURI);
        serverURI = "http://ericsson.com/services/ws_CMI_5/sessionchange";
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

    public ContractWriteResponse setContractWriteByInputAttribut(ModContractWrite mod) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(mod,CMSUser, CMSPassword), CMSUrl);
        return (ContractWriteResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection, ContractWriteResponse.class);
    }
}
