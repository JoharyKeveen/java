//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.30 � 02:01:02 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractservicesread;

import java.math.BigInteger;
import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour servicesListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="servicesListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="spcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="spcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="profileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csPaymentConditionUsgInd" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csTypeOfControl" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csPrepaidTpId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csPrepaidTpIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csPaymentConditionOnetimeRec" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="chargingSchedule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="paramsInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="calcSub" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="indCharging" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="chargeIntervalLength" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="waitPeriodLength" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="indChargingValidTo" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="cosSubfeeOvw" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="cosSubfeeOvwType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="origAcc" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="calcAcc" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="origAccOvw" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="isInitialChargePeriod" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="cosAccfeeOvw" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="cosAccfeeOvwType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cosAccfeeOvwPrd" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="advanceAccessOvw" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="advanceAccessOvwType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="advanceAccessOvwPrd" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="calcAdvanceAcc" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="cosStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="userReason" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cosStatusDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="cosLastActDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="pendingUserReason" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cosPendingStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="cosPendingStatusDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="reason" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="coReqPending" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cosQuantity" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="cosTrialEndDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="cosCurrency" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cosCurrencyPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cosDateBilled" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="directoryNumbers" type="{http://ericsson.com/services/ws_CIL_5/contractservicesread}directoryNumbersResponse" minOccurs="0"/>
 *         &lt;element name="ports" type="{http://ericsson.com/services/ws_CIL_5/contractservicesread}portsResponse" minOccurs="0"/>
 *         &lt;element name="cugMemberships" type="{http://ericsson.com/services/ws_CIL_5/contractservicesread}cugMembershipsResponse" minOccurs="0"/>
 *         &lt;element name="bsgConfiguration" type="{http://ericsson.com/services/ws_CIL_5/contractservicesread}bsgConfigurationResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "servicesListpartResponse", propOrder = {

})
@XmlRootElement(name = "servicesListpartResponse")
public class ServicesListpartResponse {

    protected Long spcode;
    protected String spcodePub;
    protected Long sncode;
    protected String sncodePub;
    protected Long profileId;
    protected BigInteger csPaymentConditionUsgInd;
    protected BigInteger csTypeOfControl;
    protected Long csPrepaidTpId;
    protected String csPrepaidTpIdPub;
    protected BigInteger csPaymentConditionOnetimeRec;
    protected String chargingSchedule;
    protected Boolean paramsInd;
    protected Double calcSub;
    protected Boolean indCharging;
    protected BigInteger chargeIntervalLength;
    protected BigInteger waitPeriodLength;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar indChargingValidTo;
    protected Double cosSubfeeOvw;
    protected String cosSubfeeOvwType;
    protected Double origAcc;
    protected Double calcAcc;
    protected Double origAccOvw;
    protected Boolean isInitialChargePeriod;
    protected Double cosAccfeeOvw;
    protected String cosAccfeeOvwType;
    protected BigInteger cosAccfeeOvwPrd;
    protected Double advanceAccessOvw;
    protected String advanceAccessOvwType;
    protected BigInteger advanceAccessOvwPrd;
    protected Double calcAdvanceAcc;
    protected BigInteger cosStatus;
    protected Long userReason;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar cosStatusDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar cosLastActDate;
    protected Long pendingUserReason;
    protected BigInteger cosPendingStatus;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar cosPendingStatusDate;
    protected BigInteger reason;
    protected Long coReqPending;
    protected BigInteger cosQuantity;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar cosTrialEndDate;
    protected Long cosCurrency;
    protected String cosCurrencyPub;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar cosDateBilled;
    protected DirectoryNumbersResponse directoryNumbers;
    protected PortsResponse ports;
    protected CugMembershipsResponse cugMemberships;
    protected BsgConfigurationResponse bsgConfiguration;

