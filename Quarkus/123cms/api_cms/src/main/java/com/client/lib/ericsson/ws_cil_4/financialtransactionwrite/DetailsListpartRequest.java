
package com.client.lib.ericsson.ws_cil_4.financialtransactionwrite;

import com.client.lib.lhsws.money.Money;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour detailsListpartRequest complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="detailsListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="documentId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="paymentTransactionId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="creditDebit" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="assTransactionId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="assAmountCashPay" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="assAmountDiscountPay" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "detailsListpartRequest", propOrder = {

})
public class DetailsListpartRequest {

    protected long documentId;
    protected Long paymentTransactionId;
    @XmlElement(required = true)
    protected String creditDebit;
    protected Long assTransactionId;
    protected Money assAmountCashPay;
    protected Money assAmountDiscountPay;

    /**
     * Obtient la valeur de la propriété documentId.
     * 
     */
    public long getDocumentId() {
        return documentId;
    }

    /**
     * Définit la valeur de la propriété documentId.
     * 
     */
    public void setDocumentId(long value) {
        this.documentId = value;
    }

    /**
     * Obtient la valeur de la propriété paymentTransactionId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPaymentTransactionId() {
        return paymentTransactionId;
    }

    /**
     * Définit la valeur de la propriété paymentTransactionId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPaymentTransactionId(Long value) {
        this.paymentTransactionId = value;
    }

    /**
     * Obtient la valeur de la propriété creditDebit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreditDebit() {
        return creditDebit;
    }

    /**
     * Définit la valeur de la propriété creditDebit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreditDebit(String value) {
        this.creditDebit = value;
    }

    /**
     * Obtient la valeur de la propriété assTransactionId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAssTransactionId() {
        return assTransactionId;
    }

    /**
     * Définit la valeur de la propriété assTransactionId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAssTransactionId(Long value) {
        this.assTransactionId = value;
    }

    /**
     * Obtient la valeur de la propriété assAmountCashPay.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAssAmountCashPay() {
        return assAmountCashPay;
    }

    /**
     * Définit la valeur de la propriété assAmountCashPay.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAssAmountCashPay(Money value) {
        this.assAmountCashPay = value;
    }

    /**
     * Obtient la valeur de la propriété assAmountDiscountPay.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAssAmountDiscountPay() {
        return assAmountDiscountPay;
    }

    /**
     * Définit la valeur de la propriété assAmountDiscountPay.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAssAmountDiscountPay(Money value) {
        this.assAmountDiscountPay = value;
    }

}
