
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountparticipantssearch;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.contractsharedaccountparticipantssearch package.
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

    private final static QName _ContractSharedAccountParticipantsSearchRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractsharedaccountparticipantssearch", "contractSharedAccountParticipantsSearchRequest");
    private final static QName _ContractSharedAccountParticipantsSearchResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractsharedaccountparticipantssearch", "contractSharedAccountParticipantsSearchResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.contractsharedaccountparticipantssearch
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ContractSharedAccountParticipantsSearchRequest }
     * 
     */
    public ContractSharedAccountParticipantsSearchRequest createContractSharedAccountParticipantsSearchRequest() {
        return new ContractSharedAccountParticipantsSearchRequest();
    }

    /**
     * Create an instance of {@link ContractSharedAccountParticipantsSearchResponse }
     * 
     */
    public ContractSharedAccountParticipantsSearchResponse createContractSharedAccountParticipantsSearchResponse() {
        return new ContractSharedAccountParticipantsSearchResponse();
    }

    /**
     * Create an instance of {@link SharedAccountParticipantDTO }
     * 
     */
    public SharedAccountParticipantDTO createSharedAccountParticipantDTO() {
        return new SharedAccountParticipantDTO();
    }

    /**
     * Create an instance of {@link ContractSharedAccountParticipantsSearchInputDTO }
     * 
     */
    public ContractSharedAccountParticipantsSearchInputDTO createContractSharedAccountParticipantsSearchInputDTO() {
        return new ContractSharedAccountParticipantsSearchInputDTO();
    }

    /**
     * Create an instance of {@link ContractSharedAccountParticipantsResponse }
     * 
     */
    public ContractSharedAccountParticipantsResponse createContractSharedAccountParticipantsResponse() {
        return new ContractSharedAccountParticipantsResponse();
    }

    /**
     * Create an instance of {@link SearchResultListDTO }
     * 
     */
    public SearchResultListDTO createSearchResultListDTO() {
        return new SearchResultListDTO();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractSharedAccountParticipantsSearchRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractsharedaccountparticipantssearch", name = "contractSharedAccountParticipantsSearchRequest")
    public JAXBElement<ContractSharedAccountParticipantsSearchRequest> createContractSharedAccountParticipantsSearchRequest(ContractSharedAccountParticipantsSearchRequest value) {
        return new JAXBElement<ContractSharedAccountParticipantsSearchRequest>(_ContractSharedAccountParticipantsSearchRequest_QNAME, ContractSharedAccountParticipantsSearchRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractSharedAccountParticipantsSearchResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractsharedaccountparticipantssearch", name = "contractSharedAccountParticipantsSearchResponse")
    public JAXBElement<ContractSharedAccountParticipantsSearchResponse> createContractSharedAccountParticipantsSearchResponse(ContractSharedAccountParticipantsSearchResponse value) {
        return new JAXBElement<ContractSharedAccountParticipantsSearchResponse>(_ContractSharedAccountParticipantsSearchResponse_QNAME, ContractSharedAccountParticipantsSearchResponse.class, null, value);
    }

}
