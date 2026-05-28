
package com.client.lib.ericsson.ws_cil_5.financialdocumentread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.client.lib.lhsws.money.Money;



/**
 * <p>Classe Java pour docItemsListpartResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="docItemsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="seqno" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="profileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="costId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="costIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="glAccountDisc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="glAccountRevenue" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="glAccountMincom" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="amountRevenueDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountDiscountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountMincomDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountCurrentDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountRevenueGrossDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountDiscountGrossDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountMincomGrossDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountGrossDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountCurrentGrossDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="orderNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="taxcatId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="taxAmountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "docItemsListpartResponse", propOrder = {

})
@XmlRootElement(name = "docItemsListpartResponse")
public class DocItemsListpartResponse {

    protected Long seqno;
    protected String name;
    protected Long sncode;
    protected String sncodePub;
    protected Long profileId;
    protected Long costId;
    protected String costIdPub;
    protected String glAccountDisc;
    protected String glAccountRevenue;
    protected String glAccountMincom;
    protected Money amountRevenueDoc;
    protected Money amountDiscountDoc;
    protected Money amountMincomDoc;
    protected Money amountDoc;
    protected Money amountCurrentDoc;
    protected Money amountRevenueGrossDoc;
    protected Money amountDiscountGrossDoc;
    protected Money amountMincomGrossDoc;
    protected Money amountGrossDoc;
    protected Money amountCurrentGrossDoc;
    protected String orderNumber;
    protected Long taxcatId;
    protected Money taxAmountDoc;

    /**
     * Obtient la valeur de la propriété seqno.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSeqno() {
        return seqno;
    }

    /**
     * Définit la valeur de la propriété seqno.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSeqno(Long value) {
        this.seqno = value;
    }

    /**
     * Obtient la valeur de la propriété name.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getName() {
        return name;
    }

    /**
     * Définit la valeur de la propriété name.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setName(String value) {
        this.name = value;
    }

    /**
     * Obtient la valeur de la propriété sncode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSncode() {
        return sncode;
    }

    /**
     * Définit la valeur de la propriété sncode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSncode(Long value) {
        this.sncode = value;
    }

    /**
     * Obtient la valeur de la propriété sncodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSncodePub() {
        return sncodePub;
    }

    /**
     * Définit la valeur de la propriété sncodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSncodePub(String value) {
        this.sncodePub = value;
    }

    /**
     * Obtient la valeur de la propriété profileId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getProfileId() {
        return profileId;
    }

    /**
     * Définit la valeur de la propriété profileId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setProfileId(Long value) {
        this.profileId = value;
    }

    /**
     * Obtient la valeur de la propriété costId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCostId() {
        return costId;
    }

    /**
     * Définit la valeur de la propriété costId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCostId(Long value) {
        this.costId = value;
    }

    /**
     * Obtient la valeur de la propriété costIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCostIdPub() {
        return costIdPub;
    }

    /**
     * Définit la valeur de la propriété costIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCostIdPub(String value) {
        this.costIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété glAccountDisc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGlAccountDisc() {
        return glAccountDisc;
    }

    /**
     * Définit la valeur de la propriété glAccountDisc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGlAccountDisc(String value) {
        this.glAccountDisc = value;
    }

    /**
     * Obtient la valeur de la propriété glAccountRevenue.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGlAccountRevenue() {
        return glAccountRevenue;
    }

    /**
     * Définit la valeur de la propriété glAccountRevenue.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGlAccountRevenue(String value) {
        this.glAccountRevenue = value;
    }

    /**
     * Obtient la valeur de la propriété glAccountMincom.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGlAccountMincom() {
        return glAccountMincom;
    }

    /**
     * Définit la valeur de la propriété glAccountMincom.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGlAccountMincom(String value) {
        this.glAccountMincom = value;
    }

    /**
     * Obtient la valeur de la propriété amountRevenueDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountRevenueDoc() {
        return amountRevenueDoc;
    }

    /**
     * Définit la valeur de la propriété amountRevenueDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountRevenueDoc(Money value) {
        this.amountRevenueDoc = value;
    }

    /**
     * Obtient la valeur de la propriété amountDiscountDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountDiscountDoc() {
        return amountDiscountDoc;
    }

    /**
     * Définit la valeur de la propriété amountDiscountDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountDiscountDoc(Money value) {
        this.amountDiscountDoc = value;
    }

    /**
     * Obtient la valeur de la propriété amountMincomDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountMincomDoc() {
        return amountMincomDoc;
    }

    /**
     * Définit la valeur de la propriété amountMincomDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountMincomDoc(Money value) {
        this.amountMincomDoc = value;
    }

    /**
     * Obtient la valeur de la propriété amountDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountDoc() {
        return amountDoc;
    }

    /**
     * Définit la valeur de la propriété amountDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountDoc(Money value) {
        this.amountDoc = value;
    }

    /**
     * Obtient la valeur de la propriété amountCurrentDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountCurrentDoc() {
        return amountCurrentDoc;
    }

    /**
     * Définit la valeur de la propriété amountCurrentDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountCurrentDoc(Money value) {
        this.amountCurrentDoc = value;
    }

    /**
     * Obtient la valeur de la propriété amountRevenueGrossDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountRevenueGrossDoc() {
        return amountRevenueGrossDoc;
    }

    /**
     * Définit la valeur de la propriété amountRevenueGrossDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountRevenueGrossDoc(Money value) {
        this.amountRevenueGrossDoc = value;
    }

    /**
     * Obtient la valeur de la propriété amountDiscountGrossDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountDiscountGrossDoc() {
        return amountDiscountGrossDoc;
    }

    /**
     * Définit la valeur de la propriété amountDiscountGrossDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountDiscountGrossDoc(Money value) {
        this.amountDiscountGrossDoc = value;
    }

    /**
     * Obtient la valeur de la propriété amountMincomGrossDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountMincomGrossDoc() {
        return amountMincomGrossDoc;
    }

    /**
     * Définit la valeur de la propriété amountMincomGrossDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountMincomGrossDoc(Money value) {
        this.amountMincomGrossDoc = value;
    }

    /**
     * Obtient la valeur de la propriété amountGrossDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountGrossDoc() {
        return amountGrossDoc;
    }

    /**
     * Définit la valeur de la propriété amountGrossDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountGrossDoc(Money value) {
        this.amountGrossDoc = value;
    }

    /**
     * Obtient la valeur de la propriété amountCurrentGrossDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountCurrentGrossDoc() {
        return amountCurrentGrossDoc;
    }

    /**
     * Définit la valeur de la propriété amountCurrentGrossDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountCurrentGrossDoc(Money value) {
        this.amountCurrentGrossDoc = value;
    }

    /**
     * Obtient la valeur de la propriété orderNumber.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOrderNumber() {
        return orderNumber;
    }

    /**
     * Définit la valeur de la propriété orderNumber.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOrderNumber(String value) {
        this.orderNumber = value;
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

}
