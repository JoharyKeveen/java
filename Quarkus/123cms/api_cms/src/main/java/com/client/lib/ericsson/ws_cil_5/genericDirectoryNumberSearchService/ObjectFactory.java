
package com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService;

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
 * generated in the com.dat.ioa package. 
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

    private final static QName _GenericDirectoryNumberSearchResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/genericdirectorynumbersearch", "genericDirectoryNumberSearchResponse");
    private final static QName _GenericDirectoryNumberSearchRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/genericdirectorynumbersearch", "genericDirectoryNumberSearchRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.dat.ioa
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Money }
     * 
     */
    public Money createMoney() {
        return new Money();
    }

    /**
     * Create an instance of {@link GenericDirectoryNumberSearchRequest }
     * 
     */
    public GenericDirectoryNumberSearchRequest createGenericDirectoryNumberSearchRequest() {
        return new GenericDirectoryNumberSearchRequest();
    }

    /**
     * Create an instance of {@link GenericDirectoryNumberSearchResponse }
     * 
     */
    public GenericDirectoryNumberSearchResponse createGenericDirectoryNumberSearchResponse() {
        return new GenericDirectoryNumberSearchResponse();
    }

    /**
     * Create an instance of {@link BlocksResponse }
     * 
     */
    public BlocksResponse createBlocksResponse() {
        return new BlocksResponse();
    }

    /**
     * Create an instance of {@link ParameterValuesRequest }
     * 
     */
    public ParameterValuesRequest createParameterValuesRequest() {
        return new ParameterValuesRequest();
    }

    /**
     * Create an instance of {@link DirectorynumbersListpartResponse }
     * 
     */
    public DirectorynumbersListpartResponse createDirectorynumbersListpartResponse() {
        return new DirectorynumbersListpartResponse();
    }

    /**
     * Create an instance of {@link ParameterValuesListpartRequest }
     * 
     */
    public ParameterValuesListpartRequest createParameterValuesListpartRequest() {
        return new ParameterValuesListpartRequest();
    }

    /**
     * Create an instance of {@link DntypesRequest }
     * 
     */
    public DntypesRequest createDntypesRequest() {
        return new DntypesRequest();
    }

    /**
     * Create an instance of {@link DirectorynumbersResponse }
     * 
     */
    public DirectorynumbersResponse createDirectorynumbersResponse() {
        return new DirectorynumbersResponse();
    }

    /**
     * Create an instance of {@link StatusesRequest }
     * 
     */
    public StatusesRequest createStatusesRequest() {
        return new StatusesRequest();
    }

    /**
     * Create an instance of {@link BlocksListpartResponse }
     * 
     */
    public BlocksListpartResponse createBlocksListpartResponse() {
        return new BlocksListpartResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link Svlany }
     * 
     */
    public Svlany createSvlany() {
        return new Svlany();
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
     * Create an instance of {@link JAXBElement }{@code <}{@link GenericDirectoryNumberSearchResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/genericdirectorynumbersearch", name = "genericDirectoryNumberSearchResponse")
    public JAXBElement<GenericDirectoryNumberSearchResponse> createGenericDirectoryNumberSearchResponse(GenericDirectoryNumberSearchResponse value) {
        return new JAXBElement<GenericDirectoryNumberSearchResponse>(_GenericDirectoryNumberSearchResponse_QNAME, GenericDirectoryNumberSearchResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GenericDirectoryNumberSearchRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/genericdirectorynumbersearch", name = "genericDirectoryNumberSearchRequest")
    public JAXBElement<GenericDirectoryNumberSearchRequest> createGenericDirectoryNumberSearchRequest(GenericDirectoryNumberSearchRequest value) {
        return new JAXBElement<GenericDirectoryNumberSearchRequest>(_GenericDirectoryNumberSearchRequest_QNAME, GenericDirectoryNumberSearchRequest.class, null, value);
    }

}
