//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.09.07 � 09:36:06 AM EAT 
//


package com.client.lib.ericsson.ws_cil_5.customerssearch;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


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
 *         &lt;element name="ignoreBuInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="ignoreDealerInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="searcher" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csIdHigh" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdHighPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrState" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="countryId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="countryIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="externalCustomerId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="externalCustomerSetId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csDealerid" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csDealeridPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="states" type="{http://ericsson.com/services/ws_CIL_5/customerssearch}statesRequest" minOccurs="0"/>
 *         &lt;element name="csLevelCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrSocialseno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrDrivelicence" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrIdno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrCompno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrTaxno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="prgCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="costId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="costCodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrRoles" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrLname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrFname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrZip" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrCity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrStreet" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrStreetno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrEmail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrBirthdt" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="srchCount" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="startIndex" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="flagCase" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="flagMatchcode" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="paymentResp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csContrResp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="laMember" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="partyRoleId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="partyRoleShname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="partyType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="useCsrRoles" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="documentIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="documentId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="documentRefDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="transactionIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="transactionRefDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="transactionDocNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="anonymous" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="markedForRerating" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="bscsContract" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="rootCsId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rootCsIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csSharedAccountAssigned" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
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

    protected Boolean ignoreBuInd;
    protected Boolean ignoreDealerInd;
    protected String searcher;
    protected Long csIdHigh;
    protected String csIdHighPub;
    protected String adrState;
    protected Long countryId;
    protected String countryIdPub;
    protected String externalCustomerId;
    protected String externalCustomerSetId;
    protected String csCode;
    protected String csIdPub;
    protected Long csDealerid;
    protected String csDealeridPub;
    protected String csStatus;
    protected StatesRequest states;
    protected String csLevelCode;
    protected String adrSocialseno;
    protected String adrDrivelicence;
    protected String adrIdno;
    protected String adrCompno;
    protected String adrTaxno;
    protected String prgCode;
    protected Long rpcode;
    protected String rpcodePub;
    protected Long costId;
    protected String costCodePub;
    protected String adrRoles;
    protected String adrLname;
    protected String adrFname;
    protected String adrName;
    protected String adrZip;
    protected String adrCity;
    protected String adrStreet;
    protected String adrStreetno;
    protected String adrEmail;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar adrBirthdt;
    protected BigInteger srchCount;
    protected Long startIndex;
    protected Boolean flagCase;
    protected Boolean flagMatchcode;
    protected Boolean paymentResp;
    protected Boolean csContrResp;
    protected Boolean laMember;
    protected Long partyRoleId;
    protected String partyRoleShname;
    protected String partyType;
    protected Boolean useCsrRoles;
    protected String documentIdPub;
    protected Long documentId;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar documentRefDate;
    protected String transactionIdPub;
    protected Long transactionId;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar transactionRefDate;
    protected String transactionDocNo;
    protected Boolean anonymous;
    protected Boolean markedForRerating;
    protected Boolean bscsContract;
    protected Long rootCsId;
    protected String rootCsIdPub;
    protected Boolean csSharedAccountAssigned;

    /**
     * Obtient la valeur de la propri�t� ignoreBuInd.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isIgnoreBuInd() {
        return ignoreBuInd;
    }

    /**
     * D�finit la valeur de la propri�t� ignoreBuInd.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setIgnoreBuInd(Boolean value) {
        this.ignoreBuInd = value;
    }

    /**
     * Obtient la valeur de la propri�t� ignoreDealerInd.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isIgnoreDealerInd() {
        return ignoreDealerInd;
    }

    /**
     * D�finit la valeur de la propri�t� ignoreDealerInd.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setIgnoreDealerInd(Boolean value) {
        this.ignoreDealerInd = value;
    }

    /**
     * Obtient la valeur de la propri�t� searcher.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSearcher() {
        return searcher;
    }

    /**
     * D�finit la valeur de la propri�t� searcher.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSearcher(String value) {
        this.searcher = value;
    }

    /**
     * Obtient la valeur de la propri�t� csIdHigh.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsIdHigh() {
        return csIdHigh;
    }

    /**
     * D�finit la valeur de la propri�t� csIdHigh.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsIdHigh(Long value) {
        this.csIdHigh = value;
    }

    /**
     * Obtient la valeur de la propri�t� csIdHighPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsIdHighPub() {
        return csIdHighPub;
    }

    /**
     * D�finit la valeur de la propri�t� csIdHighPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsIdHighPub(String value) {
        this.csIdHighPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrState.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrState() {
        return adrState;
    }

    /**
     * D�finit la valeur de la propri�t� adrState.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrState(String value) {
        this.adrState = value;
    }

    /**
     * Obtient la valeur de la propri�t� countryId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCountryId() {
        return countryId;
    }

    /**
     * D�finit la valeur de la propri�t� countryId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCountryId(Long value) {
        this.countryId = value;
    }

    /**
     * Obtient la valeur de la propri�t� countryIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCountryIdPub() {
        return countryIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� countryIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCountryIdPub(String value) {
        this.countryIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� externalCustomerId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExternalCustomerId() {
        return externalCustomerId;
    }

    /**
     * D�finit la valeur de la propri�t� externalCustomerId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExternalCustomerId(String value) {
        this.externalCustomerId = value;
    }

    /**
     * Obtient la valeur de la propri�t� externalCustomerSetId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExternalCustomerSetId() {
        return externalCustomerSetId;
    }

    /**
     * D�finit la valeur de la propri�t� externalCustomerSetId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExternalCustomerSetId(String value) {
        this.externalCustomerSetId = value;
    }

    /**
     * Obtient la valeur de la propri�t� csCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsCode() {
        return csCode;
    }

    /**
     * D�finit la valeur de la propri�t� csCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsCode(String value) {
        this.csCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� csIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsIdPub() {
        return csIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� csIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsIdPub(String value) {
        this.csIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csDealerid.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsDealerid() {
        return csDealerid;
    }

    /**
     * D�finit la valeur de la propri�t� csDealerid.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsDealerid(Long value) {
        this.csDealerid = value;
    }

    /**
     * Obtient la valeur de la propri�t� csDealeridPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsDealeridPub() {
        return csDealeridPub;
    }

    /**
     * D�finit la valeur de la propri�t� csDealeridPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsDealeridPub(String value) {
        this.csDealeridPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsStatus() {
        return csStatus;
    }

    /**
     * D�finit la valeur de la propri�t� csStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsStatus(String value) {
        this.csStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� states.
     * 
     * @return
     *     possible object is
     *     {@link StatesRequest }
     *     
     */
    public StatesRequest getStates() {
        return states;
    }

    /**
     * D�finit la valeur de la propri�t� states.
     * 
     * @param value
     *     allowed object is
     *     {@link StatesRequest }
     *     
     */
    public void setStates(StatesRequest value) {
        this.states = value;
    }

    /**
     * Obtient la valeur de la propri�t� csLevelCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsLevelCode() {
        return csLevelCode;
    }

    /**
     * D�finit la valeur de la propri�t� csLevelCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsLevelCode(String value) {
        this.csLevelCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrSocialseno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrSocialseno() {
        return adrSocialseno;
    }

    /**
     * D�finit la valeur de la propri�t� adrSocialseno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrSocialseno(String value) {
        this.adrSocialseno = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrDrivelicence.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrDrivelicence() {
        return adrDrivelicence;
    }

    /**
     * D�finit la valeur de la propri�t� adrDrivelicence.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrDrivelicence(String value) {
        this.adrDrivelicence = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrIdno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrIdno() {
        return adrIdno;
    }

    /**
     * D�finit la valeur de la propri�t� adrIdno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrIdno(String value) {
        this.adrIdno = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrCompno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrCompno() {
        return adrCompno;
    }

    /**
     * D�finit la valeur de la propri�t� adrCompno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrCompno(String value) {
        this.adrCompno = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrTaxno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrTaxno() {
        return adrTaxno;
    }

    /**
     * D�finit la valeur de la propri�t� adrTaxno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrTaxno(String value) {
        this.adrTaxno = value;
    }

    /**
     * Obtient la valeur de la propri�t� prgCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrgCode() {
        return prgCode;
    }

    /**
     * D�finit la valeur de la propri�t� prgCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrgCode(String value) {
        this.prgCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� rpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRpcode() {
        return rpcode;
    }

    /**
     * D�finit la valeur de la propri�t� rpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRpcode(Long value) {
        this.rpcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� rpcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRpcodePub() {
        return rpcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� rpcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRpcodePub(String value) {
        this.rpcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� costId.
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
     * D�finit la valeur de la propri�t� costId.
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
     * Obtient la valeur de la propri�t� costCodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCostCodePub() {
        return costCodePub;
    }

    /**
     * D�finit la valeur de la propri�t� costCodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCostCodePub(String value) {
        this.costCodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrRoles.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrRoles() {
        return adrRoles;
    }

    /**
     * D�finit la valeur de la propri�t� adrRoles.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrRoles(String value) {
        this.adrRoles = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrLname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrLname() {
        return adrLname;
    }

    /**
     * D�finit la valeur de la propri�t� adrLname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrLname(String value) {
        this.adrLname = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrFname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrFname() {
        return adrFname;
    }

    /**
     * D�finit la valeur de la propri�t� adrFname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrFname(String value) {
        this.adrFname = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrName() {
        return adrName;
    }

    /**
     * D�finit la valeur de la propri�t� adrName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrName(String value) {
        this.adrName = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrZip.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrZip() {
        return adrZip;
    }

    /**
     * D�finit la valeur de la propri�t� adrZip.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrZip(String value) {
        this.adrZip = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrCity.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrCity() {
        return adrCity;
    }

    /**
     * D�finit la valeur de la propri�t� adrCity.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrCity(String value) {
        this.adrCity = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrStreet.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrStreet() {
        return adrStreet;
    }

    /**
     * D�finit la valeur de la propri�t� adrStreet.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrStreet(String value) {
        this.adrStreet = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrStreetno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrStreetno() {
        return adrStreetno;
    }

    /**
     * D�finit la valeur de la propri�t� adrStreetno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrStreetno(String value) {
        this.adrStreetno = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrEmail.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrEmail() {
        return adrEmail;
    }

    /**
     * D�finit la valeur de la propri�t� adrEmail.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrEmail(String value) {
        this.adrEmail = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrBirthdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getAdrBirthdt() {
        return adrBirthdt;
    }

    /**
     * D�finit la valeur de la propri�t� adrBirthdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setAdrBirthdt(XMLGregorianCalendar value) {
        this.adrBirthdt = value;
    }

    /**
     * Obtient la valeur de la propri�t� srchCount.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getSrchCount() {
        return srchCount;
    }

    /**
     * D�finit la valeur de la propri�t� srchCount.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setSrchCount(BigInteger value) {
        this.srchCount = value;
    }

    /**
     * Obtient la valeur de la propri�t� startIndex.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getStartIndex() {
        return startIndex;
    }

    /**
     * D�finit la valeur de la propri�t� startIndex.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setStartIndex(Long value) {
        this.startIndex = value;
    }

    /**
     * Obtient la valeur de la propri�t� flagCase.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isFlagCase() {
        return flagCase;
    }

    /**
     * D�finit la valeur de la propri�t� flagCase.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setFlagCase(Boolean value) {
        this.flagCase = value;
    }

    /**
     * Obtient la valeur de la propri�t� flagMatchcode.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isFlagMatchcode() {
        return flagMatchcode;
    }

    /**
     * D�finit la valeur de la propri�t� flagMatchcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setFlagMatchcode(Boolean value) {
        this.flagMatchcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� paymentResp.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isPaymentResp() {
        return paymentResp;
    }

    /**
     * D�finit la valeur de la propri�t� paymentResp.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setPaymentResp(Boolean value) {
        this.paymentResp = value;
    }

    /**
     * Obtient la valeur de la propri�t� csContrResp.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCsContrResp() {
        return csContrResp;
    }

    /**
     * D�finit la valeur de la propri�t� csContrResp.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCsContrResp(Boolean value) {
        this.csContrResp = value;
    }

    /**
     * Obtient la valeur de la propri�t� laMember.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isLaMember() {
        return laMember;
    }

    /**
     * D�finit la valeur de la propri�t� laMember.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setLaMember(Boolean value) {
        this.laMember = value;
    }

    /**
     * Obtient la valeur de la propri�t� partyRoleId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPartyRoleId() {
        return partyRoleId;
    }

    /**
     * D�finit la valeur de la propri�t� partyRoleId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPartyRoleId(Long value) {
        this.partyRoleId = value;
    }

    /**
     * Obtient la valeur de la propri�t� partyRoleShname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPartyRoleShname() {
        return partyRoleShname;
    }

    /**
     * D�finit la valeur de la propri�t� partyRoleShname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPartyRoleShname(String value) {
        this.partyRoleShname = value;
    }

    /**
     * Obtient la valeur de la propri�t� partyType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPartyType() {
        return partyType;
    }

    /**
     * D�finit la valeur de la propri�t� partyType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPartyType(String value) {
        this.partyType = value;
    }

    /**
     * Obtient la valeur de la propri�t� useCsrRoles.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isUseCsrRoles() {
        return useCsrRoles;
    }

    /**
     * D�finit la valeur de la propri�t� useCsrRoles.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setUseCsrRoles(Boolean value) {
        this.useCsrRoles = value;
    }

    /**
     * Obtient la valeur de la propri�t� documentIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumentIdPub() {
        return documentIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� documentIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumentIdPub(String value) {
        this.documentIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� documentId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDocumentId() {
        return documentId;
    }

    /**
     * D�finit la valeur de la propri�t� documentId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDocumentId(Long value) {
        this.documentId = value;
    }

    /**
     * Obtient la valeur de la propri�t� documentRefDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDocumentRefDate() {
        return documentRefDate;
    }

    /**
     * D�finit la valeur de la propri�t� documentRefDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDocumentRefDate(XMLGregorianCalendar value) {
        this.documentRefDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� transactionIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionIdPub() {
        return transactionIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� transactionIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionIdPub(String value) {
        this.transactionIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� transactionId.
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
     * D�finit la valeur de la propri�t� transactionId.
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
     * Obtient la valeur de la propri�t� transactionRefDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getTransactionRefDate() {
        return transactionRefDate;
    }

    /**
     * D�finit la valeur de la propri�t� transactionRefDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setTransactionRefDate(XMLGregorianCalendar value) {
        this.transactionRefDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� transactionDocNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionDocNo() {
        return transactionDocNo;
    }

    /**
     * D�finit la valeur de la propri�t� transactionDocNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionDocNo(String value) {
        this.transactionDocNo = value;
    }

    /**
     * Obtient la valeur de la propri�t� anonymous.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isAnonymous() {
        return anonymous;
    }

    /**
     * D�finit la valeur de la propri�t� anonymous.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setAnonymous(Boolean value) {
        this.anonymous = value;
    }

    /**
     * Obtient la valeur de la propri�t� markedForRerating.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isMarkedForRerating() {
        return markedForRerating;
    }

    /**
     * D�finit la valeur de la propri�t� markedForRerating.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setMarkedForRerating(Boolean value) {
        this.markedForRerating = value;
    }

    /**
     * Obtient la valeur de la propri�t� bscsContract.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isBscsContract() {
        return bscsContract;
    }

    /**
     * D�finit la valeur de la propri�t� bscsContract.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setBscsContract(Boolean value) {
        this.bscsContract = value;
    }

    /**
     * Obtient la valeur de la propri�t� rootCsId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRootCsId() {
        return rootCsId;
    }

    /**
     * D�finit la valeur de la propri�t� rootCsId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRootCsId(Long value) {
        this.rootCsId = value;
    }

    /**
     * Obtient la valeur de la propri�t� rootCsIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRootCsIdPub() {
        return rootCsIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� rootCsIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRootCsIdPub(String value) {
        this.rootCsIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csSharedAccountAssigned.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCsSharedAccountAssigned() {
        return csSharedAccountAssigned;
    }

    /**
     * D�finit la valeur de la propri�t� csSharedAccountAssigned.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCsSharedAccountAssigned(Boolean value) {
        this.csSharedAccountAssigned = value;
    }

}
