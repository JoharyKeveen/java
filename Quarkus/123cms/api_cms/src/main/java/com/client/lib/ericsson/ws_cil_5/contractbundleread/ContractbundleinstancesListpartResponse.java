
package com.client.lib.ericsson.ws_cil_5.contractbundleread;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour contractbundleinstancesListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractbundleinstancesListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="seqNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="purchasedDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="validFrom" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="validTo" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="bundlePurchaseId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="balancesAvailable" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="isProvidedByCs" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="usageCountersAvailable" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractbundleinstancesListpartResponse", propOrder = {

})
@XmlRootElement(name = "contractbundleinstancesListpartResponse")
public class ContractbundleinstancesListpartResponse {

    protected Long seqNo;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar purchasedDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar validFrom;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar validTo;
    protected String status;
    protected String bundlePurchaseId;
    protected Boolean balancesAvailable;
    protected Boolean isProvidedByCs;
    protected Boolean usageCountersAvailable;

    /**
     * Obtient la valeur de la propri�t� seqNo.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSeqNo() {
        return seqNo;
    }

    /**
     * D�finit la valeur de la propri�t� seqNo.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSeqNo(Long value) {
        this.seqNo = value;
    }

    /**
     * Obtient la valeur de la propri�t� purchasedDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPurchasedDate() {
        return purchasedDate;
    }

    /**
     * D�finit la valeur de la propri�t� purchasedDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPurchasedDate(XMLGregorianCalendar value) {
        this.purchasedDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� validFrom.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getValidFrom() {
        return validFrom;
    }

    /**
     * D�finit la valeur de la propri�t� validFrom.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setValidFrom(XMLGregorianCalendar value) {
        this.validFrom = value;
    }

    /**
     * Obtient la valeur de la propri�t� validTo.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getValidTo() {
        return validTo;
    }

    /**
     * D�finit la valeur de la propri�t� validTo.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setValidTo(XMLGregorianCalendar value) {
        this.validTo = value;
    }

    /**
     * Obtient la valeur de la propri�t� status.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatus() {
        return status;
    }

    /**
     * D�finit la valeur de la propri�t� status.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatus(String value) {
        this.status = value;
    }

    /**
     * Obtient la valeur de la propri�t� bundlePurchaseId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBundlePurchaseId() {
        return bundlePurchaseId;
    }

    /**
     * D�finit la valeur de la propri�t� bundlePurchaseId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBundlePurchaseId(String value) {
        this.bundlePurchaseId = value;
    }

    /**
     * Obtient la valeur de la propri�t� balancesAvailable.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isBalancesAvailable() {
        return balancesAvailable;
    }

    /**
     * D�finit la valeur de la propri�t� balancesAvailable.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setBalancesAvailable(Boolean value) {
        this.balancesAvailable = value;
    }

    /**
     * Obtient la valeur de la propri�t� isProvidedByCs.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isIsProvidedByCs() {
        return isProvidedByCs;
    }

    /**
     * D�finit la valeur de la propri�t� isProvidedByCs.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setIsProvidedByCs(Boolean value) {
        this.isProvidedByCs = value;
    }

    /**
     * Obtient la valeur de la propri�t� usageCountersAvailable.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isUsageCountersAvailable() {
        return usageCountersAvailable;
    }

    /**
     * D�finit la valeur de la propri�t� usageCountersAvailable.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setUsageCountersAvailable(Boolean value) {
        this.usageCountersAvailable = value;
    }

}
