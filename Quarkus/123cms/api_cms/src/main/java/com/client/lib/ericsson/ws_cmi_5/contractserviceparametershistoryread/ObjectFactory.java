
package com.client.lib.ericsson.ws_cmi_5.contractserviceparametershistoryread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ericsson.services.ws_cmi_5.contractserviceparametershistoryread package. 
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

    private final static QName _ContractServiceParametersHistoryReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractserviceparametershistoryread", "contractServiceParametersHistoryReadRequest");
    private final static QName _ContractServiceParametersHistoryReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractserviceparametershistoryread", "contractServiceParametersHistoryReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ericsson.services.ws_cmi_5.contractserviceparametershistoryread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ContractServiceParametersHistoryReadResponse }
     * 
     */
    public ContractServiceParametersHistoryReadResponse createContractServiceParametersHistoryReadResponse() {
        return new ContractServiceParametersHistoryReadResponse();
    }

    /**
     * Create an instance of {@link ContractServiceParametersHistoryReadRequest }
     * 
     */
    public ContractServiceParametersHistoryReadRequest createContractServiceParametersHistoryReadRequest() {
        return new ContractServiceParametersHistoryReadRequest();
    }

    /**
     * Create an instance of {@link MultValuesListpartResponse }
     * 
     */
    public MultValuesListpartResponse createMultValuesListpartResponse() {
        return new MultValuesListpartResponse();
    }

    /**
     * Create an instance of {@link NumParamsResponse }
     * 
     */
    public NumParamsResponse createNumParamsResponse() {
        return new NumParamsResponse();
    }

    /**
     * Create an instance of {@link MultValuesResponse }
     * 
     */
    public MultValuesResponse createMultValuesResponse() {
        return new MultValuesResponse();
    }

    /**
     * Create an instance of {@link NumParamsListpartResponse }
     * 
     */
    public NumParamsListpartResponse createNumParamsListpartResponse() {
        return new NumParamsListpartResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractServiceParametersHistoryReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractserviceparametershistoryread", name = "contractServiceParametersHistoryReadRequest")
    public JAXBElement<ContractServiceParametersHistoryReadRequest> createContractServiceParametersHistoryReadRequest(ContractServiceParametersHistoryReadRequest value) {
        return new JAXBElement<ContractServiceParametersHistoryReadRequest>(_ContractServiceParametersHistoryReadRequest_QNAME, ContractServiceParametersHistoryReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractServiceParametersHistoryReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractserviceparametershistoryread", name = "contractServiceParametersHistoryReadResponse")
    public JAXBElement<ContractServiceParametersHistoryReadResponse> createContractServiceParametersHistoryReadResponse(ContractServiceParametersHistoryReadResponse value) {
        return new JAXBElement<ContractServiceParametersHistoryReadResponse>(_ContractServiceParametersHistoryReadResponse_QNAME, ContractServiceParametersHistoryReadResponse.class, null, value);
    }

}
