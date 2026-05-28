//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.29 � 02:26:20 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractserviceswrite;

import java.math.BigInteger;
import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour servicesListpartRequest complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="servicesListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="spcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="spcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="extServiceId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="extServiceIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="opAssistedAction" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="profileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cosPendingStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="userReason" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cosPendingStatusDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="cosSubfeeOvw" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="cosSubfeeOvwType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cosAccfeeOvwValidFrom" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="cosAccfeeOvw" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="cosAccfeeOvwType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cosAccfeeOvwPrd" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="cosQuantity" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="cosTrialEndDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="advanceAccessOvw" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="advanceAccessOvwType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="advanceAccessOvwPrd" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="cugAction" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cugMemberships" type="{http://ericsson.com/services/ws_CIL_5/contractserviceswrite}cugMembershipsRequest" minOccurs="0"/>
 *         &lt;element name="bsgConfiguration" type="{http://ericsson.com/services/ws_CIL_5/contractserviceswrite}bsgConfigurationRequest" minOccurs="0"/>
 *         &lt;element name="csPaymentConditionUsgInd" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csPrepaidTpId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csPrepaidTpIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csTypeOfControl" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csPaymentConditionOnetimeRec" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="chargingSchedule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="indCharging" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="chargeIntervalLength" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="waitPeriodLength" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="indChargingValidTo" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "servicesListpartRequest", propOrder = {

})
@XmlRootElement(name = "servicesListpartRequest")
public class ServicesListpartRequest {

    protected Long sncode;
    protected String sncodePub;
    protected Long spcode;
    protected String spcodePub;
    protected Long extServiceId;
    protected String extServiceIdPub;
    protected String opAssistedAction;
    protected Long profileId;
    protected BigInteger cosPendingStatus;
    protected Long userReason;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar cosPendingStatusDate;
    protected Double cosSubfeeOvw;
    protected String cosSubfeeOvwType;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar cosAccfeeOvwValidFrom;
    protected Double cosAccfeeOvw;
    protected String cosAccfeeOvwType;
    protected BigInteger cosAccfeeOvwPrd;
    protected BigInteger cosQuantity;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar cosTrialEndDate;
    protected Double advanceAccessOvw;
    protected String advanceAccessOvwType;
    protected BigInteger advanceAccessOvwPrd;
    protected String cugAction;
    protected CugMembershipsRequest cugMemberships;
    protected BsgConfigurationRequest bsgConfiguration;
    protected BigInteger csPaymentConditionUsgInd;
    protected Long csPrepaidTpId;
    protected String csPrepaidTpIdPub;
    protected BigInteger csTypeOfControl;
    protected BigInteger csPaymentConditionOnetimeRec;
    protected String chargingSchedule;
    protected Boolean indCharging;
    protected BigInteger chargeIntervalLength;
    protected BigInteger waitPeriodLength;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar indChargingValidTo;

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
     * Obtient la valeur de la propri�t� extServiceId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getExtServiceId() {
        return extServiceId;
    }

    /**
     * D�finit la valeur de la propri�t� extServiceId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setExtServiceId(Long value) {
        this.extServiceId = value;
    }

    /**
     * Obtient la valeur de la propri�t� extServiceIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExtServiceIdPub() {
        return extServiceIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� extServiceIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExtServiceIdPub(String value) {
        this.extServiceIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� opAssistedAction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOpAssistedAction() {
        return opAssistedAction;
    }

    /**
     * D�finit la valeur de la propri�t� opAssistedAction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOpAssistedAction(String value) {
        this.opAssistedAction = value;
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
     * Obtient la valeur de la propri�t� cosAccfeeOvwValidFrom.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCosAccfeeOvwValidFrom() {
        return cosAccfeeOvwValidFrom;
    }

    /**
     * D�finit la valeur de la propri�t� cosAccfeeOvwValidFrom.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCosAccfeeOvwValidFrom(XMLGregorianCalendar value) {
        this.cosAccfeeOvwValidFrom = value;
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
     * Obtient la valeur de la propri�t� cugAction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCugAction() {
        return cugAction;
    }

    /**
     * D�finit la valeur de la propri�t� cugAction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCugAction(String value) {
        this.cugAction = value;
    }

    /**
     * Obtient la valeur de la propri�t� cugMemberships.
     * 
     * @return
     *     possible object is
     *     {@link CugMembershipsRequest }
     *     
     */
    public CugMembershipsRequest getCugMemberships() {
        return cugMemberships;
    }

    /**
     * D�finit la valeur de la propri�t� cugMemberships.
     * 
     * @param value
     *     allowed object is
     *     {@link CugMembershipsRequest }
     *     
     */
    public void setCugMemberships(CugMembershipsRequest value) {
        this.cugMemberships = value;
    }

    /**
     * Obtient la valeur de la propri�t� bsgConfiguration.
     * 
     * @return
     *     possible object is
     *     {@link BsgConfigurationRequest }
     *     
     */
    public BsgConfigurationRequest getBsgConfiguration() {
        return bsgConfiguration;
    }

    /**
     * D�finit la valeur de la propri�t� bsgConfiguration.
     * 
     * @param value
     *     allowed object is
     *     {@link BsgConfigurationRequest }
     *     
     */
    public void setBsgConfiguration(BsgConfigurationRequest value) {
        this.bsgConfiguration = value;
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


    @Override
    public String toString() {
        return "ServicesListpartRequest{" +
                "sncode=" + sncode +
                ", spcode=" + spcode +
                ", cosPendingStatus=" + cosPendingStatus +
                ", userReason=" + userReason +
                '}';
    }
}
