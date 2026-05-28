
package com.client.lib.ericsson.ws_cil_5.financialdocumentread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.client.lib.lhsws.money.Money;


/**
 * <p>Classe Java pour taxItemsListpartResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="taxItemsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="taxSeqno" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="taxcatId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="taxrate" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="taxGlaccount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="taxAmountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="taxAmountCurrentDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "taxItemsListpartResponse", propOrder = {

})
@XmlRootElement(name = "taxItemsListpartResponse")
public class TaxItemsListpartResponse {

    protected Long taxSeqno;
    protected Long taxcatId;
    protected Double taxrate;
    protected String taxGlaccount;
    protected Money taxAmountDoc;
    protected Money taxAmountCurrentDoc;

    /**
     * Obtient la valeur de la propriété taxSeqno.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getTaxSeqno() {
        return taxSeqno;
    }

    /**
     * Définit la valeur de la propriété taxSeqno.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setTaxSeqno(Long value) {
        this.taxSeqno = value;
    }

    /**
     * Obtient la valeur de la propriété taxcatId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getTaxcatId() {
        return taxcatId;
    }

    /**
     * Définit la valeur de la propriété taxcatId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setTaxcatId(Long value) {
        this.taxcatId = value;
    }

    /**
     * Obtient la valeur de la propriété taxrate.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getTaxrate() {
        return taxrate;
    }

    /**
     * Définit la valeur de la propriété taxrate.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setTaxrate(Double value) {
        this.taxrate = value;
    }

    /**
     * Obtient la valeur de la propriété taxGlaccount.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTaxGlaccount() {
        return taxGlaccount;
    }

    /**
     * Définit la valeur de la propriété taxGlaccount.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTaxGlaccount(String value) {
        this.taxGlaccount = value;
    }

    /**
     * Obtient la valeur de la propriété taxAmountDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getTaxAmountDoc() {
        return taxAmountDoc;
    }

    /**
     * Définit la valeur de la propriété taxAmountDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setTaxAmountDoc(Money value) {
        this.taxAmountDoc = value;
    }

    /**
     * Obtient la valeur de la propriété taxAmountCurrentDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getTaxAmountCurrentDoc() {
        return taxAmountCurrentDoc;
    }

    /**
     * Définit la valeur de la propriété taxAmountCurrentDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setTaxAmountCurrentDoc(Money value) {
        this.taxAmountCurrentDoc = value;
    }

}
