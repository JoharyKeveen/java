
package com.client.lib.ericsson.ws_cil_5.contractbundleread;


import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesRequest;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.yti.afa package. 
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

    private final static QName _ContractBundleReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractbundleread", "contractBundleReadResponse");
    private final static QName _ContractBundleReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractbundleread", "contractBundleReadRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.yti.afa
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ValuesListpartRequest }
     * 
     */
    public ValuesListpartRequest createValuesListpartRequest() {
        return new ValuesListpartRequest();
    }

    /**
     * Create an instance of {@link ValuesRequest }
     * 
     */
    public ValuesRequest createValuesRequest() {
        return new ValuesRequest();
    }

    /**
     * Create an instance of {@link SessionChangeRequest }
     * 
     */
    public SessionChangeRequest createSessionChangeRequest() {
        return new SessionChangeRequest();
    }

    /**
     * Create an instance of {@link ContractBundleReadRequest }
     * 
     */
    public ContractBundleReadRequest createContractBundleReadRequest() {
        return new ContractBundleReadRequest();
    }

    /**
     * Create an instance of {@link ContractBundleReadResponse }
     * 
     */
    public ContractBundleReadResponse createContractBundleReadResponse() {
        return new ContractBundleReadResponse();
    }

    /**
     * Create an instance of {@link ContractbundleListpartResponse }
     * 
     */
    public ContractbundleListpartResponse createContractbundleListpartResponse() {
        return new ContractbundleListpartResponse();
    }

    /**
     * Create an instance of {@link ContractbundleResponse }
     * 
     */
    public ContractbundleResponse createContractbundleResponse() {
        return new ContractbundleResponse();
    }

    /**
     * Create an instance of {@link ContractbundleinstancesResponse }
     * 
     */
    public ContractbundleinstancesResponse createContractbundleinstancesResponse() {
        return new ContractbundleinstancesResponse();
    }

    /**
     * Create an instance of {@link ContractbundleinstancesListpartResponse }
     * 
     */
    public ContractbundleinstancesListpartResponse createContractbundleinstancesListpartResponse() {
        return new ContractbundleinstancesListpartResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link Money }
     * 
     */
    public Money createMoney() {
        return new Money();
    }

    /**
     * Create an instance of {@link Svlany }
     * 
     */
    public Svlany createSvlany() {
        return new Svlany();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractBundleReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractbundleread", name = "contractBundleReadResponse")
    public JAXBElement<ContractBundleReadResponse> createContractBundleReadResponse(ContractBundleReadResponse value) {
        return new JAXBElement<ContractBundleReadResponse>(_ContractBundleReadResponse_QNAME, ContractBundleReadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractBundleReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractbundleread", name = "contractBundleReadRequest")
    public JAXBElement<ContractBundleReadRequest> createContractBundleReadRequest(ContractBundleReadRequest value) {
        return new JAXBElement<ContractBundleReadRequest>(_ContractBundleReadRequest_QNAME, ContractBundleReadRequest.class, null, value);
    }

}
