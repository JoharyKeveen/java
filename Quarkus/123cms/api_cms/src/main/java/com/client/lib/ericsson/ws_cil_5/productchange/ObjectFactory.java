
package com.client.lib.ericsson.ws_cil_5.productchange;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.productchange package.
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

    private final static QName _ProductChangeRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/productchange", "productChangeRequest");
    private final static QName _ProductChangeResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/productchange", "productChangeResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.productchange
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ProductChangeRequest }
     * 
     */
    public ProductChangeRequest createProductChangeRequest() {
        return new ProductChangeRequest();
    }

    /**
     * Create an instance of {@link ProductChangeResponse }
     * 
     */
    public ProductChangeResponse createProductChangeResponse() {
        return new ProductChangeResponse();
    }

    /**
     * Create an instance of {@link ServicesDroppedListpartResponse }
     * 
     */
    public ServicesDroppedListpartResponse createServicesDroppedListpartResponse() {
        return new ServicesDroppedListpartResponse();
    }

    /**
     * Create an instance of {@link ServicesDroppedResponse }
     * 
     */
    public ServicesDroppedResponse createServicesDroppedResponse() {
        return new ServicesDroppedResponse();
    }

    /**
     * Create an instance of {@link ServicesAddedListpartResponse }
     * 
     */
    public ServicesAddedListpartResponse createServicesAddedListpartResponse() {
        return new ServicesAddedListpartResponse();
    }

    /**
     * Create an instance of {@link ServicesAddedResponse }
     * 
     */
    public ServicesAddedResponse createServicesAddedResponse() {
        return new ServicesAddedResponse();
    }

    /**
     * Create an instance of {@link SequenceOfServicesAndServicePackagesListpartRequest }
     * 
     */
    public SequenceOfServicesAndServicePackagesListpartRequest createSequenceOfServicesAndServicePackagesListpartRequest() {
        return new SequenceOfServicesAndServicePackagesListpartRequest();
    }

    /**
     * Create an instance of {@link SequenceOfServicesAndServicePackagesRequest }
     * 
     */
    public SequenceOfServicesAndServicePackagesRequest createSequenceOfServicesAndServicePackagesRequest() {
        return new SequenceOfServicesAndServicePackagesRequest();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ProductChangeRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/productchange", name = "productChangeRequest")
    public JAXBElement<ProductChangeRequest> createProductChangeRequest(ProductChangeRequest value) {
        return new JAXBElement<ProductChangeRequest>(_ProductChangeRequest_QNAME, ProductChangeRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ProductChangeResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/productchange", name = "productChangeResponse")
    public JAXBElement<ProductChangeResponse> createProductChangeResponse(ProductChangeResponse value) {
        return new JAXBElement<ProductChangeResponse>(_ProductChangeResponse_QNAME, ProductChangeResponse.class, null, value);
    }

}
