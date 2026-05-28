
package com.client.lib.ericsson.ws_cmi_5.usagedatarecordsread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ericsson.services.ws_cmi_5.usagedatarecordsread package. 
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

    private final static QName _UsageDataRecordsReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/usagedatarecordsread", "usageDataRecordsReadRequest");
    private final static QName _UsageDataRecordsReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/usagedatarecordsread", "usageDataRecordsReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ericsson.services.ws_cmi_5.usagedatarecordsread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link UsageDataRecordsReadResponse }
     * 
     */
    public UsageDataRecordsReadResponse createUsageDataRecordsReadResponse() {
        return new UsageDataRecordsReadResponse();
    }

    /**
     * Create an instance of {@link UsageDataRecordsReadRequest }
     * 
     */
    public UsageDataRecordsReadRequest createUsageDataRecordsReadRequest() {
        return new UsageDataRecordsReadRequest();
    }

    /**
     * Create an instance of {@link CsDiscountsListResponse }
     * 
     */
    public CsDiscountsListResponse createCsDiscountsListResponse() {
        return new CsDiscountsListResponse();
    }

    /**
     * Create an instance of {@link CsDiscountsListListpartResponse }
     * 
     */
    public CsDiscountsListListpartResponse createCsDiscountsListListpartResponse() {
        return new CsDiscountsListListpartResponse();
    }

    /**
     * Create an instance of {@link CchDiscountsListResponse }
     * 
     */
    public CchDiscountsListResponse createCchDiscountsListResponse() {
        return new CchDiscountsListResponse();
    }

    /**
     * Create an instance of {@link CchDiscountsListListpartResponse }
     * 
     */
    public CchDiscountsListListpartResponse createCchDiscountsListListpartResponse() {
        return new CchDiscountsListListpartResponse();
    }

    /**
     * Create an instance of {@link SaDetailsListListpartResponse }
     * 
     */
    public SaDetailsListListpartResponse createSaDetailsListListpartResponse() {
        return new SaDetailsListListpartResponse();
    }

    /**
     * Create an instance of {@link OutputResponse }
     * 
     */
    public OutputResponse createOutputResponse() {
        return new OutputResponse();
    }

    /**
     * Create an instance of {@link FreeUnitsListListpartResponse }
     * 
     */
    public FreeUnitsListListpartResponse createFreeUnitsListListpartResponse() {
        return new FreeUnitsListListpartResponse();
    }

    /**
     * Create an instance of {@link OutputListpartResponse }
     * 
     */
    public OutputListpartResponse createOutputListpartResponse() {
        return new OutputListpartResponse();
    }

    /**
     * Create an instance of {@link FreeUnitsListResponse }
     * 
     */
    public FreeUnitsListResponse createFreeUnitsListResponse() {
        return new FreeUnitsListResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link SaDetailsListResponse }
     * 
     */
    public SaDetailsListResponse createSaDetailsListResponse() {
        return new SaDetailsListResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UsageDataRecordsReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/usagedatarecordsread", name = "usageDataRecordsReadRequest")
    public JAXBElement<UsageDataRecordsReadRequest> createUsageDataRecordsReadRequest(UsageDataRecordsReadRequest value) {
        return new JAXBElement<UsageDataRecordsReadRequest>(_UsageDataRecordsReadRequest_QNAME, UsageDataRecordsReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UsageDataRecordsReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/usagedatarecordsread", name = "usageDataRecordsReadResponse")
    public JAXBElement<UsageDataRecordsReadResponse> createUsageDataRecordsReadResponse(UsageDataRecordsReadResponse value) {
        return new JAXBElement<UsageDataRecordsReadResponse>(_UsageDataRecordsReadResponse_QNAME, UsageDataRecordsReadResponse.class, null, value);
    }

}
