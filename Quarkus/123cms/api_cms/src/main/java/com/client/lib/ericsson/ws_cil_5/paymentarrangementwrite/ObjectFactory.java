
package com.client.lib.ericsson.ws_cil_5.paymentarrangementwrite;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.paymentarrangementwrite package.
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

    private final static QName _PaymentarrangementwriteRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/paymentarrangementwrite", "PaymentarrangementwriteRequest");
    private final static QName _PaymentarrangementwriteResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/paymentarrangementwrite", "PaymentarrangementwriteResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.financialdocumentdetailread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link PaymentArrangementWriteRequest }
     * 
     */
    public PaymentArrangementWriteRequest createPaymentarrangementwriteRequest() {
        return new PaymentArrangementWriteRequest();
    }

    /**
     * Create an instance of {@link PaymentArrangementWriteResponse }
     * 
     */
    public PaymentArrangementWriteResponse createPaymentarrangementwriteResponse() {
        return new PaymentArrangementWriteResponse();
    }


    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/paymentarrangementwrite", name = "financialDocumentDetailReadRequest")
    public JAXBElement<PaymentArrangementWriteRequest> createPaymentArrangementWriteRequest(PaymentArrangementWriteRequest value) {
        return new JAXBElement<PaymentArrangementWriteRequest>(_PaymentarrangementwriteRequest_QNAME, PaymentArrangementWriteRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PaymentArrangementWriteResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/paymentarrangementwrite", name = "financialDocumentDetailReadResponse")
    public JAXBElement<PaymentArrangementWriteResponse> createPaymentArrangementWriteResponse(PaymentArrangementWriteResponse value) {
        return new JAXBElement<PaymentArrangementWriteResponse>(_PaymentarrangementwriteResponse_QNAME, PaymentArrangementWriteResponse.class, null, value);
    }

}
