
package com.client.lib.ericsson.ws_cil_4.financialtransactionwrite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour resultListListpartResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="resultListListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="transactionRefnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="transactionDocumentNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "resultListListpartResponse", propOrder = {

})
public class ResultListListpartResponse {

    protected Long transactionId;
    protected String transactionRefnum;
    protected String transactionDocumentNo;

    /**
     * Obtient la valeur de la propriété transactionId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getTransactionId() {
        return transactionId;
    }

    /**
     * Définit la valeur de la propriété transactionId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setTransactionId(Long value) {
        this.transactionId = value;
    }

    /**
     * Obtient la valeur de la propriété transactionRefnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionRefnum() {
        return transactionRefnum;
    }

    /**
     * Définit la valeur de la propriété transactionRefnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionRefnum(String value) {
        this.transactionRefnum = value;
    }

    /**
     * Obtient la valeur de la propriété transactionDocumentNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionDocumentNo() {
        return transactionDocumentNo;
    }

    /**
     * Définit la valeur de la propriété transactionDocumentNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionDocumentNo(String value) {
        this.transactionDocumentNo = value;
    }

}
