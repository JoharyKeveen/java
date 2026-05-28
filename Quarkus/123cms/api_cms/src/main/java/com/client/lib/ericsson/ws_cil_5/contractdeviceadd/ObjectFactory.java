
package com.client.lib.ericsson.ws_cil_5.contractdeviceadd;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.contractdeviceadd package.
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

    private final static QName _ContractDeviceAddResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractdeviceadd", "contractDeviceAddResponse");
    private final static QName _ContractDeviceAddRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractdeviceadd", "contractDeviceAddRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.contractdeviceadd
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ContractDeviceAddResponse }
     * 
     */
    public ContractDeviceAddResponse createContractDeviceAddResponse() {
        return new ContractDeviceAddResponse();
    }

    /**
     * Create an instance of {@link ContractDeviceAddRequest }
     * 
     */
    public ContractDeviceAddRequest createContractDeviceAddRequest() {
        return new ContractDeviceAddRequest();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractDeviceAddResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractdeviceadd", name = "contractDeviceAddResponse")
    public JAXBElement<ContractDeviceAddResponse> createContractDeviceAddResponse(ContractDeviceAddResponse value) {
        return new JAXBElement<ContractDeviceAddResponse>(_ContractDeviceAddResponse_QNAME, ContractDeviceAddResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractDeviceAddRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractdeviceadd", name = "contractDeviceAddRequest")
    public JAXBElement<ContractDeviceAddRequest> createContractDeviceAddRequest(ContractDeviceAddRequest value) {
        return new JAXBElement<ContractDeviceAddRequest>(_ContractDeviceAddRequest_QNAME, ContractDeviceAddRequest.class, null, value);
    }

}
