package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.services.utils.SoapUtils;
import com.client.lib.ericsson.ws_cil_5.directorynumberstatuswrite.DirectoryNumberStatusWriteRequest;
import com.client.lib.ericsson.ws_cil_5.directorynumberstatuswrite.InputAttributes;
import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;

public class DirectoryNumberStatusWriteClient {

    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;


    public DirectoryNumberStatusWriteClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }

    public final static SOAPMessage createSOAPRequest(Long plcode, Long plnetId, String dnNum, String status , String cmsUser, String cmsPassword) throws Exception {
        DirectoryNumberStatusWriteRequest directoryNumberStatusWriteRequest = new DirectoryNumberStatusWriteRequest();
        InputAttributes inputAttributes = new InputAttributes();
        if(plcode != null) inputAttributes.setPlcode(plcode);
        if(plnetId != null) inputAttributes.setPlnetId(plnetId);
        if(dnNum != null ) inputAttributes.setDnNum(dnNum);
        if(status != null) inputAttributes.setStatus(status);
        directoryNumberStatusWriteRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");

        directoryNumberStatusWriteRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(DirectoryNumberStatusWriteRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(directoryNumberStatusWriteRequest,document);

        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();

        SOAPPart soapPart = soapMessage.getSOAPPart();

        String serverURI = " ";

        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("con", serverURI);

        serverURI = "http://ericsson.com/services/ws_CIL_4/sessionchange";

        envelope.addNamespaceDeclaration("ses",serverURI);

        SOAPBody soapBody = envelope.getBody();
        soapBody.addDocument(document);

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

    public WsReponse setDirectoryNumberStatusWriteClient(Long plcode, Long plnetId, String dnNum, String status, HttpServerRequest request) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration = System.currentTimeMillis();
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|DirectoryNumberStatusWrite",
                request.host(),
                request.headers().get("ORIGIN")
        );
        SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(plcode,plnetId,dnNum,status,CMSUser, CMSPassword), CMSUrl);
        return soapCallResponse.callSoapResponse(soapResponse,soapConnection, WsReponse.class);
    }
}
