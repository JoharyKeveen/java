
package com.client.lib.ericsson.ws_cil_5.serviceparametersread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.serviceparametersread package.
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

    private final static QName _ServiceParametersReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/serviceparametersread", "serviceParametersReadRequest");
    private final static QName _ServiceParametersReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/serviceparametersread", "serviceParametersReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.serviceparametersread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ServiceParametersReadRequest }
     * 
     */
    public ServiceParametersReadRequest createServiceParametersReadRequest() {
        return new ServiceParametersReadRequest();
    }

    /**
     * Create an instance of {@link ServiceParametersReadResponse }
     * 
     */
    public ServiceParametersReadResponse createServiceParametersReadResponse() {
        return new ServiceParametersReadResponse();
    }

    /**
     * Create an instance of {@link NumServResponse }
     * 
     */
    public NumServResponse createNumServResponse() {
        return new NumServResponse();
    }

    /**
     * Create an instance of {@link NumChPrmResponse }
     * 
     */
    public NumChPrmResponse createNumChPrmResponse() {
        return new NumChPrmResponse();
    }

    /**
     * Create an instance of {@link NumServListpartResponse }
     * 
     */
    public NumServListpartResponse createNumServListpartResponse() {
        return new NumServListpartResponse();
    }

    /**
     * Create an instance of {@link NumChPrmListpartResponse }
     * 
     */
    public NumChPrmListpartResponse createNumChPrmListpartResponse() {
        return new NumChPrmListpartResponse();
    }

    /**
     * Create an instance of {@link NumParamResponse }
     * 
     */
    public NumParamResponse createNumParamResponse() {
        return new NumParamResponse();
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
     * Create an instance of {@link NumParamListpartResponse }
     * 
     */
    public NumParamListpartResponse createNumParamListpartResponse() {
        return new NumParamListpartResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ServiceParametersReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/serviceparametersread", name = "serviceParametersReadRequest")
    public JAXBElement<ServiceParametersReadRequest> createServiceParametersReadRequest(ServiceParametersReadRequest value) {
        return new JAXBElement<ServiceParametersReadRequest>(_ServiceParametersReadRequest_QNAME, ServiceParametersReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ServiceParametersReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/serviceparametersread", name = "serviceParametersReadResponse")
    public JAXBElement<ServiceParametersReadResponse> createServiceParametersReadResponse(ServiceParametersReadResponse value) {
        return new JAXBElement<ServiceParametersReadResponse>(_ServiceParametersReadResponse_QNAME, ServiceParametersReadResponse.class, null, value);
    }

}
