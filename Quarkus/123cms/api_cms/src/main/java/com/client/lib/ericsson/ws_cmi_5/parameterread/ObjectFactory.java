package com.client.lib.ericsson.ws_cmi_5.parameterread;


import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each
 * Java content interface and Java element interface
 * generated in the com.ericsson.services.ws_cmi_5.parameterread package.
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

    private final static QName _ParameterReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/parameterread", "parameterReadRequest");
    private final static QName _ParameterReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/parameterread", "parameterReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ericsson.services.ws_cmi_5.parameterread
     *
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ParameterReadRequest }
     *
     */
    public ParameterReadRequest createParameterReadRequest() {
        return new ParameterReadRequest();
    }

    /**
     * Create an instance of {@link ParameterReadResponse }
     *
     */
    public ParameterReadResponse createParameterReadResponse() {
        return new ParameterReadResponse();
    }

    /**
     * Create an instance of {@link NumChPrmResponse }
     *
     */
    public NumChPrmResponse createNumChPrmResponse() {
        return new NumChPrmResponse();
    }

    /**
     * Create an instance of {@link NumChPrmListpartResponse }
     *
     */
    public NumChPrmListpartResponse createNumChPrmListpartResponse() {
        return new NumChPrmListpartResponse();
    }

    /**
     * Create an instance of {@link NValuesResponse }
     *
     */
    public NValuesResponse createNValuesResponse() {
        return new NValuesResponse();
    }

    /**
     * Create an instance of {@link NumActionResponse }
     *
     */
    public NumActionResponse createNumActionResponse() {
        return new NumActionResponse();
    }

    /**
     * Create an instance of {@link NValuesListpartResponse }
     *
     */
    public NValuesListpartResponse createNValuesListpartResponse() {
        return new NValuesListpartResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     *
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ParameterReadRequest }{@code >}}
     *
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/parameterread", name = "parameterReadRequest")
    public JAXBElement<ParameterReadRequest> createParameterReadRequest(ParameterReadRequest value) {
        return new JAXBElement<ParameterReadRequest>(_ParameterReadRequest_QNAME, ParameterReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ParameterReadResponse }{@code >}}
     *
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/parameterread", name = "parameterReadResponse")
    public JAXBElement<ParameterReadResponse> createParameterReadResponse(ParameterReadResponse value) {
        return new JAXBElement<ParameterReadResponse>(_ParameterReadResponse_QNAME, ParameterReadResponse.class, null, value);
    }

}
