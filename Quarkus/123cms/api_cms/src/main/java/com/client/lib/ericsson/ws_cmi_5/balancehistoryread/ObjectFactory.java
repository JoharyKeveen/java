
package com.client.lib.ericsson.ws_cmi_5.balancehistoryread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ericsson.services.ws_cmi_5.balancehistoryread package. 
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

    private final static QName _BalanceHistoryReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/balancehistoryread", "balanceHistoryReadResponse");
    private final static QName _BalanceHistoryReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/balancehistoryread", "balanceHistoryReadRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ericsson.services.ws_cmi_5.balancehistoryread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link BalanceHistoryReadRequest }
     * 
     */
    public BalanceHistoryReadRequest createBalanceHistoryReadRequest() {
        return new BalanceHistoryReadRequest();
    }

    /**
     * Create an instance of {@link BalanceHistoryReadResponse }
     * 
     */
    public BalanceHistoryReadResponse createBalanceHistoryReadResponse() {
        return new BalanceHistoryReadResponse();
    }

    /**
     * Create an instance of {@link BalancesResponse }
     * 
     */
    public BalancesResponse createBalancesResponse() {
        return new BalancesResponse();
    }

    /**
     * Create an instance of {@link BalancesListpartResponse }
     * 
     */
    public BalancesListpartResponse createBalancesListpartResponse() {
        return new BalancesListpartResponse();
    }

    /**
     * Create an instance of {@link BalanceRecordsResponse }
     * 
     */
    public BalanceRecordsResponse createBalanceRecordsResponse() {
        return new BalanceRecordsResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link BalanceRecordsListpartResponse }
     * 
     */
    public BalanceRecordsListpartResponse createBalanceRecordsListpartResponse() {
        return new BalanceRecordsListpartResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BalanceHistoryReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/balancehistoryread", name = "balanceHistoryReadResponse")
    public JAXBElement<BalanceHistoryReadResponse> createBalanceHistoryReadResponse(BalanceHistoryReadResponse value) {
        return new JAXBElement<BalanceHistoryReadResponse>(_BalanceHistoryReadResponse_QNAME, BalanceHistoryReadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BalanceHistoryReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/balancehistoryread", name = "balanceHistoryReadRequest")
    public JAXBElement<BalanceHistoryReadRequest> createBalanceHistoryReadRequest(BalanceHistoryReadRequest value) {
        return new JAXBElement<BalanceHistoryReadRequest>(_BalanceHistoryReadRequest_QNAME, BalanceHistoryReadRequest.class, null, value);
    }

}