    /**
     * Obtient la valeur de la propri�t� spcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSpcode() {
        return spcode;
    }

    /**
     * D�finit la valeur de la propri�t� spcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSpcode(Long value) {
        this.spcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� spcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSpcodePub() {
        return spcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� spcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSpcodePub(String value) {
        this.spcodePub = value;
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
     * Obtient la valeur de la propri�t� csPaymentConditionUsgInd.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCsPaymentConditionUsgInd() {
        return csPaymentConditionUsgInd;
    }

    /**
     * D�finit la valeur de la propri�t� csPaymentConditionUsgInd.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCsPaymentConditionUsgInd(BigInteger value) {
        this.csPaymentConditionUsgInd = value;
    }

    /**
     * Obtient la valeur de la propri�t� csTypeOfControl.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCsTypeOfControl() {
        return csTypeOfControl;
    }

    /**
     * D�finit la valeur de la propri�t� csTypeOfControl.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCsTypeOfControl(BigInteger value) {
        this.csTypeOfControl = value;
    }

    /**
     * Obtient la valeur de la propri�t� csPrepaidTpId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsPrepaidTpId() {
        return csPrepaidTpId;
    }

    /**
     * D�finit la valeur de la propri�t� csPrepaidTpId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsPrepaidTpId(Long value) {
        this.csPrepaidTpId = value;
    }

    /**
     * Obtient la valeur de la propri�t� csPrepaidTpIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsPrepaidTpIdPub() {
        return csPrepaidTpIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� csPrepaidTpIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsPrepaidTpIdPub(String value) {
        this.csPrepaidTpIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csPaymentConditionOnetimeRec.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCsPaymentConditionOnetimeRec() {
        return csPaymentConditionOnetimeRec;
    }

    /**
     * D�finit la valeur de la propri�t� csPaymentConditionOnetimeRec.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCsPaymentConditionOnetimeRec(BigInteger value) {
        this.csPaymentConditionOnetimeRec = value;
    }

    /**
     * Obtient la valeur de la propri�t� chargingSchedule.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChargingSchedule() {
        return chargingSchedule;
    }

    /**
     * D�finit la valeur de la propri�t� chargingSchedule.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChargingSchedule(String value) {
        this.chargingSchedule = value;
    }

    /**
     * Obtient la valeur de la propri�t� paramsInd.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isParamsInd() {
        return paramsInd;
    }

    /**
     * D�finit la valeur de la propri�t� paramsInd.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setParamsInd(Boolean value) {
        this.paramsInd = value;
    }

    /**
     * Obtient la valeur de la propri�t� calcSub.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getCalcSub() {
        return calcSub;
    }

    /**
     * D�finit la valeur de la propri�t� calcSub.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setCalcSub(Double value) {
        this.calcSub = value;
    }

    /**
     * Obtient la valeur de la propri�t� indCharging.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isIndCharging() {
        return indCharging;
    }

    /**
     * D�finit la valeur de la propri�t� indCharging.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setIndCharging(Boolean value) {
        this.indCharging = value;
    }

    /**
     * Obtient la valeur de la propri�t� chargeIntervalLength.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getChargeIntervalLength() {
        return chargeIntervalLength;
    }

    /**
     * D�finit la valeur de la propri�t� chargeIntervalLength.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setChargeIntervalLength(BigInteger value) {
        this.chargeIntervalLength = value;
    }

    /**
     * Obtient la valeur de la propri�t� waitPeriodLength.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getWaitPeriodLength() {
        return waitPeriodLength;
    }

    /**
     * D�finit la valeur de la propri�t� waitPeriodLength.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setWaitPeriodLength(BigInteger value) {
        this.waitPeriodLength = value;
    }

    /**
     * Obtient la valeur de la propri�t� indChargingValidTo.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getIndChargingValidTo() {
        return indChargingValidTo;
    }

    /**
     * D�finit la valeur de la propri�t� indChargingValidTo.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setIndChargingValidTo(XMLGregorianCalendar value) {
        this.indChargingValidTo = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosSubfeeOvw.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getCosSubfeeOvw() {
        return cosSubfeeOvw;
    }

    /**
     * D�finit la valeur de la propri�t� cosSubfeeOvw.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setCosSubfeeOvw(Double value) {
        this.cosSubfeeOvw = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosSubfeeOvwType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCosSubfeeOvwType() {
        return cosSubfeeOvwType;
    }

    /**
     * D�finit la valeur de la propri�t� cosSubfeeOvwType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCosSubfeeOvwType(String value) {
        this.cosSubfeeOvwType = value;
    }

    /**
     * Obtient la valeur de la propri�t� origAcc.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getOrigAcc() {
        return origAcc;
    }

    /**
     * D�finit la valeur de la propri�t� origAcc.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setOrigAcc(Double value) {
        this.origAcc = value;
    }

    /**
     * Obtient la valeur de la propri�t� calcAcc.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getCalcAcc() {
        return calcAcc;
    }

    /**
     * D�finit la valeur de la propri�t� calcAcc.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setCalcAcc(Double value) {
        this.calcAcc = value;
    }

    /**
     * Obtient la valeur de la propri�t� origAccOvw.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getOrigAccOvw() {
        return origAccOvw;
    }

    /**
     * D�finit la valeur de la propri�t� origAccOvw.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setOrigAccOvw(Double value) {
        this.origAccOvw = value;
    }

    /**
     * Obtient la valeur de la propri�t� isInitialChargePeriod.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isIsInitialChargePeriod() {
        return isInitialChargePeriod;
    }

    /**
     * D�finit la valeur de la propri�t� isInitialChargePeriod.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setIsInitialChargePeriod(Boolean value) {
        this.isInitialChargePeriod = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosAccfeeOvw.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getCosAccfeeOvw() {
        return cosAccfeeOvw;
    }

    /**
     * D�finit la valeur de la propri�t� cosAccfeeOvw.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setCosAccfeeOvw(Double value) {
        this.cosAccfeeOvw = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosAccfeeOvwType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCosAccfeeOvwType() {
        return cosAccfeeOvwType;
    }

    /**
     * D�finit la valeur de la propri�t� cosAccfeeOvwType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCosAccfeeOvwType(String value) {
        this.cosAccfeeOvwType = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosAccfeeOvwPrd.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCosAccfeeOvwPrd() {
        return cosAccfeeOvwPrd;
    }

    /**
     * D�finit la valeur de la propri�t� cosAccfeeOvwPrd.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCosAccfeeOvwPrd(BigInteger value) {
        this.cosAccfeeOvwPrd = value;
    }

    /**
     * Obtient la valeur de la propri�t� advanceAccessOvw.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getAdvanceAccessOvw() {
        return advanceAccessOvw;
    }

    /**
     * D�finit la valeur de la propri�t� advanceAccessOvw.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setAdvanceAccessOvw(Double value) {
        this.advanceAccessOvw = value;
    }

    /**
     * Obtient la valeur de la propri�t� advanceAccessOvwType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdvanceAccessOvwType() {
        return advanceAccessOvwType;
    }

    /**
     * D�finit la valeur de la propri�t� advanceAccessOvwType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdvanceAccessOvwType(String value) {
        this.advanceAccessOvwType = value;
    }

    /**
     * Obtient la valeur de la propri�t� advanceAccessOvwPrd.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getAdvanceAccessOvwPrd() {
        return advanceAccessOvwPrd;
    }

    /**
     * D�finit la valeur de la propri�t� advanceAccessOvwPrd.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setAdvanceAccessOvwPrd(BigInteger value) {
        this.advanceAccessOvwPrd = value;
    }

    /**
     * Obtient la valeur de la propri�t� calcAdvanceAcc.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getCalcAdvanceAcc() {
        return calcAdvanceAcc;
    }

    /**
     * D�finit la valeur de la propri�t� calcAdvanceAcc.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setCalcAdvanceAcc(Double value) {
        this.calcAdvanceAcc = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosStatus.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCosStatus() {
        return cosStatus;
    }

    /**
     * D�finit la valeur de la propri�t� cosStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCosStatus(BigInteger value) {
        this.cosStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� userReason.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUserReason() {
        return userReason;
    }

    /**
     * D�finit la valeur de la propri�t� userReason.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUserReason(Long value) {
        this.userReason = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosStatusDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCosStatusDate() {
        return cosStatusDate;
    }

    /**
     * D�finit la valeur de la propri�t� cosStatusDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCosStatusDate(XMLGregorianCalendar value) {
        this.cosStatusDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosLastActDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCosLastActDate() {
        return cosLastActDate;
    }

    /**
     * D�finit la valeur de la propri�t� cosLastActDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCosLastActDate(XMLGregorianCalendar value) {
        this.cosLastActDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� pendingUserReason.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPendingUserReason() {
        return pendingUserReason;
    }

    /**
     * D�finit la valeur de la propri�t� pendingUserReason.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPendingUserReason(Long value) {
        this.pendingUserReason = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosPendingStatus.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCosPendingStatus() {
        return cosPendingStatus;
    }

    /**
     * D�finit la valeur de la propri�t� cosPendingStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCosPendingStatus(BigInteger value) {
        this.cosPendingStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosPendingStatusDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCosPendingStatusDate() {
        return cosPendingStatusDate;
    }

    /**
     * D�finit la valeur de la propri�t� cosPendingStatusDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCosPendingStatusDate(XMLGregorianCalendar value) {
        this.cosPendingStatusDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� reason.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getReason() {
        return reason;
    }

    /**
     * D�finit la valeur de la propri�t� reason.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setReason(BigInteger value) {
        this.reason = value;
    }

    /**
     * Obtient la valeur de la propri�t� coReqPending.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoReqPending() {
        return coReqPending;
    }

    /**
     * D�finit la valeur de la propri�t� coReqPending.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoReqPending(Long value) {
        this.coReqPending = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosQuantity.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCosQuantity() {
        return cosQuantity;
    }

    /**
     * D�finit la valeur de la propri�t� cosQuantity.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCosQuantity(BigInteger value) {
        this.cosQuantity = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosTrialEndDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCosTrialEndDate() {
        return cosTrialEndDate;
    }

    /**
     * D�finit la valeur de la propri�t� cosTrialEndDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCosTrialEndDate(XMLGregorianCalendar value) {
        this.cosTrialEndDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosCurrency.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCosCurrency() {
        return cosCurrency;
    }

    /**
     * D�finit la valeur de la propri�t� cosCurrency.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCosCurrency(Long value) {
        this.cosCurrency = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosCurrencyPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCosCurrencyPub() {
        return cosCurrencyPub;
    }

    /**
     * D�finit la valeur de la propri�t� cosCurrencyPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCosCurrencyPub(String value) {
        this.cosCurrencyPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� cosDateBilled.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCosDateBilled() {
        return cosDateBilled;
    }

    /**
     * D�finit la valeur de la propri�t� cosDateBilled.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCosDateBilled(XMLGregorianCalendar value) {
        this.cosDateBilled = value;
    }

    /**
     * Obtient la valeur de la propri�t� directoryNumbers.
     * 
     * @return
     *     possible object is
     *     {@link DirectoryNumbersResponse }
     *     
     */
    public DirectoryNumbersResponse getDirectoryNumbers() {
        return directoryNumbers;
    }

