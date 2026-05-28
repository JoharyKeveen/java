
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackageread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackageread package.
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

    private final static QName _ContractSharedAccountPackageReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackageread", "contractSharedAccountPackageReadResponse");
    private final static QName _ContractSharedAccountPackageReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackageread", "contractSharedAccountPackageReadRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackageread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ContractSharedAccountPackageReadResponse }
     * 
     */
    public ContractSharedAccountPackageReadResponse createContractSharedAccountPackageReadResponse() {
        return new ContractSharedAccountPackageReadResponse();
    }

    /**
     * Create an instance of {@link ContractSharedAccountPackageReadRequest }
     * 
     */
    public ContractSharedAccountPackageReadRequest createContractSharedAccountPackageReadRequest() {
        return new ContractSharedAccountPackageReadRequest();
    }

    /**
     * Create an instance of {@link FilterDTO }
     * 
     */
    public FilterDTO createFilterDTO() {
        return new FilterDTO();
    }

    /**
     * Create an instance of {@link ContractSharedAccountsResponse }
     * 
     */
    public ContractSharedAccountsResponse createContractSharedAccountsResponse() {
        return new ContractSharedAccountsResponse();
    }

    /**
     * Create an instance of {@link ContractSharedAccountReadInputDTO }
     * 
     */
    public ContractSharedAccountReadInputDTO createContractSharedAccountReadInputDTO() {
        return new ContractSharedAccountReadInputDTO();
    }

    /**
     * Create an instance of {@link ContractSharedAccountReadOutputDTO }
     * 
     */
    public ContractSharedAccountReadOutputDTO createContractSharedAccountReadOutputDTO() {
        return new ContractSharedAccountReadOutputDTO();
    }

    /**
     * Create an instance of {@link SharedAccountPackageAssignmentDetailDTO }
     * 
     */
    public SharedAccountPackageAssignmentDetailDTO createSharedAccountPackageAssignmentDetailDTO() {
        return new SharedAccountPackageAssignmentDetailDTO();
    }

    /**
     * Create an instance of {@link DetailsResponse }
     * 
     */
    public DetailsResponse createDetailsResponse() {
        return new DetailsResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link ContractSharedAccountReadOutputListDTO }
     * 
     */
    public ContractSharedAccountReadOutputListDTO createContractSharedAccountReadOutputListDTO() {
        return new ContractSharedAccountReadOutputListDTO();
    }

    /**
     * Create an instance of {@link ReferenceDTO }
     * 
     */
    public ReferenceDTO createReferenceDTO() {
        return new ReferenceDTO();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractSharedAccountPackageReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackageread", name = "contractSharedAccountPackageReadResponse")
    public JAXBElement<ContractSharedAccountPackageReadResponse> createContractSharedAccountPackageReadResponse(ContractSharedAccountPackageReadResponse value) {
        return new JAXBElement<ContractSharedAccountPackageReadResponse>(_ContractSharedAccountPackageReadResponse_QNAME, ContractSharedAccountPackageReadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractSharedAccountPackageReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackageread", name = "contractSharedAccountPackageReadRequest")
    public JAXBElement<ContractSharedAccountPackageReadRequest> createContractSharedAccountPackageReadRequest(ContractSharedAccountPackageReadRequest value) {
        return new JAXBElement<ContractSharedAccountPackageReadRequest>(_ContractSharedAccountPackageReadRequest_QNAME, ContractSharedAccountPackageReadRequest.class, null, value);
    }

}
