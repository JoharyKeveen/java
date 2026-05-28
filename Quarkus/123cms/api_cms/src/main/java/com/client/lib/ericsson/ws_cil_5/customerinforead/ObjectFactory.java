
package com.client.lib.ericsson.ws_cil_5.customerinforead;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.customerinforead package.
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

    private final static QName _CustomerInfoReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/customerinforead", "customerInfoReadResponse");
    private final static QName _CustomerInfoReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/customerinforead", "customerInfoReadRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.customerinforead
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CustomerInfoReadResponse }
     * 
     */
    public CustomerInfoReadResponse createCustomerInfoReadResponse() {
        return new CustomerInfoReadResponse();
    }

    /**
     * Create an instance of {@link CustomerInfoReadRequest }
     * 
     */
    public CustomerInfoReadRequest createCustomerInfoReadRequest() {
        return new CustomerInfoReadRequest();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CustomerInfoReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/customerinforead", name = "customerInfoReadResponse")
    public JAXBElement<CustomerInfoReadResponse> createCustomerInfoReadResponse(CustomerInfoReadResponse value) {
        return new JAXBElement<CustomerInfoReadResponse>(_CustomerInfoReadResponse_QNAME, CustomerInfoReadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CustomerInfoReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/customerinforead", name = "customerInfoReadRequest")
    public JAXBElement<CustomerInfoReadRequest> createCustomerInfoReadRequest(CustomerInfoReadRequest value) {
        return new JAXBElement<CustomerInfoReadRequest>(_CustomerInfoReadRequest_QNAME, CustomerInfoReadRequest.class, null, value);
    }

}
