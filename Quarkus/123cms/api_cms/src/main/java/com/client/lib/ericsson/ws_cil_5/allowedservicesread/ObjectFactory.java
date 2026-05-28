
package com.client.lib.ericsson.ws_cil_5.allowedservicesread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.allowedservicesread package.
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

    private final static QName _AllowedServicesReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/allowedservicesread", "allowedServicesReadResponse");
    private final static QName _AllowedServicesReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/allowedservicesread", "allowedServicesReadRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.allowedservicesread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link AllowedServicesReadResponse }
     * 
     */
    public AllowedServicesReadResponse createAllowedServicesReadResponse() {
        return new AllowedServicesReadResponse();
    }

    /**
     * Create an instance of {@link AllowedServicesReadRequest }
     * 
     */
    public AllowedServicesReadRequest createAllowedServicesReadRequest() {
        return new AllowedServicesReadRequest();
    }

    /**
     * Create an instance of {@link ListSnCodeResponse }
     * 
     */
    public ListSnCodeResponse createListSnCodeResponse() {
        return new ListSnCodeResponse();
    }

    /**
     * Create an instance of {@link ListSpCodeListpartResponse }
     * 
     */
    public ListSpCodeListpartResponse createListSpCodeListpartResponse() {
        return new ListSpCodeListpartResponse();
    }

    /**
     * Create an instance of {@link ListSpCodeResponse }
     * 
     */
    public ListSpCodeResponse createListSpCodeResponse() {
        return new ListSpCodeResponse();
    }

    /**
     * Create an instance of {@link ListSnCodeListpartResponse }
     * 
     */
    public ListSnCodeListpartResponse createListSnCodeListpartResponse() {
        return new ListSnCodeListpartResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AllowedServicesReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/allowedservicesread", name = "allowedServicesReadResponse")
    public JAXBElement<AllowedServicesReadResponse> createAllowedServicesReadResponse(AllowedServicesReadResponse value) {
        return new JAXBElement<AllowedServicesReadResponse>(_AllowedServicesReadResponse_QNAME, AllowedServicesReadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AllowedServicesReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/allowedservicesread", name = "allowedServicesReadRequest")
    public JAXBElement<AllowedServicesReadRequest> createAllowedServicesReadRequest(AllowedServicesReadRequest value) {
        return new JAXBElement<AllowedServicesReadRequest>(_AllowedServicesReadRequest_QNAME, AllowedServicesReadRequest.class, null, value);
    }

}
