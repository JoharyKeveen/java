package api.cms.adapters.services.clients;

import api.cms.adapters.services.clients.lib.ResponseCode;
import api.cms.domain.WsReponse;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;
import org.w3c.dom.Document;

public class SoapCallResponse {
    public WsReponse callSoapResponse(SOAPMessage soapResponse, SOAPConnection soapConnection, Class classResponse) throws JAXBException, SOAPException, InstantiationException, IllegalAccessException {
        WsReponse wsReponse=new WsReponse();
        if(soapResponse != null){
            boolean isFault = soapResponse.getSOAPBody().hasFault();
            if(classResponse != null && !isFault){
                JAXBContext jaxbContext =  JAXBContext.newInstance(classResponse);
                Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                Document document = soapResponse.getSOAPBody().extractContentAsDocument();
                wsReponse = (WsReponse) unmarshaller.unmarshal(document);
                wsReponse.setResponseCode(ResponseCode.OK.getCode());
                wsReponse.setFaultString(ResponseCode.OK.getDesc());
                return wsReponse;
            }else if(classResponse != null){
                wsReponse = (WsReponse) classResponse.newInstance();
                wsReponse.setResponseCode(ResponseCode.FAULT_SOAP.getCode());
                wsReponse.setFaultcode(soapResponse.getSOAPBody().getFault().getFaultCode());
                wsReponse.setFaultString(soapResponse.getSOAPBody().getFault().getFaultString());
                return wsReponse;
            }
        }else wsReponse.setResponseCode(ResponseCode.OK.getCode());
        if(soapConnection != null) soapConnection.close();
        return wsReponse;
    }
}
