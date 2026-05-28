
package com.client.lib.ericsson.ws_cmi_5.contractprepaiddataread;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for contractPrepaidDataReadResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="contractPrepaidDataReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="prepaidProfileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ivrLangId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ivrLangIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pendingIvrLangId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="pendingIvrLangIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ivrBarringDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="activeExpDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="passiveExpDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="inactiveExpDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="clearanceExpDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="prepaidLcState" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="stateTrId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="eventId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="eventDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="wrngBeforeActiveExp" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="wrngBeforePassiveExp" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="trUserlastmod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pendingActiveExpDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="pendingPassiveExpDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="pendingInactiveExpDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="pendingClearanceExpDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="pendingPrepaidLcState" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="pendingStateTrId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="pendingTrEventId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="pendingTrEventDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="pendingTransactionId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="pendingWrngBeforeActiveExp" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="pendingWrngBeforePassiveExp" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="pendingTrUserlastmod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="activationStatusFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="negativeBarringFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="supervisionPeriodWarningActiveFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="serviceFeePeriodWarningActiveFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="supervisionPeriodExpiryFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="serviceFeePeriodExpiryFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractPrepaidDataReadResponse", propOrder = {

})
@XmlRootElement(name = "contractPrepaidDataReadResponse")
public class ContractPrepaidDataReadResponse extends WsReponse {

    protected Long coId;
    protected String coIdPub;
    protected Long prepaidProfileId;
    protected Long ivrLangId;
    protected String ivrLangIdPub;
    protected Long pendingIvrLangId;
    protected String pendingIvrLangIdPub;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar ivrBarringDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar activeExpDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar passiveExpDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar inactiveExpDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar clearanceExpDate;
    protected Long prepaidLcState;
    protected Long stateTrId;
    protected Long eventId;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar eventDate;
    protected Long transactionId;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar wrngBeforeActiveExp;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar wrngBeforePassiveExp;
    protected String trUserlastmod;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar pendingActiveExpDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar pendingPassiveExpDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar pendingInactiveExpDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar pendingClearanceExpDate;
    protected Long pendingPrepaidLcState;
    protected Long pendingStateTrId;
    protected Long pendingTrEventId;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar pendingTrEventDate;
    protected Long pendingTransactionId;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar pendingWrngBeforeActiveExp;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar pendingWrngBeforePassiveExp;
    protected String pendingTrUserlastmod;
    protected Boolean activationStatusFlag;
    protected Boolean negativeBarringFlag;
    protected Boolean supervisionPeriodWarningActiveFlag;
    protected Boolean serviceFeePeriodWarningActiveFlag;
    protected Boolean supervisionPeriodExpiryFlag;
    protected Boolean serviceFeePeriodExpiryFlag;

