
package com.client.lib.ericsson.ws_cil_4.financialtransactionwrite;


import com.client.lib.lhsws.money.Money;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour transItemsListpartRequest complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="transItemsListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="documentId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="seqno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="amountCreditPay" type="{http://lhsgroup.com/lhsws/money}money"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "transItemsListpartRequest", propOrder = {

})
public class TransItemsListpartRequest {

    protected long documentId;
    protected long seqno;
    @XmlElement(required = true)
    protected Money amountCreditPay;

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
     * Obtient la valeur de la propriété seqno.
     * 
     */
    public long getSeqno() {
        return seqno;
    }

    /**
     * Définit la valeur de la propriété seqno.
     * 
     */
    public void setSeqno(long value) {
        this.seqno = value;
    }

    /**
     * Obtient la valeur de la propriété amountCreditPay.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountCreditPay() {
        return amountCreditPay;
    }

    /**
     * Définit la valeur de la propriété amountCreditPay.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountCreditPay(Money value) {
        this.amountCreditPay = value;
    }

}
