
package com.client.lib.ericsson.ws_cil_5.addressread;

import com.client.lib.ericsson.ws_reponse.WsReponse;
import com.fasterxml.jackson.annotation.JsonInclude;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigInteger;


/**
 * <p>Classe Java pour addressReadResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="addressReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="adrSeq" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="adrRoles" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrJurTaxOverridden" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="adrTempbillOverridden" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="ttlId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ttlIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrLname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrFname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrStreet" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrStreetno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrZip" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrCity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="lngCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="lngCodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrNote1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrNote2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrNote3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrJbdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrPhn1Area" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrPhn1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrPhn2Area" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrPhn2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrFaxArea" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrFax" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrMname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrEmail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrSmsno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrYears" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="adrState" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrCounty" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrValiddate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="adrInccode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrUrgent" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="adrForward" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="adrLocation1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrLocation2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrRemark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrTaxno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrCompno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="idtypeCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="adrIdno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrBirthdt" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="adrSocialseno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrDrivelicence" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrSex" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrEmployer" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrCusttype" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="masCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="masCodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrNationality" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="adrNationalityPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrEmployee" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="countryId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="countryIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "addressReadResponse", namespace = "http://ericsson.com/services/ws_CIL_5/addressread", propOrder = {

})
@XmlRootElement(name = "addressReadResponse")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AddressReadResponse extends WsReponse {

    protected Long adrSeq;
    protected String adrRoles;
    protected Boolean adrJurTaxOverridden;
    protected Boolean adrTempbillOverridden;
    protected Long ttlId;
    protected String ttlIdPub;
    protected String adrLname;
    protected String adrName;
    protected String adrFname;
    protected String adrStreet;
    protected String adrStreetno;
    protected String adrZip;
    protected String adrCity;
    protected Long lngCode;
    protected String lngCodePub;
    protected String adrNote1;
    protected String adrNote2;
    protected String adrNote3;
    protected String adrJbdes;
    protected String adrPhn1Area;
    protected String adrPhn1;
    protected String adrPhn2Area;
    protected String adrPhn2;
    protected String adrFaxArea;
    protected String adrFax;
    protected String adrMname;
    protected String adrEmail;
    protected String adrSmsno;
    protected BigInteger adrYears;
    protected String adrState;
    protected String adrCounty;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar adrValiddate;
    protected String adrInccode;
    protected Boolean adrUrgent;
    protected Boolean adrForward;
    protected String adrLocation1;
    protected String adrLocation2;
    protected String adrRemark;
    protected String adrTaxno;
    protected String adrCompno;
    protected Long idtypeCode;
    protected String adrIdno;
    @XmlSchemaType(name = "date")
    protected String adrBirthdt;
    protected String adrSocialseno;
    protected String adrDrivelicence;
    protected String adrSex;
    protected String adrEmployer;
    protected String adrCusttype;
    protected Long masCode;
    protected String masCodePub;
    protected Long adrNationality;
    protected String adrNationalityPub;
    protected Boolean adrEmployee;
    protected Long csId;
    protected String csIdPub;
    protected Long countryId;
    protected String countryIdPub;
    protected String adrCode;

    /**
     * Obtient la valeur de la propri�t� adrSeq.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAdrSeq() {
        return adrSeq;
    }

    /**
     * D�finit la valeur de la propri�t� adrSeq.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAdrSeq(Long value) {
        this.adrSeq = value;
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
     * Obtient la valeur de la propri�t� adrJurTaxOverridden.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isAdrJurTaxOverridden() {
        return adrJurTaxOverridden;
    }

    /**
     * D�finit la valeur de la propri�t� adrJurTaxOverridden.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setAdrJurTaxOverridden(Boolean value) {
        this.adrJurTaxOverridden = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrTempbillOverridden.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isAdrTempbillOverridden() {
        return adrTempbillOverridden;
    }

    /**
     * D�finit la valeur de la propri�t� adrTempbillOverridden.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setAdrTempbillOverridden(Boolean value) {
        this.adrTempbillOverridden = value;
    }

    /**
     * Obtient la valeur de la propri�t� ttlId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getTtlId() {
        return ttlId;
    }

    /**
     * D�finit la valeur de la propri�t� ttlId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setTtlId(Long value) {
        this.ttlId = value;
    }

    /**
     * Obtient la valeur de la propri�t� ttlIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTtlIdPub() {
        return ttlIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� ttlIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTtlIdPub(String value) {
        this.ttlIdPub = value;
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
     * Obtient la valeur de la propri�t� lngCode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getLngCode() {
        return lngCode;
    }

    /**
     * D�finit la valeur de la propri�t� lngCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setLngCode(Long value) {
        this.lngCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� lngCodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLngCodePub() {
        return lngCodePub;
    }

    /**
     * D�finit la valeur de la propri�t� lngCodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLngCodePub(String value) {
        this.lngCodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrNote1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrNote1() {
        return adrNote1;
    }

    /**
     * D�finit la valeur de la propri�t� adrNote1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrNote1(String value) {
        this.adrNote1 = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrNote2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrNote2() {
        return adrNote2;
    }

    /**
     * D�finit la valeur de la propri�t� adrNote2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrNote2(String value) {
        this.adrNote2 = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrNote3.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrNote3() {
        return adrNote3;
    }

    /**
     * D�finit la valeur de la propri�t� adrNote3.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrNote3(String value) {
        this.adrNote3 = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrJbdes.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrJbdes() {
        return adrJbdes;
    }

    /**
     * D�finit la valeur de la propri�t� adrJbdes.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrJbdes(String value) {
        this.adrJbdes = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrPhn1Area.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrPhn1Area() {
        return adrPhn1Area;
    }

    /**
     * D�finit la valeur de la propri�t� adrPhn1Area.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrPhn1Area(String value) {
        this.adrPhn1Area = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrPhn1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrPhn1() {
        return adrPhn1;
    }

    /**
     * D�finit la valeur de la propri�t� adrPhn1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrPhn1(String value) {
        this.adrPhn1 = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrPhn2Area.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrPhn2Area() {
        return adrPhn2Area;
    }

    /**
     * D�finit la valeur de la propri�t� adrPhn2Area.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrPhn2Area(String value) {
        this.adrPhn2Area = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrPhn2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrPhn2() {
        return adrPhn2;
    }

    /**
     * D�finit la valeur de la propri�t� adrPhn2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrPhn2(String value) {
        this.adrPhn2 = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrFaxArea.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrFaxArea() {
        return adrFaxArea;
    }

    /**
     * D�finit la valeur de la propri�t� adrFaxArea.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrFaxArea(String value) {
        this.adrFaxArea = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrFax.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrFax() {
        return adrFax;
    }

    /**
     * D�finit la valeur de la propri�t� adrFax.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrFax(String value) {
        this.adrFax = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrMname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrMname() {
        return adrMname;
    }

    /**
     * D�finit la valeur de la propri�t� adrMname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrMname(String value) {
        this.adrMname = value;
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
     * Obtient la valeur de la propri�t� adrSmsno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrSmsno() {
        return adrSmsno;
    }

    /**
     * D�finit la valeur de la propri�t� adrSmsno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrSmsno(String value) {
        this.adrSmsno = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrYears.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getAdrYears() {
        return adrYears;
    }

    /**
     * D�finit la valeur de la propri�t� adrYears.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setAdrYears(BigInteger value) {
        this.adrYears = value;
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
     * Obtient la valeur de la propri�t� adrCounty.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrCounty() {
        return adrCounty;
    }

    /**
     * D�finit la valeur de la propri�t� adrCounty.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrCounty(String value) {
        this.adrCounty = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrValiddate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getAdrValiddate() {
        return adrValiddate;
    }

    /**
     * D�finit la valeur de la propri�t� adrValiddate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setAdrValiddate(XMLGregorianCalendar value) {
        this.adrValiddate = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrInccode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrInccode() {
        return adrInccode;
    }

    /**
     * D�finit la valeur de la propri�t� adrInccode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrInccode(String value) {
        this.adrInccode = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrUrgent.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isAdrUrgent() {
        return adrUrgent;
    }

    /**
     * D�finit la valeur de la propri�t� adrUrgent.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setAdrUrgent(Boolean value) {
        this.adrUrgent = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrForward.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isAdrForward() {
        return adrForward;
    }

    /**
     * D�finit la valeur de la propri�t� adrForward.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setAdrForward(Boolean value) {
        this.adrForward = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrLocation1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrLocation1() {
        return adrLocation1;
    }

    /**
     * D�finit la valeur de la propri�t� adrLocation1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrLocation1(String value) {
        this.adrLocation1 = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrLocation2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrLocation2() {
        return adrLocation2;
    }

    /**
     * D�finit la valeur de la propri�t� adrLocation2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrLocation2(String value) {
        this.adrLocation2 = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrRemark.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrRemark() {
        return adrRemark;
    }

    /**
     * D�finit la valeur de la propri�t� adrRemark.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrRemark(String value) {
        this.adrRemark = value;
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
     * Obtient la valeur de la propri�t� idtypeCode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getIdtypeCode() {
        return idtypeCode;
    }

    /**
     * D�finit la valeur de la propri�t� idtypeCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setIdtypeCode(Long value) {
        this.idtypeCode = value;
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
     * Obtient la valeur de la propri�t� adrBirthdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public String getAdrBirthdt() {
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
    public void setAdrBirthdt(String value) {
        this.adrBirthdt = value;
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
     * Obtient la valeur de la propri�t� adrSex.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrSex() {
        return adrSex;
    }

    /**
     * D�finit la valeur de la propri�t� adrSex.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrSex(String value) {
        this.adrSex = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrEmployer.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrEmployer() {
        return adrEmployer;
    }

    /**
     * D�finit la valeur de la propri�t� adrEmployer.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrEmployer(String value) {
        this.adrEmployer = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrCusttype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrCusttype() {
        return adrCusttype;
    }

    /**
     * D�finit la valeur de la propri�t� adrCusttype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrCusttype(String value) {
        this.adrCusttype = value;
    }

    /**
     * Obtient la valeur de la propri�t� masCode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getMasCode() {
        return masCode;
    }

    /**
     * D�finit la valeur de la propri�t� masCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setMasCode(Long value) {
        this.masCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� masCodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMasCodePub() {
        return masCodePub;
    }

    /**
     * D�finit la valeur de la propri�t� masCodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMasCodePub(String value) {
        this.masCodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrNationality.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAdrNationality() {
        return adrNationality;
    }

    /**
     * D�finit la valeur de la propri�t� adrNationality.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAdrNationality(Long value) {
        this.adrNationality = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrNationalityPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrNationalityPub() {
        return adrNationalityPub;
    }

    /**
     * D�finit la valeur de la propri�t� adrNationalityPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrNationalityPub(String value) {
        this.adrNationalityPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrEmployee.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isAdrEmployee() {
        return adrEmployee;
    }

    /**
     * D�finit la valeur de la propri�t� adrEmployee.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setAdrEmployee(Boolean value) {
        this.adrEmployee = value;
    }

    /**
     * Obtient la valeur de la propri�t� csId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsId() {
        return csId;
    }

    /**
     * D�finit la valeur de la propri�t� csId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsId(Long value) {
        this.csId = value;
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
     * Obtient la valeur de la propri�t� adrCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrCode() {
        return adrCode;
    }

    /**
     * D�finit la valeur de la propri�t� adrCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrCode(String value) {
        this.adrCode = value;
    }

    @Override
    public String toString() {
        return "AddressReadResponse{" +
                "adrSeq=" + adrSeq +
                ", adrRoles='" + adrRoles + '\'' +
                ", adrJurTaxOverridden=" + adrJurTaxOverridden +
                ", adrTempbillOverridden=" + adrTempbillOverridden +
                ", ttlId=" + ttlId +
                ", ttlIdPub='" + ttlIdPub + '\'' +
                ", adrLname='" + adrLname + '\'' +
                ", adrName='" + adrName + '\'' +
                ", adrFname='" + adrFname + '\'' +
                ", adrStreet='" + adrStreet + '\'' +
                ", adrStreetno='" + adrStreetno + '\'' +
                ", adrZip='" + adrZip + '\'' +
                ", adrCity='" + adrCity + '\'' +
                ", lngCode=" + lngCode +
                ", lngCodePub='" + lngCodePub + '\'' +
                ", adrNote1='" + adrNote1 + '\'' +
                ", adrNote2='" + adrNote2 + '\'' +
                ", adrNote3='" + adrNote3 + '\'' +
                ", adrJbdes='" + adrJbdes + '\'' +
                ", adrPhn1Area='" + adrPhn1Area + '\'' +
                ", adrPhn1='" + adrPhn1 + '\'' +
                ", adrPhn2Area='" + adrPhn2Area + '\'' +
                ", adrPhn2='" + adrPhn2 + '\'' +
                ", adrFaxArea='" + adrFaxArea + '\'' +
                ", adrFax='" + adrFax + '\'' +
                ", adrMname='" + adrMname + '\'' +
                ", adrEmail='" + adrEmail + '\'' +
                ", adrSmsno='" + adrSmsno + '\'' +
                ", adrYears=" + adrYears +
                ", adrState='" + adrState + '\'' +
                ", adrCounty='" + adrCounty + '\'' +
                ", adrValiddate=" + adrValiddate +
                ", adrInccode='" + adrInccode + '\'' +
                ", adrUrgent=" + adrUrgent +
                ", adrForward=" + adrForward +
                ", adrLocation1='" + adrLocation1 + '\'' +
                ", adrLocation2='" + adrLocation2 + '\'' +
                ", adrRemark='" + adrRemark + '\'' +
                ", adrTaxno='" + adrTaxno + '\'' +
                ", adrCompno='" + adrCompno + '\'' +
                ", idtypeCode=" + idtypeCode +
                ", adrIdno='" + adrIdno + '\'' +
                ", adrBirthdt='" + adrBirthdt + '\'' +
                ", adrSocialseno='" + adrSocialseno + '\'' +
                ", adrDrivelicence='" + adrDrivelicence + '\'' +
                ", adrSex='" + adrSex + '\'' +
                ", adrEmployer='" + adrEmployer + '\'' +
                ", adrCusttype='" + adrCusttype + '\'' +
                ", masCode=" + masCode +
                ", masCodePub='" + masCodePub + '\'' +
                ", adrNationality=" + adrNationality +
                ", adrNationalityPub='" + adrNationalityPub + '\'' +
                ", adrEmployee=" + adrEmployee +
                ", csId=" + csId +
                ", csIdPub='" + csIdPub + '\'' +
                ", countryId=" + countryId +
                ", countryIdPub='" + countryIdPub + '\'' +
                ", adrCode='" + adrCode + '\'' +
                '}';
    }
}
