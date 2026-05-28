
package com.client.lib.ericsson.ws_cil_5.contractread;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigInteger;



/**
 * <p>Classe Java pour contractReadResponse complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="contractReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="accPackId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="firstCsId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="firstCsIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="contractTypeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coTrialStartDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="commonRefData" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="homeBidGroupId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="foreignBidGroupId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="sccode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sccodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="plcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="plcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="extProductId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="extProductIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="altRpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="altRpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pendingRpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="pendingRpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coStmedno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="storageMediums" type="{http://ericsson.com/services/ws_CIL_5/contractread}storageMediumsResponse" minOccurs="0"/>
 *         &lt;element name="coArchive" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="coOpDir" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="coPstnDir" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="coStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="coLastReason" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coPendingStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="reason" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coPendingDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="coLastStatusChangeDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="coModdate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="coEntdate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="coActivated" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="currencyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="currencyIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="contractRequest" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coTrialEndDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="coExpirDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="anPackageId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="anPackageIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="preratedTapRp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="coType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coNonexplServPaymentType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coSignedDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="relatedContracts" type="{http://ericsson.com/services/ws_CIL_5/contractread}relatedContractsResponse" minOccurs="0"/>
 *         &lt;element name="services" type="{http://ericsson.com/services/ws_CIL_5/contractread}servicesResponse" minOccurs="0"/>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="submId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="submIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="callDetail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="userinstallationAdr" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="bmId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="bmIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="notificationMediumId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="notificationMediumIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="chargingPeriodAdjustmentReference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="nextCutOffDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="lastCutOffDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="lastNotificationDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="chargeStartDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="coEquipmentStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="earliestEndDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="ivrBarringDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="ivrLangId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ivrLangIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pendingIvrLangId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="pendingIvrLangIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="markedForRerating" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="currentRpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="currentRpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="refillBarredUntil" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="mainAccount1" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="promotionPlanId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="promotionPlanCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="sdpId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="svpFile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractReadResponse", propOrder = {

})
@XmlRootElement(name = "contractReadResponse")
public class ContractReadResponse extends WsReponse {

    protected Long accPackId;
    protected Long firstCsId;
    protected String firstCsIdPub;
    protected Long csId;
    protected String csIdPub;
    protected Long contractTypeId;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar coTrialStartDate;
    protected Boolean commonRefData;
    protected Long homeBidGroupId;
    protected Long foreignBidGroupId;
    protected String description;
    protected Long sccode;
    protected String sccodePub;
    protected Long plcode;
    protected String plcodePub;
    protected Long rpcode;
    protected String rpcodePub;
    protected Long extProductId;
    protected String extProductIdPub;
    protected Long altRpcode;
    protected String altRpcodePub;
    protected Long pendingRpcode;
    protected String pendingRpcodePub;
    protected String coStmedno;
    protected StorageMediumsResponse storageMediums;
    protected Boolean coArchive;
    protected Boolean coOpDir;
    protected Boolean coPstnDir;
    protected BigInteger coStatus;
    protected Long coLastReason;
    protected BigInteger coPendingStatus;
    protected Long reason;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar coPendingDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar coLastStatusChangeDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar coModdate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar coEntdate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar coActivated;
    protected Long currencyId;
    protected String currencyIdPub;
    protected Long contractRequest;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar coTrialEndDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar coExpirDate;
    protected Long anPackageId;
    protected String anPackageIdPub;
    protected Boolean preratedTapRp;
    protected String coType;
    protected String coNonexplServPaymentType;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar coSignedDate;
    protected RelatedContractsResponse relatedContracts;
    protected ServicesResponse services;
    protected Long coId;
    protected String coIdPub;
    protected Long submId;
    protected String submIdPub;
    protected String callDetail;
    protected Boolean userinstallationAdr;
    protected Long bmId;
    protected String bmIdPub;
    protected Long notificationMediumId;
    protected String notificationMediumIdPub;
    protected String chargingPeriodAdjustmentReference;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar nextCutOffDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar lastCutOffDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar lastNotificationDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar chargeStartDate;
    protected String coEquipmentStatus;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar earliestEndDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar ivrBarringDate;
    protected Long ivrLangId;
    protected String ivrLangIdPub;
    protected Long pendingIvrLangId;
    protected String pendingIvrLangIdPub;
    protected Boolean markedForRerating;
    protected Long currentRpcode;
    protected String currentRpcodePub;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar refillBarredUntil;
    protected Money mainAccount1;
    protected Long promotionPlanId;
    protected String promotionPlanCode;
    protected Long sdpId;
    protected String svpFile;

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
     * Obtient la valeur de la propri�t� firstCsId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFirstCsId() {
        return firstCsId;
    }

    /**
     * D�finit la valeur de la propri�t� firstCsId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFirstCsId(Long value) {
        this.firstCsId = value;
    }

    /**
     * Obtient la valeur de la propri�t� firstCsIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFirstCsIdPub() {
        return firstCsIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� firstCsIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFirstCsIdPub(String value) {
        this.firstCsIdPub = value;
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
     * Obtient la valeur de la propri�t� contractTypeId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getContractTypeId() {
        return contractTypeId;
    }

    /**
     * D�finit la valeur de la propri�t� contractTypeId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setContractTypeId(Long value) {
        this.contractTypeId = value;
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
     * Obtient la valeur de la propri�t� sccode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSccode() {
        return sccode;
    }

    /**
     * D�finit la valeur de la propri�t� sccode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSccode(Long value) {
        this.sccode = value;
    }

    /**
     * Obtient la valeur de la propri�t� sccodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSccodePub() {
        return sccodePub;
    }

    /**
     * D�finit la valeur de la propri�t� sccodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSccodePub(String value) {
        this.sccodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� plcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPlcode() {
        return plcode;
    }

    /**
     * D�finit la valeur de la propri�t� plcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPlcode(Long value) {
        this.plcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� plcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlcodePub() {
        return plcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� plcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlcodePub(String value) {
        this.plcodePub = value;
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
     * Obtient la valeur de la propri�t� extProductId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getExtProductId() {
        return extProductId;
    }

    /**
     * D�finit la valeur de la propri�t� extProductId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setExtProductId(Long value) {
        this.extProductId = value;
    }

    /**
     * Obtient la valeur de la propri�t� extProductIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExtProductIdPub() {
        return extProductIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� extProductIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExtProductIdPub(String value) {
        this.extProductIdPub = value;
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
     * Obtient la valeur de la propri�t� pendingRpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPendingRpcode() {
        return pendingRpcode;
    }

    /**
     * D�finit la valeur de la propri�t� pendingRpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPendingRpcode(Long value) {
        this.pendingRpcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� pendingRpcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPendingRpcodePub() {
        return pendingRpcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� pendingRpcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPendingRpcodePub(String value) {
        this.pendingRpcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� coStmedno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoStmedno() {
        return coStmedno;
    }

    /**
     * D�finit la valeur de la propri�t� coStmedno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoStmedno(String value) {
        this.coStmedno = value;
    }

    /**
     * Obtient la valeur de la propri�t� storageMediums.
     * 
     * @return
     *     possible object is
     *     {@link StorageMediumsResponse }
     *     
     */
    public StorageMediumsResponse getStorageMediums() {
        return storageMediums;
    }

    /**
     * D�finit la valeur de la propri�t� storageMediums.
     * 
     * @param value
     *     allowed object is
     *     {@link StorageMediumsResponse }
     *     
     */
    public void setStorageMediums(StorageMediumsResponse value) {
        this.storageMediums = value;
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
     * Obtient la valeur de la propri�t� coLastReason.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoLastReason() {
        return coLastReason;
    }

    /**
     * D�finit la valeur de la propri�t� coLastReason.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoLastReason(Long value) {
        this.coLastReason = value;
    }

    /**
     * Obtient la valeur de la propri�t� coPendingStatus.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCoPendingStatus() {
        return coPendingStatus;
    }

    /**
     * D�finit la valeur de la propri�t� coPendingStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCoPendingStatus(BigInteger value) {
        this.coPendingStatus = value;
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
     * Obtient la valeur de la propri�t� coPendingDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCoPendingDate() {
        return coPendingDate;
    }

    /**
     * D�finit la valeur de la propri�t� coPendingDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCoPendingDate(XMLGregorianCalendar value) {
        this.coPendingDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� coLastStatusChangeDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCoLastStatusChangeDate() {
        return coLastStatusChangeDate;
    }

    /**
     * D�finit la valeur de la propri�t� coLastStatusChangeDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCoLastStatusChangeDate(XMLGregorianCalendar value) {
        this.coLastStatusChangeDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� coModdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCoModdate() {
        return coModdate;
    }

    /**
     * D�finit la valeur de la propri�t� coModdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCoModdate(XMLGregorianCalendar value) {
        this.coModdate = value;
    }

    /**
     * Obtient la valeur de la propri�t� coEntdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCoEntdate() {
        return coEntdate;
    }

    /**
     * D�finit la valeur de la propri�t� coEntdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCoEntdate(XMLGregorianCalendar value) {
        this.coEntdate = value;
    }

    /**
     * Obtient la valeur de la propri�t� coActivated.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCoActivated() {
        return coActivated;
    }

    /**
     * D�finit la valeur de la propri�t� coActivated.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCoActivated(XMLGregorianCalendar value) {
        this.coActivated = value;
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
     * Obtient la valeur de la propri�t� contractRequest.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getContractRequest() {
        return contractRequest;
    }

    /**
     * D�finit la valeur de la propri�t� contractRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setContractRequest(Long value) {
        this.contractRequest = value;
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
     * Obtient la valeur de la propri�t� coExpirDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCoExpirDate() {
        return coExpirDate;
    }

    /**
     * D�finit la valeur de la propri�t� coExpirDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCoExpirDate(XMLGregorianCalendar value) {
        this.coExpirDate = value;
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
     * Obtient la valeur de la propri�t� coType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoType() {
        return coType;
    }

    /**
     * D�finit la valeur de la propri�t� coType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoType(String value) {
        this.coType = value;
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
     * Obtient la valeur de la propri�t� relatedContracts.
     * 
     * @return
     *     possible object is
     *     {@link RelatedContractsResponse }
     *     
     */
    public RelatedContractsResponse getRelatedContracts() {
        return relatedContracts;
    }

    /**
     * D�finit la valeur de la propri�t� relatedContracts.
     * 
     * @param value
     *     allowed object is
     *     {@link RelatedContractsResponse }
     *     
     */
    public void setRelatedContracts(RelatedContractsResponse value) {
        this.relatedContracts = value;
    }

    /**
     * Obtient la valeur de la propri�t� services.
     * 
     * @return
     *     possible object is
     *     {@link ServicesResponse }
     *     
     */
    public ServicesResponse getServices() {
        return services;
    }

    /**
     * D�finit la valeur de la propri�t� services.
     * 
     * @param value
     *     allowed object is
     *     {@link ServicesResponse }
     *     
     */
    public void setServices(ServicesResponse value) {
        this.services = value;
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
     * Obtient la valeur de la propri�t� submId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSubmId() {
        return submId;
    }

    /**
     * D�finit la valeur de la propri�t� submId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSubmId(Long value) {
        this.submId = value;
    }

    /**
     * Obtient la valeur de la propri�t� submIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSubmIdPub() {
        return submIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� submIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSubmIdPub(String value) {
        this.submIdPub = value;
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
     * Obtient la valeur de la propri�t� nextCutOffDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNextCutOffDate() {
        return nextCutOffDate;
    }

    /**
     * D�finit la valeur de la propri�t� nextCutOffDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNextCutOffDate(XMLGregorianCalendar value) {
        this.nextCutOffDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� lastCutOffDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLastCutOffDate() {
        return lastCutOffDate;
    }

    /**
     * D�finit la valeur de la propri�t� lastCutOffDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLastCutOffDate(XMLGregorianCalendar value) {
        this.lastCutOffDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� lastNotificationDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLastNotificationDate() {
        return lastNotificationDate;
    }

    /**
     * D�finit la valeur de la propri�t� lastNotificationDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLastNotificationDate(XMLGregorianCalendar value) {
        this.lastNotificationDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� chargeStartDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getChargeStartDate() {
        return chargeStartDate;
    }

    /**
     * D�finit la valeur de la propri�t� chargeStartDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setChargeStartDate(XMLGregorianCalendar value) {
        this.chargeStartDate = value;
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
     * Obtient la valeur de la propri�t� pendingIvrLangId.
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
     * D�finit la valeur de la propri�t� pendingIvrLangId.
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
     * Obtient la valeur de la propri�t� pendingIvrLangIdPub.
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
     * D�finit la valeur de la propri�t� pendingIvrLangIdPub.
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
     * Obtient la valeur de la propri�t� currentRpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCurrentRpcode() {
        return currentRpcode;
    }

    /**
     * D�finit la valeur de la propri�t� currentRpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCurrentRpcode(Long value) {
        this.currentRpcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� currentRpcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrentRpcodePub() {
        return currentRpcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� currentRpcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrentRpcodePub(String value) {
        this.currentRpcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� refillBarredUntil.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getRefillBarredUntil() {
        return refillBarredUntil;
    }

    /**
     * D�finit la valeur de la propri�t� refillBarredUntil.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setRefillBarredUntil(XMLGregorianCalendar value) {
        this.refillBarredUntil = value;
    }

    /**
     * Obtient la valeur de la propri�t� mainAccount1.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getMainAccount1() {
        return mainAccount1;
    }

    /**
     * D�finit la valeur de la propri�t� mainAccount1.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setMainAccount1(Money value) {
        this.mainAccount1 = value;
    }

    /**
     * Obtient la valeur de la propri�t� promotionPlanId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPromotionPlanId() {
        return promotionPlanId;
    }

    /**
     * D�finit la valeur de la propri�t� promotionPlanId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPromotionPlanId(Long value) {
        this.promotionPlanId = value;
    }

    /**
     * Obtient la valeur de la propri�t� promotionPlanCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPromotionPlanCode() {
        return promotionPlanCode;
    }

    /**
     * D�finit la valeur de la propri�t� promotionPlanCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPromotionPlanCode(String value) {
        this.promotionPlanCode = value;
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

    /**
     * Obtient la valeur de la propri�t� svpFile.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSvpFile() {
        return svpFile;
    }

    /**
     * D�finit la valeur de la propri�t� svpFile.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSvpFile(String value) {
        this.svpFile = value;
    }

    @Override
    public String toString() {
        return "ContractReadResponse{" +
                "accPackId=" + accPackId +
                ", firstCsId=" + firstCsId +
                ", firstCsIdPub='" + firstCsIdPub + '\'' +
                ", csId=" + csId +
                ", csIdPub='" + csIdPub + '\'' +
                ", contractTypeId=" + contractTypeId +
                ", coTrialStartDate=" + coTrialStartDate +
                ", commonRefData=" + commonRefData +
                ", homeBidGroupId=" + homeBidGroupId +
                ", foreignBidGroupId=" + foreignBidGroupId +
                ", description='" + description + '\'' +
                ", sccode=" + sccode +
                ", sccodePub='" + sccodePub + '\'' +
                ", plcode=" + plcode +
                ", plcodePub='" + plcodePub + '\'' +
                ", rpcode=" + rpcode +
                ", rpcodePub='" + rpcodePub + '\'' +
                ", extProductId=" + extProductId +
                ", extProductIdPub='" + extProductIdPub + '\'' +
                ", altRpcode=" + altRpcode +
                ", altRpcodePub='" + altRpcodePub + '\'' +
                ", pendingRpcode=" + pendingRpcode +
                ", pendingRpcodePub='" + pendingRpcodePub + '\'' +
                ", coStmedno='" + coStmedno + '\'' +
                ", storageMediums=" + storageMediums +
                ", coArchive=" + coArchive +
                ", coOpDir=" + coOpDir +
                ", coPstnDir=" + coPstnDir +
                ", coStatus=" + coStatus +
                ", coLastReason=" + coLastReason +
                ", coPendingStatus=" + coPendingStatus +
                ", reason=" + reason +
                ", coPendingDate=" + coPendingDate +
                ", coLastStatusChangeDate=" + coLastStatusChangeDate +
                ", coModdate=" + coModdate +
                ", coEntdate=" + coEntdate +
                ", coActivated=" + coActivated +
                ", currencyId=" + currencyId +
                ", currencyIdPub='" + currencyIdPub + '\'' +
                ", contractRequest=" + contractRequest +
                ", coTrialEndDate=" + coTrialEndDate +
                ", coExpirDate=" + coExpirDate +
                ", anPackageId=" + anPackageId +
                ", anPackageIdPub='" + anPackageIdPub + '\'' +
                ", preratedTapRp=" + preratedTapRp +
                ", coType='" + coType + '\'' +
                ", coNonexplServPaymentType='" + coNonexplServPaymentType + '\'' +
                ", coSignedDate=" + coSignedDate +
                ", relatedContracts=" + relatedContracts +
                ", services=" + services +
                ", coId=" + coId +
                ", coIdPub='" + coIdPub + '\'' +
                ", submId=" + submId +
                ", submIdPub='" + submIdPub + '\'' +
                ", callDetail='" + callDetail + '\'' +
                ", userinstallationAdr=" + userinstallationAdr +
                ", bmId=" + bmId +
                ", bmIdPub='" + bmIdPub + '\'' +
                ", notificationMediumId=" + notificationMediumId +
                ", notificationMediumIdPub='" + notificationMediumIdPub + '\'' +
                ", chargingPeriodAdjustmentReference='" + chargingPeriodAdjustmentReference + '\'' +
                ", nextCutOffDate=" + nextCutOffDate +
                ", lastCutOffDate=" + lastCutOffDate +
                ", lastNotificationDate=" + lastNotificationDate +
                ", chargeStartDate=" + chargeStartDate +
                ", coEquipmentStatus='" + coEquipmentStatus + '\'' +
                ", earliestEndDate=" + earliestEndDate +
                ", ivrBarringDate=" + ivrBarringDate +
                ", ivrLangId=" + ivrLangId +
                ", ivrLangIdPub='" + ivrLangIdPub + '\'' +
                ", pendingIvrLangId=" + pendingIvrLangId +
                ", pendingIvrLangIdPub='" + pendingIvrLangIdPub + '\'' +
                ", markedForRerating=" + markedForRerating +
                ", currentRpcode=" + currentRpcode +
                ", currentRpcodePub='" + currentRpcodePub + '\'' +
                ", refillBarredUntil=" + refillBarredUntil +
                ", mainAccount1=" + mainAccount1 +
                ", promotionPlanId=" + promotionPlanId +
                ", promotionPlanCode='" + promotionPlanCode + '\'' +
                ", sdpId=" + sdpId +
                ", svpFile='" + svpFile + '\'' +
                '}';
    }
}
