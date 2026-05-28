
package com.client.lib.ericsson.ws_cil_5.addresswrite;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.addresswrite package.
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

    private final static QName _AddressWriteRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/addresswrite", "addressWriteRequest");
    private final static QName _AddressWriteResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/addresswrite", "addressWriteResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.addresswrite
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link AddressWriteRequest }
     * 
     */
    public AddressWriteRequest createAddressWriteRequest() {
        return new AddressWriteRequest();
    }

    /**
     * Create an instance of {@link AddressWriteResponse }
     * 
     */
    public AddressWriteResponse createAddressWriteResponse() {
        return new AddressWriteResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddressWriteRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/addresswrite", name = "addressWriteRequest")
    public JAXBElement<AddressWriteRequest> createAddressWriteRequest(AddressWriteRequest value) {
        return new JAXBElement<AddressWriteRequest>(_AddressWriteRequest_QNAME, AddressWriteRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddressWriteResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/addresswrite", name = "addressWriteResponse")
    public JAXBElement<AddressWriteResponse> createAddressWriteResponse(AddressWriteResponse value) {
        return new JAXBElement<AddressWriteResponse>(_AddressWriteResponse_QNAME, AddressWriteResponse.class, null, value);
    }

}
