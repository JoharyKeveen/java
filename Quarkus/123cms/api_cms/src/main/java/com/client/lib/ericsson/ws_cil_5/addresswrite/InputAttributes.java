
package com.client.lib.ericsson.ws_cil_5.addresswrite;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour inputAttributes complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="inputAttributes"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;all&gt;
 *         &lt;element name="adrSeq" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="adrRoles" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ttlId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="ttlIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrDeleted" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="adrLname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrFname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrStreet" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrStreetno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrZip" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrCity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="lngCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="lngCodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrNote1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrNote2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrNote3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrJbdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrPhn1Area" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrPhn1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrPhn2Area" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrPhn2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrFaxArea" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrFax" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrMname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrEmail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrSmsno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrYears" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *         &lt;element name="adrState" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrCounty" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrValiddate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="adrInccode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrUrgent" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="adrForward" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="adrLocation1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrLocation2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrRemark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrWriteOnReq" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="adrCheck" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="adrTaxno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrCompno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="idtypeCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="adrIdno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrBirthdt" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="adrSocialseno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrDrivelicence" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrSex" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrEmployer" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrCusttype" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="masCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="masCodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrNationality" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="adrNationalityPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrEmployee" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="countryId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="countryIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="adrCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/all&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "inputAttributes", propOrder = {

})
public class InputAttributes {

    protected Long adrSeq;
    protected String adrRoles;
    protected Long ttlId;
    protected String ttlIdPub;
    protected Boolean adrDeleted;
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
    protected Boolean adrWriteOnReq;
    protected Boolean adrCheck;
    protected String adrTaxno;
    protected String adrCompno;
    protected Long idtypeCode;
    protected String adrIdno;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar adrBirthdt;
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
     * Obtient la valeur de la propriété adrSeq.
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
     * Définit la valeur de la propriété adrSeq.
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
     * Obtient la valeur de la propriété adrRoles.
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
     * Définit la valeur de la propriété adrRoles.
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
     * Obtient la valeur de la propriété ttlId.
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
     * Définit la valeur de la propriété ttlId.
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
     * Obtient la valeur de la propriété ttlIdPub.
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
     * Définit la valeur de la propriété ttlIdPub.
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
     * Obtient la valeur de la propriété adrDeleted.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isAdrDeleted() {
        return adrDeleted;
    }

