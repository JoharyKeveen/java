
package com.client.lib.ericsson.ws_cmi_5.contractprepaiddataread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ericsson.services.ws_cmi_5.contractprepaiddataread package. 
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

    private final static QName _ContractPrepaidDataReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractprepaiddataread", "contractPrepaidDataReadResponse");
    private final static QName _ContractPrepaidDataReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractprepaiddataread", "contractPrepaidDataReadRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ericsson.services.ws_cmi_5.contractprepaiddataread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ContractPrepaidDataReadRequest }
     * 
     */
    public ContractPrepaidDataReadRequest createContractPrepaidDataReadRequest() {
        return new ContractPrepaidDataReadRequest();
    }

    /**
     * Create an instance of {@link ContractPrepaidDataReadResponse }
     * 
     */
    public ContractPrepaidDataReadResponse createContractPrepaidDataReadResponse() {
        return new ContractPrepaidDataReadResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractPrepaidDataReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractprepaiddataread", name = "contractPrepaidDataReadResponse")
    public JAXBElement<ContractPrepaidDataReadResponse> createContractPrepaidDataReadResponse(ContractPrepaidDataReadResponse value) {
        return new JAXBElement<ContractPrepaidDataReadResponse>(_ContractPrepaidDataReadResponse_QNAME, ContractPrepaidDataReadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractPrepaidDataReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractprepaiddataread", name = "contractPrepaidDataReadRequest")
    public JAXBElement<ContractPrepaidDataReadRequest> createContractPrepaidDataReadRequest(ContractPrepaidDataReadRequest value) {
        return new JAXBElement<ContractPrepaidDataReadRequest>(_ContractPrepaidDataReadRequest_QNAME, ContractPrepaidDataReadRequest.class, null, value);
    }

}