    /**
     * Gets the value of the coId property.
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
     * Sets the value of the coId property.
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
     * Gets the value of the coIdPub property.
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
     * Sets the value of the coIdPub property.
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
     * Gets the value of the prepaidProfileId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPrepaidProfileId() {
        return prepaidProfileId;
    }

    /**
     * Sets the value of the prepaidProfileId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPrepaidProfileId(Long value) {
        this.prepaidProfileId = value;
    }

    /**
     * Gets the value of the ivrLangId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getIvrLangId() {
        return ivrLangId;
    }

    /**
     * Sets the value of the ivrLangId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setIvrLangId(Long value) {
        this.ivrLangId = value;
    }

    /**
     * Gets the value of the ivrLangIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIvrLangIdPub() {
        return ivrLangIdPub;
    }

    /**
     * Sets the value of the ivrLangIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIvrLangIdPub(String value) {
        this.ivrLangIdPub = value;
    }

    /**
     * Gets the value of the pendingIvrLangId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPendingIvrLangId() {
        return pendingIvrLangId;
    }

    /**
     * Sets the value of the pendingIvrLangId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPendingIvrLangId(Long value) {
        this.pendingIvrLangId = value;
    }

    /**
     * Gets the value of the pendingIvrLangIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPendingIvrLangIdPub() {
        return pendingIvrLangIdPub;
    }

    /**
     * Sets the value of the pendingIvrLangIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPendingIvrLangIdPub(String value) {
        this.pendingIvrLangIdPub = value;
    }

    /**
     * Gets the value of the ivrBarringDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getIvrBarringDate() {
        return ivrBarringDate;
    }

    /**
     * Sets the value of the ivrBarringDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setIvrBarringDate(XMLGregorianCalendar value) {
        this.ivrBarringDate = value;
    }

    /**
     * Gets the value of the activeExpDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getActiveExpDate() {
        return activeExpDate;
    }

    /**
     * Sets the value of the activeExpDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setActiveExpDate(XMLGregorianCalendar value) {
        this.activeExpDate = value;
    }

    /**
     * Gets the value of the passiveExpDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPassiveExpDate() {
        return passiveExpDate;
    }

    /**
     * Sets the value of the passiveExpDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPassiveExpDate(XMLGregorianCalendar value) {
        this.passiveExpDate = value;
    }

    /**
     * Gets the value of the inactiveExpDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getInactiveExpDate() {
        return inactiveExpDate;
    }

    /**
     * Sets the value of the inactiveExpDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setInactiveExpDate(XMLGregorianCalendar value) {
        this.inactiveExpDate = value;
    }

    /**
     * Gets the value of the clearanceExpDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getClearanceExpDate() {
        return clearanceExpDate;
    }

    /**
     * Sets the value of the clearanceExpDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setClearanceExpDate(XMLGregorianCalendar value) {
        this.clearanceExpDate = value;
    }

    /**
     * Gets the value of the prepaidLcState property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPrepaidLcState() {
        return prepaidLcState;
    }

    /**
     * Sets the value of the prepaidLcState property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPrepaidLcState(Long value) {
        this.prepaidLcState = value;
    }

    /**
     * Gets the value of the stateTrId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getStateTrId() {
        return stateTrId;
    }

    /**
     * Sets the value of the stateTrId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setStateTrId(Long value) {
        this.stateTrId = value;
    }

    /**
     * Gets the value of the eventId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getEventId() {
        return eventId;
    }

    /**
     * Sets the value of the eventId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setEventId(Long value) {
        this.eventId = value;
    }

    /**
     * Gets the value of the eventDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEventDate() {
        return eventDate;
    }

    /**
     * Sets the value of the eventDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEventDate(XMLGregorianCalendar value) {
        this.eventDate = value;
    }

    /**
     * Gets the value of the transactionId property.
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
     * Sets the value of the transactionId property.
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
     * Gets the value of the wrngBeforeActiveExp property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getWrngBeforeActiveExp() {
        return wrngBeforeActiveExp;
    }

    /**
     * Sets the value of the wrngBeforeActiveExp property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setWrngBeforeActiveExp(XMLGregorianCalendar value) {
        this.wrngBeforeActiveExp = value;
    }

    /**
     * Gets the value of the wrngBeforePassiveExp property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getWrngBeforePassiveExp() {
        return wrngBeforePassiveExp;
    }

    /**
     * Sets the value of the wrngBeforePassiveExp property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setWrngBeforePassiveExp(XMLGregorianCalendar value) {
        this.wrngBeforePassiveExp = value;
    }

    /**
     * Gets the value of the trUserlastmod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrUserlastmod() {
        return trUserlastmod;
    }

    /**
     * Sets the value of the trUserlastmod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrUserlastmod(String value) {
        this.trUserlastmod = value;
    }

    /**
     * Gets the value of the pendingActiveExpDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPendingActiveExpDate() {
        return pendingActiveExpDate;
    }

    /**
     * Sets the value of the pendingActiveExpDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPendingActiveExpDate(XMLGregorianCalendar value) {
        this.pendingActiveExpDate = value;
    }

    /**
     * Gets the value of the pendingPassiveExpDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPendingPassiveExpDate() {
        return pendingPassiveExpDate;
    }

    /**
     * Sets the value of the pendingPassiveExpDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPendingPassiveExpDate(XMLGregorianCalendar value) {
        this.pendingPassiveExpDate = value;
    }

    /**
     * Gets the value of the pendingInactiveExpDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPendingInactiveExpDate() {
        return pendingInactiveExpDate;
    }

    /**
     * Sets the value of the pendingInactiveExpDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPendingInactiveExpDate(XMLGregorianCalendar value) {
        this.pendingInactiveExpDate = value;
    }

    /**
     * Gets the value of the pendingClearanceExpDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPendingClearanceExpDate() {
        return pendingClearanceExpDate;
    }

    /**
     * Sets the value of the pendingClearanceExpDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPendingClearanceExpDate(XMLGregorianCalendar value) {
        this.pendingClearanceExpDate = value;
    }

    /**
     * Gets the value of the pendingPrepaidLcState property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPendingPrepaidLcState() {
        return pendingPrepaidLcState;
    }

    /**
     * Sets the value of the pendingPrepaidLcState property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPendingPrepaidLcState(Long value) {
        this.pendingPrepaidLcState = value;
    }

    /**
     * Gets the value of the pendingStateTrId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPendingStateTrId() {
        return pendingStateTrId;
    }

    /**
     * Sets the value of the pendingStateTrId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPendingStateTrId(Long value) {
        this.pendingStateTrId = value;
    }

    /**
     * Gets the value of the pendingTrEventId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPendingTrEventId() {
        return pendingTrEventId;
    }

    /**
     * Sets the value of the pendingTrEventId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPendingTrEventId(Long value) {
        this.pendingTrEventId = value;
    }

    /**
     * Gets the value of the pendingTrEventDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPendingTrEventDate() {
        return pendingTrEventDate;
    }

    /**
     * Sets the value of the pendingTrEventDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPendingTrEventDate(XMLGregorianCalendar value) {
        this.pendingTrEventDate = value;
    }

    /**
     * Gets the value of the pendingTransactionId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPendingTransactionId() {
        return pendingTransactionId;
    }

    /**
     * Sets the value of the pendingTransactionId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPendingTransactionId(Long value) {
        this.pendingTransactionId = value;
    }

    /**
     * Gets the value of the pendingWrngBeforeActiveExp property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPendingWrngBeforeActiveExp() {
        return pendingWrngBeforeActiveExp;
    }

    /**
     * Sets the value of the pendingWrngBeforeActiveExp property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPendingWrngBeforeActiveExp(XMLGregorianCalendar value) {
        this.pendingWrngBeforeActiveExp = value;
    }

    /**
     * Gets the value of the pendingWrngBeforePassiveExp property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPendingWrngBeforePassiveExp() {
        return pendingWrngBeforePassiveExp;
    }

    /**
     * Sets the value of the pendingWrngBeforePassiveExp property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPendingWrngBeforePassiveExp(XMLGregorianCalendar value) {
        this.pendingWrngBeforePassiveExp = value;
    }

    /**
     * Gets the value of the pendingTrUserlastmod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPendingTrUserlastmod() {
        return pendingTrUserlastmod;
    }

    /**
     * Sets the value of the pendingTrUserlastmod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPendingTrUserlastmod(String value) {
        this.pendingTrUserlastmod = value;
    }

    /**
     * Gets the value of the activationStatusFlag property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isActivationStatusFlag() {
        return activationStatusFlag;
    }

    /**
     * Sets the value of the activationStatusFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setActivationStatusFlag(Boolean value) {
        this.activationStatusFlag = value;
    }

    /**
     * Gets the value of the negativeBarringFlag property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isNegativeBarringFlag() {
        return negativeBarringFlag;
    }

    /**
     * Sets the value of the negativeBarringFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setNegativeBarringFlag(Boolean value) {
        this.negativeBarringFlag = value;
    }

    /**
     * Gets the value of the supervisionPeriodWarningActiveFlag property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isSupervisionPeriodWarningActiveFlag() {
        return supervisionPeriodWarningActiveFlag;
    }

    /**
     * Sets the value of the supervisionPeriodWarningActiveFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setSupervisionPeriodWarningActiveFlag(Boolean value) {
        this.supervisionPeriodWarningActiveFlag = value;
    }

    /**
     * Gets the value of the serviceFeePeriodWarningActiveFlag property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isServiceFeePeriodWarningActiveFlag() {
        return serviceFeePeriodWarningActiveFlag;
    }

    /**
     * Sets the value of the serviceFeePeriodWarningActiveFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setServiceFeePeriodWarningActiveFlag(Boolean value) {
        this.serviceFeePeriodWarningActiveFlag = value;
    }

    /**
     * Gets the value of the supervisionPeriodExpiryFlag property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isSupervisionPeriodExpiryFlag() {
        return supervisionPeriodExpiryFlag;
    }

    /**
     * Sets the value of the supervisionPeriodExpiryFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setSupervisionPeriodExpiryFlag(Boolean value) {
        this.supervisionPeriodExpiryFlag = value;
    }

    /**
     * Gets the value of the serviceFeePeriodExpiryFlag property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isServiceFeePeriodExpiryFlag() {
        return serviceFeePeriodExpiryFlag;
    }

    /**
     * Sets the value of the serviceFeePeriodExpiryFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setServiceFeePeriodExpiryFlag(Boolean value) {
        this.serviceFeePeriodExpiryFlag = value;
    }

    @Override
    public String toString() {
        return "ContractPrepaidDataReadResponse{" +
                "coId=" + coId +
                ", coIdPub='" + coIdPub + '\'' +
                ", prepaidProfileId=" + prepaidProfileId +
                ", ivrLangId=" + ivrLangId +
                ", ivrLangIdPub='" + ivrLangIdPub + '\'' +
                ", pendingIvrLangId=" + pendingIvrLangId +
                ", pendingIvrLangIdPub='" + pendingIvrLangIdPub + '\'' +
                ", ivrBarringDate=" + ivrBarringDate +
                ", activeExpDate=" + activeExpDate +
                ", passiveExpDate=" + passiveExpDate +
                ", inactiveExpDate=" + inactiveExpDate +
                ", clearanceExpDate=" + clearanceExpDate +
                ", prepaidLcState=" + prepaidLcState +
                ", stateTrId=" + stateTrId +
                ", eventId=" + eventId +
                ", eventDate=" + eventDate +
                ", transactionId=" + transactionId +
                ", wrngBeforeActiveExp=" + wrngBeforeActiveExp +
                ", wrngBeforePassiveExp=" + wrngBeforePassiveExp +
                ", trUserlastmod='" + trUserlastmod + '\'' +
                ", pendingActiveExpDate=" + pendingActiveExpDate +
                ", pendingPassiveExpDate=" + pendingPassiveExpDate +
                ", pendingInactiveExpDate=" + pendingInactiveExpDate +
                ", pendingClearanceExpDate=" + pendingClearanceExpDate +
                ", pendingPrepaidLcState=" + pendingPrepaidLcState +
                ", pendingStateTrId=" + pendingStateTrId +
                ", pendingTrEventId=" + pendingTrEventId +
                ", pendingTrEventDate=" + pendingTrEventDate +
                ", pendingTransactionId=" + pendingTransactionId +
                ", pendingWrngBeforeActiveExp=" + pendingWrngBeforeActiveExp +
                ", pendingWrngBeforePassiveExp=" + pendingWrngBeforePassiveExp +
                ", pendingTrUserlastmod='" + pendingTrUserlastmod + '\'' +
                ", activationStatusFlag=" + activationStatusFlag +
                ", negativeBarringFlag=" + negativeBarringFlag +
                ", supervisionPeriodWarningActiveFlag=" + supervisionPeriodWarningActiveFlag +
                ", serviceFeePeriodWarningActiveFlag=" + serviceFeePeriodWarningActiveFlag +
                ", supervisionPeriodExpiryFlag=" + supervisionPeriodExpiryFlag +
                ", serviceFeePeriodExpiryFlag=" + serviceFeePeriodExpiryFlag +
                '}';
    }
}
