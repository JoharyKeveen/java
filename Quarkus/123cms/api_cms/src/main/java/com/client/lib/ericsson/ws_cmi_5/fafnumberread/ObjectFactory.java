
package com.client.lib.ericsson.ws_cmi_5.fafnumberread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ericsson.services.ws_cmi_5.fafnumberread package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _FafNumberReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/fafnumberread", "fafNumberReadResponse");
    private final static QName _FafNumberReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/fafnumberread", "fafNumberReadRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ericsson.services.ws_cmi_5.fafnumberread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link FafNumberReadRequest }
     * 
     */
    public FafNumberReadRequest createFafNumberReadRequest() {
        return new FafNumberReadRequest();
    }

    /**
     * Create an instance of {@link FafNumberReadResponse }
     * 
     */
    public FafNumberReadResponse createFafNumberReadResponse() {
        return new FafNumberReadResponse();
    }

    /**
     * Create an instance of {@link ReferenceDTO }
     * 
     */
    public ReferenceDTO createReferenceDTO() {
        return new ReferenceDTO();
    }

    /**
     * Create an instance of {@link FafsResponse }
     * 
     */
    public FafsResponse createFafsResponse() {
        return new FafsResponse();
    }

    /**
     * Create an instance of {@link FAFInformationDTO }
     * 
     */
    public FAFInformationDTO createFAFInformationDTO() {
        return new FAFInformationDTO();
    }

    /**
     * Create an instance of {@link FAFNumberDTO }
     * 
     */
    public FAFNumberDTO createFAFNumberDTO() {
        return new FAFNumberDTO();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FafNumberReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/fafnumberread", name = "fafNumberReadResponse")
    public JAXBElement<FafNumberReadResponse> createFafNumberReadResponse(FafNumberReadResponse value) {
        return new JAXBElement<FafNumberReadResponse>(_FafNumberReadResponse_QNAME, FafNumberReadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FafNumberReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/fafnumberread", name = "fafNumberReadRequest")
    public JAXBElement<FafNumberReadRequest> createFafNumberReadRequest(FafNumberReadRequest value) {
        return new JAXBElement<FafNumberReadRequest>(_FafNumberReadRequest_QNAME, FafNumberReadRequest.class, null, value);
    }

}
