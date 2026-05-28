
package com.client.lib.ericsson.ws_cmi_5.customerpromotionsread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ericsson.services.ws_cmi_5.customerpromotionsread package. 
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

    private final static QName _CustomerPromotionsReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/customerpromotionsread", "customerPromotionsReadRequest");
    private final static QName _CustomerPromotionsReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/customerpromotionsread", "customerPromotionsReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ericsson.services.ws_cmi_5.customerpromotionsread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CustomerPromotionsReadResponse }
     * 
     */
    public CustomerPromotionsReadResponse createCustomerPromotionsReadResponse() {
        return new CustomerPromotionsReadResponse();
    }

    /**
     * Create an instance of {@link CustomerPromotionsReadRequest }
     * 
     */
    public CustomerPromotionsReadRequest createCustomerPromotionsReadRequest() {
        return new CustomerPromotionsReadRequest();
    }

    /**
     * Create an instance of {@link CustomerPromotionsReadOutPutDTO }
     * 
     */
    public CustomerPromotionsReadOutPutDTO createCustomerPromotionsReadOutPutDTO() {
        return new CustomerPromotionsReadOutPutDTO();
    }

    /**
     * Create an instance of {@link RestrictedContractsResponse }
     * 
     */
    public RestrictedContractsResponse createRestrictedContractsResponse() {
        return new RestrictedContractsResponse();
    }

    /**
     * Create an instance of {@link CustomerPromotionsReadInputDTO }
     * 
     */
    public CustomerPromotionsReadInputDTO createCustomerPromotionsReadInputDTO() {
        return new CustomerPromotionsReadInputDTO();
    }

    /**
     * Create an instance of {@link ReferenceDTO }
     * 
     */
    public ReferenceDTO createReferenceDTO() {
        return new ReferenceDTO();
    }

    /**
     * Create an instance of {@link PromotionAssignmentStateResponse }
     * 
     */
    public PromotionAssignmentStateResponse createPromotionAssignmentStateResponse() {
        return new PromotionAssignmentStateResponse();
    }

    /**
     * Create an instance of {@link PromotionAssignmentStateDTO }
     * 
     */
    public PromotionAssignmentStateDTO createPromotionAssignmentStateDTO() {
        return new PromotionAssignmentStateDTO();
    }

    /**
     * Create an instance of {@link PromotionPackagesResponse }
     * 
     */
    public PromotionPackagesResponse createPromotionPackagesResponse() {
        return new PromotionPackagesResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CustomerPromotionsReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/customerpromotionsread", name = "customerPromotionsReadRequest")
    public JAXBElement<CustomerPromotionsReadRequest> createCustomerPromotionsReadRequest(CustomerPromotionsReadRequest value) {
        return new JAXBElement<CustomerPromotionsReadRequest>(_CustomerPromotionsReadRequest_QNAME, CustomerPromotionsReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CustomerPromotionsReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/customerpromotionsread", name = "customerPromotionsReadResponse")
    public JAXBElement<CustomerPromotionsReadResponse> createCustomerPromotionsReadResponse(CustomerPromotionsReadResponse value) {
        return new JAXBElement<CustomerPromotionsReadResponse>(_CustomerPromotionsReadResponse_QNAME, CustomerPromotionsReadResponse.class, null, value);
    }

}
