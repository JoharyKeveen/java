
package com.client.lib.ericsson.ws_cmi_5.contractwrite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigInteger;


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
 *         &lt;element name="accPackId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="commonRefData" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="coTrialStartDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="homeBidGroupId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="foreignBidGroupId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="coTrialEndDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="dealerId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="dealerIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="coArchive" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="coOpDir" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="coPstnDir" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="coStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *         &lt;element name="reason" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="reasonShdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="validFrom" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="coDevRetention" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *         &lt;element name="coDevRetentions" type="{http://ericsson.com/services/ws_CMI_5/contractwrite}coDevRetentionsRequest" minOccurs="0"/&gt;
 *         &lt;element name="coDnRetention" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *         &lt;element name="coPortRetention" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *         &lt;element name="anPackageId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="anPackageIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="altRpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="altRpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="coNonexplServPaymentType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="preratedTapRp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="coSignedDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="currencyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="currencyIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="callDetail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="userinstallationAdr" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="bmId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="bmIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="notificationMediumId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="notificationMediumIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="chargingPeriodAdjustmentReference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="coEquipmentStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="earliestEndDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="portingRequestId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="ivrBarringDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="ivrLangId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="ivrLangIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="instanceId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="instanceIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="requestIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="effectiveDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="sdpId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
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

    protected Long accPackId;
    protected Boolean commonRefData;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar coTrialStartDate;
    protected Long homeBidGroupId;
    protected Long foreignBidGroupId;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar coTrialEndDate;
    protected Long dealerId;
    protected String dealerIdPub;
    protected String description;
    protected Boolean coArchive;
    protected Boolean coOpDir;
    protected Boolean coPstnDir;
    protected BigInteger coStatus;
    protected Long reason;
    protected String reasonShdes;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar validFrom;
    protected BigInteger coDevRetention;
    protected CoDevRetentionsRequest coDevRetentions;
    protected BigInteger coDnRetention;
    protected BigInteger coPortRetention;
    protected Long anPackageId;
    protected String anPackageIdPub;
    protected Long altRpcode;
    protected String altRpcodePub;
    protected String coNonexplServPaymentType;
    protected Boolean preratedTapRp;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar coSignedDate;
    protected Long currencyId;
    protected String currencyIdPub;
    protected Long coId;
    protected String coIdPub;
    protected String callDetail;
    protected Boolean userinstallationAdr;
    protected Long bmId;
    protected String bmIdPub;
    protected Long notificationMediumId;
    protected String notificationMediumIdPub;
    protected String chargingPeriodAdjustmentReference;
    protected String coEquipmentStatus;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar earliestEndDate;
    protected Long portingRequestId;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar ivrBarringDate;
    protected Long ivrLangId;
    protected String ivrLangIdPub;
    protected Long instanceId;
    protected String instanceIdPub;
    protected String requestIdPub;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar effectiveDate;
    protected Long sdpId;;

    /**
     * Obtient la valeur de la propriété accPackId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAccPackId() {
        return accPackId;
    }

    /**
     * Définit la valeur de la propriété accPackId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAccPackId(Long value) {
        this.accPackId = value;
    }

    /**
     * Obtient la valeur de la propriété commonRefData.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCommonRefData() {
        return commonRefData;
    }

    /**
     * Définit la valeur de la propriété commonRefData.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCommonRefData(Boolean value) {
        this.commonRefData = value;
    }

    /**
     * Obtient la valeur de la propriété coTrialStartDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCoTrialStartDate() {
        return coTrialStartDate;
    }

    /**
     * Définit la valeur de la propriété coTrialStartDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCoTrialStartDate(XMLGregorianCalendar value) {
        this.coTrialStartDate = value;
    }

    /**
     * Obtient la valeur de la propriété homeBidGroupId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHomeBidGroupId() {
        return homeBidGroupId;
    }

    /**
     * Définit la valeur de la propriété homeBidGroupId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHomeBidGroupId(Long value) {
        this.homeBidGroupId = value;
    }

    /**
     * Obtient la valeur de la propriété foreignBidGroupId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getForeignBidGroupId() {
        return foreignBidGroupId;
    }

    /**
     * Définit la valeur de la propriété foreignBidGroupId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setForeignBidGroupId(Long value) {
        this.foreignBidGroupId = value;
    }

    /**
     * Obtient la valeur de la propriété coTrialEndDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCoTrialEndDate() {
        return coTrialEndDate;
    }

    /**
     * Définit la valeur de la propriété coTrialEndDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCoTrialEndDate(XMLGregorianCalendar value) {
        this.coTrialEndDate = value;
    }

    /**
     * Obtient la valeur de la propriété dealerId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDealerId() {
        return dealerId;
    }

    /**
     * Définit la valeur de la propriété dealerId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDealerId(Long value) {
        this.dealerId = value;
    }

    /**
     * Obtient la valeur de la propriété dealerIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDealerIdPub() {
        return dealerIdPub;
    }

    /**
     * Définit la valeur de la propriété dealerIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDealerIdPub(String value) {
        this.dealerIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété description.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Définit la valeur de la propriété description.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Obtient la valeur de la propriété coArchive.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCoArchive() {
        return coArchive;
    }

    /**
     * Définit la valeur de la propriété coArchive.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCoArchive(Boolean value) {
        this.coArchive = value;
    }

    /**
     * Obtient la valeur de la propriété coOpDir.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCoOpDir() {
        return coOpDir;
    }

    /**
     * Définit la valeur de la propriété coOpDir.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCoOpDir(Boolean value) {
        this.coOpDir = value;
    }

    /**
     * Obtient la valeur de la propriété coPstnDir.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCoPstnDir() {
        return coPstnDir;
    }

    /**
     * Définit la valeur de la propriété coPstnDir.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCoPstnDir(Boolean value) {
        this.coPstnDir = value;
    }

    /**
     * Obtient la valeur de la propriété coStatus.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCoStatus() {
        return coStatus;
    }

    /**
     * Définit la valeur de la propriété coStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCoStatus(BigInteger value) {
        this.coStatus = value;
    }

    /**
     * Obtient la valeur de la propriété reason.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getReason() {
        return reason;
    }

    /**
     * Définit la valeur de la propriété reason.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setReason(Long value) {
        this.reason = value;
    }

    /**
     * Obtient la valeur de la propriété reasonShdes.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReasonShdes() {
        return reasonShdes;
    }

    /**
     * Définit la valeur de la propriété reasonShdes.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReasonShdes(String value) {
        this.reasonShdes = value;
    }

    /**
     * Obtient la valeur de la propriété validFrom.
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
     * Définit la valeur de la propriété validFrom.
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
     * Obtient la valeur de la propriété coDevRetention.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCoDevRetention() {
        return coDevRetention;
    }

    /**
     * Définit la valeur de la propriété coDevRetention.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCoDevRetention(BigInteger value) {
        this.coDevRetention = value;
    }

    /**
     * Obtient la valeur de la propriété coDevRetentions.
     * 
     * @return
     *     possible object is
     *     {@link CoDevRetentionsRequest }
     *     
     */
    public CoDevRetentionsRequest getCoDevRetentions() {
        return coDevRetentions;
    }

    /**
     * Définit la valeur de la propriété coDevRetentions.
     * 
     * @param value
     *     allowed object is
     *     {@link CoDevRetentionsRequest }
     *     
     */
    public void setCoDevRetentions(CoDevRetentionsRequest value) {
        this.coDevRetentions = value;
    }

    /**
     * Obtient la valeur de la propriété coDnRetention.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCoDnRetention() {
        return coDnRetention;
    }

    /**
     * Définit la valeur de la propriété coDnRetention.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCoDnRetention(BigInteger value) {
        this.coDnRetention = value;
    }

    /**
     * Obtient la valeur de la propriété coPortRetention.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCoPortRetention() {
        return coPortRetention;
    }

    /**
     * Définit la valeur de la propriété coPortRetention.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCoPortRetention(BigInteger value) {
        this.coPortRetention = value;
    }

    /**
     * Obtient la valeur de la propriété anPackageId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAnPackageId() {
        return anPackageId;
    }

    /**
     * Définit la valeur de la propriété anPackageId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAnPackageId(Long value) {
        this.anPackageId = value;
    }

    /**
     * Obtient la valeur de la propriété anPackageIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAnPackageIdPub() {
        return anPackageIdPub;
    }

    /**
     * Définit la valeur de la propriété anPackageIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAnPackageIdPub(String value) {
        this.anPackageIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété altRpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAltRpcode() {
        return altRpcode;
    }

    /**
     * Définit la valeur de la propriété altRpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAltRpcode(Long value) {
        this.altRpcode = value;
    }

    /**
     * Obtient la valeur de la propriété altRpcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAltRpcodePub() {
        return altRpcodePub;
    }

    /**
     * Définit la valeur de la propriété altRpcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAltRpcodePub(String value) {
        this.altRpcodePub = value;
    }

    /**
     * Obtient la valeur de la propriété coNonexplServPaymentType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoNonexplServPaymentType() {
        return coNonexplServPaymentType;
    }

    /**
     * Définit la valeur de la propriété coNonexplServPaymentType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoNonexplServPaymentType(String value) {
        this.coNonexplServPaymentType = value;
    }

    /**
     * Obtient la valeur de la propriété preratedTapRp.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isPreratedTapRp() {
        return preratedTapRp;
    }

    /**
     * Définit la valeur de la propriété preratedTapRp.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setPreratedTapRp(Boolean value) {
        this.preratedTapRp = value;
    }

    /**
     * Obtient la valeur de la propriété coSignedDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCoSignedDate() {
        return coSignedDate;
    }

    /**
     * Définit la valeur de la propriété coSignedDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCoSignedDate(XMLGregorianCalendar value) {
        this.coSignedDate = value;
    }

    /**
     * Obtient la valeur de la propriété currencyId.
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
     * Définit la valeur de la propriété currencyId.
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
     * Obtient la valeur de la propriété currencyIdPub.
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
     * Définit la valeur de la propriété currencyIdPub.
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
     * Obtient la valeur de la propriété coId.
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
     * Définit la valeur de la propriété coId.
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
     * Obtient la valeur de la propriété coIdPub.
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
     * Définit la valeur de la propriété coIdPub.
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
     * Obtient la valeur de la propriété callDetail.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCallDetail() {
        return callDetail;
    }

    /**
     * Définit la valeur de la propriété callDetail.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCallDetail(String value) {
        this.callDetail = value;
    }

    /**
     * Obtient la valeur de la propriété userinstallationAdr.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isUserinstallationAdr() {
        return userinstallationAdr;
    }

    /**
     * Définit la valeur de la propriété userinstallationAdr.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setUserinstallationAdr(Boolean value) {
        this.userinstallationAdr = value;
    }

    /**
     * Obtient la valeur de la propriété bmId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBmId() {
        return bmId;
    }

    /**
     * Définit la valeur de la propriété bmId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBmId(Long value) {
        this.bmId = value;
    }

    /**
     * Obtient la valeur de la propriété bmIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBmIdPub() {
        return bmIdPub;
    }

    /**
     * Définit la valeur de la propriété bmIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBmIdPub(String value) {
        this.bmIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété notificationMediumId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getNotificationMediumId() {
        return notificationMediumId;
    }

    /**
     * Définit la valeur de la propriété notificationMediumId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setNotificationMediumId(Long value) {
        this.notificationMediumId = value;
    }

    /**
     * Obtient la valeur de la propriété notificationMediumIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNotificationMediumIdPub() {
        return notificationMediumIdPub;
    }

    /**
     * Définit la valeur de la propriété notificationMediumIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNotificationMediumIdPub(String value) {
        this.notificationMediumIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété chargingPeriodAdjustmentReference.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChargingPeriodAdjustmentReference() {
        return chargingPeriodAdjustmentReference;
    }

    /**
     * Définit la valeur de la propriété chargingPeriodAdjustmentReference.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChargingPeriodAdjustmentReference(String value) {
        this.chargingPeriodAdjustmentReference = value;
    }

    /**
     * Obtient la valeur de la propriété coEquipmentStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoEquipmentStatus() {
        return coEquipmentStatus;
    }

    /**
     * Définit la valeur de la propriété coEquipmentStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoEquipmentStatus(String value) {
        this.coEquipmentStatus = value;
    }

    /**
     * Obtient la valeur de la propriété earliestEndDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEarliestEndDate() {
        return earliestEndDate;
    }

    /**
     * Définit la valeur de la propriété earliestEndDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEarliestEndDate(XMLGregorianCalendar value) {
        this.earliestEndDate = value;
    }

    /**
     * Obtient la valeur de la propriété portingRequestId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPortingRequestId() {
        return portingRequestId;
    }

    /**
     * Définit la valeur de la propriété portingRequestId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPortingRequestId(Long value) {
        this.portingRequestId = value;
    }

    /**
     * Obtient la valeur de la propriété ivrBarringDate.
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
     * Définit la valeur de la propriété ivrBarringDate.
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
     * Obtient la valeur de la propriété ivrLangId.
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
     * Définit la valeur de la propriété ivrLangId.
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
     * Obtient la valeur de la propriété ivrLangIdPub.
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
     * Définit la valeur de la propriété ivrLangIdPub.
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
     * Obtient la valeur de la propriété instanceId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getInstanceId() {
        return instanceId;
    }

    /**
     * Définit la valeur de la propriété instanceId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setInstanceId(Long value) {
        this.instanceId = value;
    }

    /**
     * Obtient la valeur de la propriété instanceIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInstanceIdPub() {
        return instanceIdPub;
    }

    /**
     * Définit la valeur de la propriété instanceIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInstanceIdPub(String value) {
        this.instanceIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété requestIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRequestIdPub() {
        return requestIdPub;
    }

    /**
     * Définit la valeur de la propriété requestIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRequestIdPub(String value) {
        this.requestIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété effectiveDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEffectiveDate() {
        return effectiveDate;
    }

    /**
     * Définit la valeur de la propriété effectiveDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEffectiveDate(XMLGregorianCalendar value) {
        this.effectiveDate = value;
    }

    /**
     * Obtient la valeur de la propriété sdpId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSdpId() {
        return sdpId;
    }

    /**
     * Définit la valeur de la propriété sdpId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSdpId(Long value) {
        this.sdpId = value;
    }

}
