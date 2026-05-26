
package api.cms.domain.ContractWrite;

import java.math.BigInteger;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * &lt;p&gt;Classe Java pour inputAttributes complex type.
 * 
 * &lt;p&gt;Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="inputAttributes"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;all&amp;gt;
 *         &amp;lt;element name="accPackId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="commonRefData" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coTrialStartDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="homeBidGroupId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="foreignBidGroupId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coTrialEndDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="dealerId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="dealerIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coArchive" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coOpDir" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coPstnDir" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="reason" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="reasonShdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="validFrom" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coDevRetention" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coDevRetentions" type="{http://ericsson.com/services/ws_CMI_5/contractwrite}coDevRetentionsRequest" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coDnRetention" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coPortRetention" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="anPackageId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="anPackageIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="altRpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="altRpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coNonexplServPaymentType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="preratedTapRp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coSignedDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="currencyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="currencyIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="callDetail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="userinstallationAdr" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="bmId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="bmIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="notificationMediumId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="notificationMediumIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="chargingPeriodAdjustmentReference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coEquipmentStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="earliestEndDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="portingRequestId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="ivrBarringDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="ivrLangId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="ivrLangIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="instanceId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="instanceIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="requestIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="effectiveDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="sdpId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *       &amp;lt;/all&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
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
    protected Long sdpId;

    /**
     * Obtient la valeur de la propri�t� accPackId.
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
     * D�finit la valeur de la propri�t� accPackId.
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
     * Obtient la valeur de la propri�t� commonRefData.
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
     * D�finit la valeur de la propri�t� commonRefData.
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
     * Obtient la valeur de la propri�t� coTrialStartDate.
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
     * D�finit la valeur de la propri�t� coTrialStartDate.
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
     * Obtient la valeur de la propri�t� homeBidGroupId.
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
     * D�finit la valeur de la propri�t� homeBidGroupId.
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
     * Obtient la valeur de la propri�t� foreignBidGroupId.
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
     * D�finit la valeur de la propri�t� foreignBidGroupId.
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
     * Obtient la valeur de la propri�t� coTrialEndDate.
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
     * D�finit la valeur de la propri�t� coTrialEndDate.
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
     * Obtient la valeur de la propri�t� dealerId.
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
     * D�finit la valeur de la propri�t� dealerId.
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
     * Obtient la valeur de la propri�t� dealerIdPub.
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
     * D�finit la valeur de la propri�t� dealerIdPub.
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
     * Obtient la valeur de la propri�t� description.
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
     * D�finit la valeur de la propri�t� description.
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
     * Obtient la valeur de la propri�t� coArchive.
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
     * D�finit la valeur de la propri�t� coArchive.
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
     * Obtient la valeur de la propri�t� coOpDir.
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
     * D�finit la valeur de la propri�t� coOpDir.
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
     * Obtient la valeur de la propri�t� coPstnDir.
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
     * D�finit la valeur de la propri�t� coPstnDir.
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
     * Obtient la valeur de la propri�t� coStatus.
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
     * D�finit la valeur de la propri�t� coStatus.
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
     * Obtient la valeur de la propri�t� reason.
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
     * D�finit la valeur de la propri�t� reason.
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
     * Obtient la valeur de la propri�t� reasonShdes.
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
     * D�finit la valeur de la propri�t� reasonShdes.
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
     * Obtient la valeur de la propri�t� coDevRetention.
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
     * D�finit la valeur de la propri�t� coDevRetention.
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
     * Obtient la valeur de la propri�t� coDevRetentions.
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
     * D�finit la valeur de la propri�t� coDevRetentions.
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
     * Obtient la valeur de la propri�t� coDnRetention.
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
     * D�finit la valeur de la propri�t� coDnRetention.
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
     * Obtient la valeur de la propri�t� coPortRetention.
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
     * D�finit la valeur de la propri�t� coPortRetention.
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
     * Obtient la valeur de la propri�t� anPackageId.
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
     * D�finit la valeur de la propri�t� anPackageId.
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
     * Obtient la valeur de la propri�t� anPackageIdPub.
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
     * D�finit la valeur de la propri�t� anPackageIdPub.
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
     * Obtient la valeur de la propri�t� altRpcode.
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
     * D�finit la valeur de la propri�t� altRpcode.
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
     * Obtient la valeur de la propri�t� altRpcodePub.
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
     * D�finit la valeur de la propri�t� altRpcodePub.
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
     * Obtient la valeur de la propri�t� coNonexplServPaymentType.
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
     * D�finit la valeur de la propri�t� coNonexplServPaymentType.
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
     * Obtient la valeur de la propri�t� preratedTapRp.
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
     * D�finit la valeur de la propri�t� preratedTapRp.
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
     * Obtient la valeur de la propri�t� coSignedDate.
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
     * D�finit la valeur de la propri�t� coSignedDate.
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
     * Obtient la valeur de la propri�t� callDetail.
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
     * D�finit la valeur de la propri�t� callDetail.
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
     * Obtient la valeur de la propri�t� userinstallationAdr.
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
     * D�finit la valeur de la propri�t� userinstallationAdr.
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
     * Obtient la valeur de la propri�t� bmId.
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
     * D�finit la valeur de la propri�t� bmId.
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
     * Obtient la valeur de la propri�t� bmIdPub.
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
     * D�finit la valeur de la propri�t� bmIdPub.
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
     * Obtient la valeur de la propri�t� notificationMediumId.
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
     * D�finit la valeur de la propri�t� notificationMediumId.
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
     * Obtient la valeur de la propri�t� notificationMediumIdPub.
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
     * D�finit la valeur de la propri�t� notificationMediumIdPub.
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
     * Obtient la valeur de la propri�t� chargingPeriodAdjustmentReference.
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
     * D�finit la valeur de la propri�t� chargingPeriodAdjustmentReference.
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
     * Obtient la valeur de la propri�t� coEquipmentStatus.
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
     * D�finit la valeur de la propri�t� coEquipmentStatus.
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
     * Obtient la valeur de la propri�t� earliestEndDate.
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
     * D�finit la valeur de la propri�t� earliestEndDate.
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
     * Obtient la valeur de la propri�t� portingRequestId.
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
     * D�finit la valeur de la propri�t� portingRequestId.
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
     * Obtient la valeur de la propri�t� ivrBarringDate.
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
     * D�finit la valeur de la propri�t� ivrBarringDate.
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
     * Obtient la valeur de la propri�t� ivrLangId.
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
     * D�finit la valeur de la propri�t� ivrLangId.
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
     * Obtient la valeur de la propri�t� ivrLangIdPub.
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
     * D�finit la valeur de la propri�t� ivrLangIdPub.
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
     * Obtient la valeur de la propri�t� instanceId.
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
     * D�finit la valeur de la propri�t� instanceId.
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
     * Obtient la valeur de la propri�t� instanceIdPub.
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
     * D�finit la valeur de la propri�t� instanceIdPub.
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
     * Obtient la valeur de la propri�t� requestIdPub.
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
     * D�finit la valeur de la propri�t� requestIdPub.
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
     * Obtient la valeur de la propri�t� effectiveDate.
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
     * D�finit la valeur de la propri�t� effectiveDate.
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
     * Obtient la valeur de la propri�t� sdpId.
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
     * D�finit la valeur de la propri�t� sdpId.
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
