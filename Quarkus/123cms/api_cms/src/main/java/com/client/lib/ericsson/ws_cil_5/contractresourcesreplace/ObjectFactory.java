
package com.client.lib.ericsson.ws_cil_5.contractresourcesreplace;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.contractresourcesreplace package.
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

    private final static QName _ContractResourcesReplaceResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractresourcesreplace", "contractResourcesReplaceResponse");
    private final static QName _ContractResourcesReplaceRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractresourcesreplace", "contractResourcesReplaceRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.contractresourcesreplace
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ContractResourcesReplaceResponse }
     * 
     */
    public ContractResourcesReplaceResponse createContractResourcesReplaceResponse() {
        return new ContractResourcesReplaceResponse();
    }

    /**
     * Create an instance of {@link ContractResourcesReplaceRequest }
     * 
     */
    public ContractResourcesReplaceRequest createContractResourcesReplaceRequest() {
        return new ContractResourcesReplaceRequest();
    }

    /**
     * Create an instance of {@link PortsListpartResponse }
     * 
     */
    public PortsListpartResponse createPortsListpartResponse() {
        return new PortsListpartResponse();
    }

    /**
     * Create an instance of {@link DirectoryNumbersResponse }
     * 
     */
    public DirectoryNumbersResponse createDirectoryNumbersResponse() {
        return new DirectoryNumbersResponse();
    }

    /**
     * Create an instance of {@link PortsResponse }
     * 
     */
    public PortsResponse createPortsResponse() {
        return new PortsResponse();
    }

    /**
     * Create an instance of {@link DirectoryNumbersRequest }
     * 
     */
    public DirectoryNumbersRequest createDirectoryNumbersRequest() {
        return new DirectoryNumbersRequest();
    }

    /**
     * Create an instance of {@link DirectoryNumbersListpartResponse }
     * 
     */
    public DirectoryNumbersListpartResponse createDirectoryNumbersListpartResponse() {
        return new DirectoryNumbersListpartResponse();
    }

    /**
     * Create an instance of {@link DirectoryNumbersListpartRequest }
     * 
     */
    public DirectoryNumbersListpartRequest createDirectoryNumbersListpartRequest() {
        return new DirectoryNumbersListpartRequest();
    }

    /**
     * Create an instance of {@link PortsListpartRequest }
     * 
     */
    public PortsListpartRequest createPortsListpartRequest() {
        return new PortsListpartRequest();
    }

    /**
     * Create an instance of {@link PortsRequest }
     * 
     */
    public PortsRequest createPortsRequest() {
        return new PortsRequest();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractResourcesReplaceResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractresourcesreplace", name = "contractResourcesReplaceResponse")
    public JAXBElement<ContractResourcesReplaceResponse> createContractResourcesReplaceResponse(ContractResourcesReplaceResponse value) {
        return new JAXBElement<ContractResourcesReplaceResponse>(_ContractResourcesReplaceResponse_QNAME, ContractResourcesReplaceResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractResourcesReplaceRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractresourcesreplace", name = "contractResourcesReplaceRequest")
    public JAXBElement<ContractResourcesReplaceRequest> createContractResourcesReplaceRequest(ContractResourcesReplaceRequest value) {
        return new JAXBElement<ContractResourcesReplaceRequest>(_ContractResourcesReplaceRequest_QNAME, ContractResourcesReplaceRequest.class, null, value);
    }

}
