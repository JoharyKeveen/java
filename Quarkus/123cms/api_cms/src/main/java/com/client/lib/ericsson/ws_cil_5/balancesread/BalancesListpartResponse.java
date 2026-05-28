//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.09.07 � 12:30:45 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.balancesread;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour balancesListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="balancesListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="profileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="umcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="currencyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="currencyIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="actualValue" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="realCredit" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="creditValue" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="overdraftValue" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="state" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="color" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="creditable" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="nextResetDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="balanceSnapshotDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="bpId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="seqNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="validFrom" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="validTo" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="pricingAltId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="pricingAltIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="validHistory" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="accountId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="accountType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="startDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="expDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="logicalQuantityId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="logicalQuantityIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="isFromCs" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "balancesListpartResponse", propOrder = {

})
@XmlRootElement(name = "balancesListpartResponse")
public class BalancesListpartResponse {

    protected Long profileId;
    protected Long sncode;
    protected String sncodePub;
    protected Long umcode;
    protected String umcodePub;
    protected Long currencyId;
    protected String currencyIdPub;
    protected Double actualValue;
    protected Double realCredit;
    protected Double creditValue;
    protected Double overdraftValue;
    protected String state;
    protected String color;
    protected Boolean creditable;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar nextResetDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar balanceSnapshotDate;
    protected Long bpId;
    protected Long seqNo;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar validFrom;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar validTo;
    protected Long pricingAltId;
    protected String pricingAltIdPub;
    protected Long coId;
    protected String coIdPub;
    protected Boolean validHistory;
    protected Long accountId;
    protected String accountType;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar startDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar expDate;
    protected Long logicalQuantityId;
    protected String logicalQuantityIdPub;
    protected Boolean isFromCs;

    /**
     * Obtient la valeur de la propri�t� profileId.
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
     * D�finit la valeur de la propri�t� profileId.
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
     * Obtient la valeur de la propri�t� sncode.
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
     * D�finit la valeur de la propri�t� sncode.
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
     * Obtient la valeur de la propri�t� sncodePub.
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
     * D�finit la valeur de la propri�t� sncodePub.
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
     * Obtient la valeur de la propri�t� umcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmcode() {
        return umcode;
    }

    /**
     * D�finit la valeur de la propri�t� umcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmcode(Long value) {
        this.umcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� umcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUmcodePub() {
        return umcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� umcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUmcodePub(String value) {
        this.umcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� currencyId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCurrencyId() {
        return currencyId;
    }

    /**
     * D�finit la valeur de la propri�t� currencyId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCurrencyId(Long value) {
        this.currencyId = value;
    }

    /**
     * Obtient la valeur de la propri�t� currencyIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrencyIdPub() {
        return currencyIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� currencyIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrencyIdPub(String value) {
        this.currencyIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� actualValue.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getActualValue() {
        return actualValue;
    }

    /**
     * D�finit la valeur de la propri�t� actualValue.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setActualValue(Double value) {
        this.actualValue = value;
    }

    /**
     * Obtient la valeur de la propri�t� realCredit.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getRealCredit() {
        return realCredit;
    }

    /**
     * D�finit la valeur de la propri�t� realCredit.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setRealCredit(Double value) {
        this.realCredit = value;
    }

    /**
     * Obtient la valeur de la propri�t� creditValue.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getCreditValue() {
        return creditValue;
    }

    /**
     * D�finit la valeur de la propri�t� creditValue.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setCreditValue(Double value) {
        this.creditValue = value;
    }

    /**
     * Obtient la valeur de la propri�t� overdraftValue.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getOverdraftValue() {
        return overdraftValue;
    }

    /**
     * D�finit la valeur de la propri�t� overdraftValue.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setOverdraftValue(Double value) {
        this.overdraftValue = value;
    }

    /**
     * Obtient la valeur de la propri�t� state.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getState() {
        return state;
    }

    /**
     * D�finit la valeur de la propri�t� state.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setState(String value) {
        this.state = value;
    }

    /**
     * Obtient la valeur de la propri�t� color.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getColor() {
        return color;
    }

    /**
     * D�finit la valeur de la propri�t� color.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setColor(String value) {
        this.color = value;
    }

    /**
     * Obtient la valeur de la propri�t� creditable.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCreditable() {
        return creditable;
    }

    /**
     * D�finit la valeur de la propri�t� creditable.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCreditable(Boolean value) {
        this.creditable = value;
    }

    /**
     * Obtient la valeur de la propri�t� nextResetDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNextResetDate() {
        return nextResetDate;
    }

    /**
     * D�finit la valeur de la propri�t� nextResetDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNextResetDate(XMLGregorianCalendar value) {
        this.nextResetDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� balanceSnapshotDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getBalanceSnapshotDate() {
        return balanceSnapshotDate;
    }

    /**
     * D�finit la valeur de la propri�t� balanceSnapshotDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setBalanceSnapshotDate(XMLGregorianCalendar value) {
        this.balanceSnapshotDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� bpId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBpId() {
        return bpId;
    }

    /**
     * D�finit la valeur de la propri�t� bpId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBpId(Long value) {
        this.bpId = value;
    }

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
     * Obtient la valeur de la propri�t� pricingAltId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPricingAltId() {
        return pricingAltId;
    }

    /**
     * D�finit la valeur de la propri�t� pricingAltId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPricingAltId(Long value) {
        this.pricingAltId = value;
    }

    /**
     * Obtient la valeur de la propri�t� pricingAltIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPricingAltIdPub() {
        return pricingAltIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� pricingAltIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPricingAltIdPub(String value) {
        this.pricingAltIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� coId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoId() {
        return coId;
    }

    /**
     * D�finit la valeur de la propri�t� coId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoId(Long value) {
        this.coId = value;
    }

    /**
     * Obtient la valeur de la propri�t� coIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoIdPub() {
        return coIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� coIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoIdPub(String value) {
        this.coIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� validHistory.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isValidHistory() {
        return validHistory;
    }

    /**
     * D�finit la valeur de la propri�t� validHistory.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setValidHistory(Boolean value) {
        this.validHistory = value;
    }

    /**
     * Obtient la valeur de la propri�t� accountId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAccountId() {
        return accountId;
    }

    /**
     * D�finit la valeur de la propri�t� accountId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAccountId(Long value) {
        this.accountId = value;
    }

    /**
     * Obtient la valeur de la propri�t� accountType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountType() {
        return accountType;
    }

    /**
     * D�finit la valeur de la propri�t� accountType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountType(String value) {
        this.accountType = value;
    }

    /**
     * Obtient la valeur de la propri�t� startDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getStartDate() {
        return startDate;
    }

    /**
     * D�finit la valeur de la propri�t� startDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setStartDate(XMLGregorianCalendar value) {
        this.startDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� expDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getExpDate() {
        return expDate;
    }

    /**
     * D�finit la valeur de la propri�t� expDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setExpDate(XMLGregorianCalendar value) {
        this.expDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� logicalQuantityId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getLogicalQuantityId() {
        return logicalQuantityId;
    }

    /**
     * D�finit la valeur de la propri�t� logicalQuantityId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setLogicalQuantityId(Long value) {
        this.logicalQuantityId = value;
    }

    /**
     * Obtient la valeur de la propri�t� logicalQuantityIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLogicalQuantityIdPub() {
        return logicalQuantityIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� logicalQuantityIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLogicalQuantityIdPub(String value) {
        this.logicalQuantityIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� isFromCs.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isIsFromCs() {
        return isFromCs;
    }

    /**
     * D�finit la valeur de la propri�t� isFromCs.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setIsFromCs(Boolean value) {
        this.isFromCs = value;
    }

}
