package api.cms.adapters.services.clients;

import api.cms.domain.AddressWrite.AddressWriteRequest;
import api.cms.domain.AddressWrite.AddressWriteResponse;
import api.cms.domain.AddressWrite.InputAttributes;
import api.cms.domain.AddressWrite.ModAddressWrite;
import api.cms.domain.SessionChangeRequest;
import api.cms.domain.ValuesListpartRequest;
import api.cms.domain.ValuesRequest;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.soap.*;
import org.w3c.dom.Document;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import java.util.Date;
import java.util.GregorianCalendar;

public class AddressWriteClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;


    public final static SOAPMessage createSOAPRequest(ModAddressWrite modAddressWrite, String cmsUser, String cmsPassword) throws Exception {
        AddressWriteRequest addressWriteRequest = new AddressWriteRequest();
        InputAttributes inputAttributes = new InputAttributes();
        //addressWrite inputattribut
        if(modAddressWrite.getCsId() != null) inputAttributes.setCsId(modAddressWrite.getCsId());
        if(modAddressWrite.getCsIdPub() != null) inputAttributes.setCsIdPub(modAddressWrite.getCsIdPub());
        inputAttributes.setAdrSex(modAddressWrite.getAdrSex());
        inputAttributes.setAdrNationalityPub(modAddressWrite.getAdrNationalityPub());
        inputAttributes.setAdrBirthdt(getXMLGregorianCalendarFromDate(modAddressWrite.getAdrBirthdt()));
        inputAttributes.setMasCodePub(modAddressWrite.getMasCodePub());
        inputAttributes.setTtlIdPub(modAddressWrite.getTtlIdPub());
        inputAttributes.setAdrFname(modAddressWrite.getAdrFname());
        inputAttributes.setAdrLname(modAddressWrite.getAdrLname());
        inputAttributes.setAdrJbdes(modAddressWrite.getAdrJbdes());
        inputAttributes.setAdrCity(modAddressWrite.getAdrCity());
        inputAttributes.setAdrZip(modAddressWrite.getAdrZip());
        inputAttributes.setAdrStreet(modAddressWrite.getAdrStreet());
        inputAttributes.setAdrEmail(modAddressWrite.getAdrEmail());
        inputAttributes.setIdtypeCode(modAddressWrite.getIdtypeCode());
        inputAttributes.setAdrIdno(modAddressWrite.getAdrIdno());
        inputAttributes.setCountryIdPub(modAddressWrite.getCountryIdPub());
        inputAttributes.setCountryId(modAddressWrite.getCountryId());
        inputAttributes.setAdrSeq(1l);
        inputAttributes.setAdrBirthdt(getXMLGregorianCalendarFromDate(modAddressWrite.getAdrBirthdt()));
        inputAttributes.setAdrStreetno(modAddressWrite.getAdrStreetno());
        inputAttributes.setAdrNationality(modAddressWrite.getAdrNationality());
        inputAttributes.setAdrPhn1Area(modAddressWrite.getAdrPhn1Area());
        inputAttributes.setAdrPhn1(modAddressWrite.getAdrPhn1());
        inputAttributes.setAdrPhn2Area(modAddressWrite.getAdrPhn2Area());
        inputAttributes.setAdrPhn2(modAddressWrite.getAdrPhn2());
        //end addressWrite InputAttribut
        addressWriteRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        addressWriteRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(AddressWriteRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(addressWriteRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "";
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

    public AddressWriteClient(String CMSUrl, String CMSUser, String CMSPassword) {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }

    public AddressWriteResponse setAddressWrite(ModAddressWrite modAddressWrite) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(modAddressWrite,CMSUser, CMSPassword), CMSUrl);

        return (AddressWriteResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection, AddressWriteResponse.class);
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
