
package com.client.lib.ericsson.ws_cil_5.contractserviceparametersread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.contractserviceparametersread package.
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

    private final static QName _ContractServiceParametersReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractserviceparametersread", "contractServiceParametersReadRequest");
    private final static QName _ContractServiceParametersReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractserviceparametersread", "contractServiceParametersReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.contractserviceparametersread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ContractServiceParametersReadRequest }
     * 
     */
    public ContractServiceParametersReadRequest createContractServiceParametersReadRequest() {
        return new ContractServiceParametersReadRequest();
    }

    /**
     * Create an instance of {@link ContractServiceParametersReadResponse }
     * 
     */
    public ContractServiceParametersReadResponse createContractServiceParametersReadResponse() {
        return new ContractServiceParametersReadResponse();
    }

    /**
     * Create an instance of {@link MultValuesListpartResponse }
     * 
     */
    public MultValuesListpartResponse createMultValuesListpartResponse() {
        return new MultValuesListpartResponse();
    }

    /**
     * Create an instance of {@link IntServicesListpartResponse }
     * 
     */
    public IntServicesListpartResponse createIntServicesListpartResponse() {
        return new IntServicesListpartResponse();
    }

    /**
     * Create an instance of {@link NumParamsListpartResponse }
     * 
     */
    public NumParamsListpartResponse createNumParamsListpartResponse() {
        return new NumParamsListpartResponse();
    }

    /**
     * Create an instance of {@link IntServicesResponse }
     * 
     */
    public IntServicesResponse createIntServicesResponse() {
        return new IntServicesResponse();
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
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractServiceParametersReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractserviceparametersread", name = "contractServiceParametersReadRequest")
    public JAXBElement<ContractServiceParametersReadRequest> createContractServiceParametersReadRequest(ContractServiceParametersReadRequest value) {
        return new JAXBElement<ContractServiceParametersReadRequest>(_ContractServiceParametersReadRequest_QNAME, ContractServiceParametersReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractServiceParametersReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractserviceparametersread", name = "contractServiceParametersReadResponse")
    public JAXBElement<ContractServiceParametersReadResponse> createContractServiceParametersReadResponse(ContractServiceParametersReadResponse value) {
        return new JAXBElement<ContractServiceParametersReadResponse>(_ContractServiceParametersReadResponse_QNAME, ContractServiceParametersReadResponse.class, null, value);
    }

}