    /**
     * D�finit la valeur de la propri�t� directoryNumbers.
     * 
     * @param value
     *     allowed object is
     *     {@link DirectoryNumbersResponse }
     *     
     */
    public void setDirectoryNumbers(DirectoryNumbersResponse value) {
        this.directoryNumbers = value;
    }

    /**
     * Obtient la valeur de la propri�t� ports.
     * 
     * @return
     *     possible object is
     *     {@link PortsResponse }
     *     
     */
    public PortsResponse getPorts() {
        return ports;
    }

    /**
     * D�finit la valeur de la propri�t� ports.
     * 
     * @param value
     *     allowed object is
     *     {@link PortsResponse }
     *     
     */
    public void setPorts(PortsResponse value) {
        this.ports = value;
    }

    /**
     * Obtient la valeur de la propri�t� cugMemberships.
     * 
     * @return
     *     possible object is
     *     {@link CugMembershipsResponse }
     *     
     */
    public CugMembershipsResponse getCugMemberships() {
        return cugMemberships;
    }

    /**
     * D�finit la valeur de la propri�t� cugMemberships.
     * 
     * @param value
     *     allowed object is
     *     {@link CugMembershipsResponse }
     *     
     */
    public void setCugMemberships(CugMembershipsResponse value) {
        this.cugMemberships = value;
    }

    /**
     * Obtient la valeur de la propri�t� bsgConfiguration.
     * 
     * @return
     *     possible object is
     *     {@link BsgConfigurationResponse }
     *     
     */
    public BsgConfigurationResponse getBsgConfiguration() {
        return bsgConfiguration;
    }

    /**
     * D�finit la valeur de la propri�t� bsgConfiguration.
     * 
     * @param value
     *     allowed object is
     *     {@link BsgConfigurationResponse }
     *     
     */
    public void setBsgConfiguration(BsgConfigurationResponse value) {
        this.bsgConfiguration = value;
    }

}