    /**
     * Définit la valeur de la propriété adrDeleted.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setAdrDeleted(Boolean value) {
        this.adrDeleted = value;
    }

    /**
     * Obtient la valeur de la propriété adrLname.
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
     * Définit la valeur de la propriété adrLname.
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
     * Obtient la valeur de la propriété adrName.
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
     * Définit la valeur de la propriété adrName.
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
     * Obtient la valeur de la propriété adrFname.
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
     * Définit la valeur de la propriété adrFname.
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
     * Obtient la valeur de la propriété adrStreet.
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
     * Définit la valeur de la propriété adrStreet.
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
     * Obtient la valeur de la propriété adrStreetno.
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
     * Définit la valeur de la propriété adrStreetno.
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
     * Obtient la valeur de la propriété adrZip.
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
     * Définit la valeur de la propriété adrZip.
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
     * Obtient la valeur de la propriété adrCity.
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
     * Définit la valeur de la propriété adrCity.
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
     * Obtient la valeur de la propriété lngCode.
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
     * Définit la valeur de la propriété lngCode.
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
     * Obtient la valeur de la propriété lngCodePub.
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
     * Définit la valeur de la propriété lngCodePub.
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
     * Obtient la valeur de la propriété adrNote1.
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
     * Définit la valeur de la propriété adrNote1.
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
     * Obtient la valeur de la propriété adrNote2.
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
     * Définit la valeur de la propriété adrNote2.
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
     * Obtient la valeur de la propriété adrNote3.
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
     * Définit la valeur de la propriété adrNote3.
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
     * Obtient la valeur de la propriété adrJbdes.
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
     * Définit la valeur de la propriété adrJbdes.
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
     * Obtient la valeur de la propriété adrPhn1Area.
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
     * Définit la valeur de la propriété adrPhn1Area.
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
     * Obtient la valeur de la propriété adrPhn1.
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
     * Définit la valeur de la propriété adrPhn1.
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
     * Obtient la valeur de la propriété adrPhn2Area.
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
     * Définit la valeur de la propriété adrPhn2Area.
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
     * Obtient la valeur de la propriété adrPhn2.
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
     * Définit la valeur de la propriété adrPhn2.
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
     * Obtient la valeur de la propriété adrFaxArea.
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
     * Définit la valeur de la propriété adrFaxArea.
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
     * Obtient la valeur de la propriété adrFax.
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
     * Définit la valeur de la propriété adrFax.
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
     * Obtient la valeur de la propriété adrMname.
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
     * Définit la valeur de la propriété adrMname.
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
     * Obtient la valeur de la propriété adrEmail.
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
     * Définit la valeur de la propriété adrEmail.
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
     * Obtient la valeur de la propriété adrSmsno.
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
     * Définit la valeur de la propriété adrSmsno.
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
     * Obtient la valeur de la propriété adrYears.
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
     * Définit la valeur de la propriété adrYears.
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
     * Obtient la valeur de la propriété adrState.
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
     * Définit la valeur de la propriété adrState.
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
     * Obtient la valeur de la propriété adrCounty.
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
     * Définit la valeur de la propriété adrCounty.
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
     * Obtient la valeur de la propriété adrValiddate.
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
     * Définit la valeur de la propriété adrValiddate.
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
     * Obtient la valeur de la propriété adrInccode.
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
     * Définit la valeur de la propriété adrInccode.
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
     * Obtient la valeur de la propriété adrUrgent.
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
     * Définit la valeur de la propriété adrUrgent.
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
     * Obtient la valeur de la propriété adrForward.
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
     * Définit la valeur de la propriété adrForward.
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
     * Obtient la valeur de la propriété adrLocation1.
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
     * Définit la valeur de la propriété adrLocation1.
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
     * Obtient la valeur de la propriété adrLocation2.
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
     * Définit la valeur de la propriété adrLocation2.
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
     * Obtient la valeur de la propriété adrRemark.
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
     * Définit la valeur de la propriété adrRemark.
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
     * Obtient la valeur de la propriété adrWriteOnReq.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isAdrWriteOnReq() {
        return adrWriteOnReq;
    }

    /**
     * Définit la valeur de la propriété adrWriteOnReq.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setAdrWriteOnReq(Boolean value) {
        this.adrWriteOnReq = value;
    }

    /**
     * Obtient la valeur de la propriété adrCheck.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isAdrCheck() {
        return adrCheck;
    }

    /**
     * Définit la valeur de la propriété adrCheck.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setAdrCheck(Boolean value) {
        this.adrCheck = value;
    }

    /**
     * Obtient la valeur de la propriété adrTaxno.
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
     * Définit la valeur de la propriété adrTaxno.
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
     * Obtient la valeur de la propriété adrCompno.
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
     * Définit la valeur de la propriété adrCompno.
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
     * Obtient la valeur de la propriété idtypeCode.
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
     * Définit la valeur de la propriété idtypeCode.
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
     * Obtient la valeur de la propriété adrIdno.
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
     * Définit la valeur de la propriété adrIdno.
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
     * Obtient la valeur de la propriété adrBirthdt.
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
     * Définit la valeur de la propriété adrBirthdt.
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
     * Obtient la valeur de la propriété adrSocialseno.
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
     * Définit la valeur de la propriété adrSocialseno.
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
     * Obtient la valeur de la propriété adrDrivelicence.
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
     * Définit la valeur de la propriété adrDrivelicence.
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
     * Obtient la valeur de la propriété adrSex.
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
     * Définit la valeur de la propriété adrSex.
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
     * Obtient la valeur de la propriété adrEmployer.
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
     * Définit la valeur de la propriété adrEmployer.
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
     * Obtient la valeur de la propriété adrCusttype.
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
     * Définit la valeur de la propriété adrCusttype.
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
     * Obtient la valeur de la propriété masCode.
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
     * Définit la valeur de la propriété masCode.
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
     * Obtient la valeur de la propriété masCodePub.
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
     * Définit la valeur de la propriété masCodePub.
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
     * Obtient la valeur de la propriété adrNationality.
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
     * Définit la valeur de la propriété adrNationality.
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
     * Obtient la valeur de la propriété adrNationalityPub.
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
     * Définit la valeur de la propriété adrNationalityPub.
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
     * Obtient la valeur de la propriété adrEmployee.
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
     * Définit la valeur de la propriété adrEmployee.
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
     * Obtient la valeur de la propriété csId.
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
     * Définit la valeur de la propriété csId.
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
     * Obtient la valeur de la propriété csIdPub.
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
     * Définit la valeur de la propriété csIdPub.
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
     * Obtient la valeur de la propriété countryId.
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
     * Définit la valeur de la propriété countryId.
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
     * Obtient la valeur de la propriété countryIdPub.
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
     * Définit la valeur de la propriété countryIdPub.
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
     * Obtient la valeur de la propriété adrCode.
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
     * Définit la valeur de la propriété adrCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrCode(String value) {
        this.adrCode = value;
    }

}
