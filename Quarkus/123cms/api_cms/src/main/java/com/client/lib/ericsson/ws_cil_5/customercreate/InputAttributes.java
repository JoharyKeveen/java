package com.client.lib.ericsson.ws_cil_5.customercreate;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>Classe Java pour inputAttributes complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="inputAttributes">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="customerNew" type="{http://www.w3.org/2001/XMLSchema}customerNew" minOccurs="0"/>
 *         &lt;element name="paymentArrangementWrite" type="{http://www.w3.org/2001/XMLSchema}paymentArrangementWrite" minOccurs="0"/>
 *         &lt;element name="addresses" type="{http://www.w3.org/2001/XMLSchema}addresses" minOccurs="0"/>
 *         &lt;element name="customerWrite" type="{http://www.w3.org/2001/XMLSchema}customerWrite" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "inputAttributes", propOrder = {

})
public class InputAttributes {
    protected CustomerNew customerNew;
    protected PaymentArrangementWrite paymentArrangementWrite;
    protected Addresses addresses;
    protected CustomerWrite customerWrite;

    public CustomerNew getCustomerNew() {
        return customerNew;
    }

    public void setCustomerNew(CustomerNew customerNew) {
        this.customerNew = customerNew;
    }

    public PaymentArrangementWrite getPaymentArrangementWrite() {
        return paymentArrangementWrite;
    }

    public void setPaymentArrangementWrite(PaymentArrangementWrite paymentArrangementWrite) {
        this.paymentArrangementWrite = paymentArrangementWrite;
    }

    public Addresses getAddresses() {
        return addresses;
    }

    public void setAddresses(Addresses addresses) {
        this.addresses = addresses;
    }

    public CustomerWrite getCustomerWrite() {
        return customerWrite;
    }

    public void setCustomerWrite(CustomerWrite customerWrite) {
        this.customerWrite = customerWrite;
    }
}
