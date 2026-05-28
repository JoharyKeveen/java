
package com.client.lib.ericsson.ws_cil_5.customerread;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigInteger;


/**
 * <p>Classe Java pour customerReadResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="customerReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="tbAmount" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="createdByUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tbMode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tbPurpose" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="sioActionType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="sioThresholdAmt" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="maxCarryOverLenght" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="maxCarryOverPeriodType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="isIndividualOverdiscDisabled" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="familyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="listOfAssignments" type="{http://ericsson.com/services/ws_CIL_5/customerread}listOfAssignmentsResponse" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csStatusDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="csActivationDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="csIdHigh" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdHighPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csLevelCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="paymentResp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="prgCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tradeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="areaCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="costId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="costCodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csPassword" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rsCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="wpCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="srCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csRemark1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csRemark2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csBillInformation" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="expectPayCurrencyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="expectPayCurrencyIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csConvratetypePayment" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csConvratetypePaymentPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="refundCurrencyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="refundCurrencyIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csConvratetypeRefund" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csConvratetypeRefundPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCrcheckAgreed" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="custcatCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="custcatCodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csJurisdictionId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csJurisdictionCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csIncorporatedInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csBillcycle" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csBillcycleDesc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csLimitTr1" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csLimitTr1Pub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csLimitTr2" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csLimitTr2Pub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csLimitTr3" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csLimitTr3Pub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csClimit" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="csContresp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csLastBcDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="csDeposit" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="csCreditscore" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCscreditStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCscreditRemark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCscreditDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="csDunning" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csDunningMode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csPrepayment" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csCollector" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csFcId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csFcIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCscurbalance" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="csPrevbalance" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="csUnbilledAmount" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="csPaybehaviour" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csNoBouncePay" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csDealerid" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csDealeridPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csInitPrepaidContrOwner" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csCreationDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="csDeactivationDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="csSuspensionDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="csReactivationDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="lastModificationUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="paymentRespId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csPaymntRespCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="partyRoleAssignments" type="{http://ericsson.com/services/ws_CIL_5/customerread}partyRoleAssignmentsResponse" minOccurs="0"/>
 *         &lt;element name="partyType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="collInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="markedForRerating" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="externalCustomerId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="externalCustomerSetId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="maxCsLevel" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="creditScore" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="creditScoreProvider" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCscreditUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="performCreditScoring" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="cslvlname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrNationality" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="adrNationalityPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrEmployee" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csTestbillrun" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "customerReadResponse", propOrder = {

})
@XmlRootElement(name = "customerReadResponse")
public class CustomerReadResponse extends WsReponse {

    protected Money tbAmount;
    protected String createdByUser;
    protected String tbMode;
    protected String tbPurpose;
    protected String sioActionType;
    protected Money sioThresholdAmt;
    protected Long maxCarryOverLenght;
    protected String maxCarryOverPeriodType;
    protected Boolean isIndividualOverdiscDisabled;
    protected Long familyId;
    protected ListOfAssignmentsResponse listOfAssignments;
    protected Long csId;
    protected String csIdPub;
    protected String csCode;
    protected String csStatus;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar csStatusDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar csActivationDate;
    protected Long csIdHigh;
    protected String csIdHighPub;
    protected String csLevelCode;
    protected Boolean paymentResp;
    protected String prgCode;
    protected Long rpcode;
    protected String rpcodePub;
    protected String tradeCode;
    protected Long areaCode;
    protected Long costId;
    protected String costCodePub;
    protected String csPassword;
    protected Long rsCode;
    protected Long wpCode;
    protected Long srCode;
    protected String csRemark1;
    protected String csRemark2;
    protected Boolean csBillInformation;
    protected Long expectPayCurrencyId;
    protected String expectPayCurrencyIdPub;
    protected Long csConvratetypePayment;
    protected String csConvratetypePaymentPub;
    protected Long refundCurrencyId;
    protected String refundCurrencyIdPub;
    protected Long csConvratetypeRefund;
    protected String csConvratetypeRefundPub;
    protected Boolean csCrcheckAgreed;
    protected Long custcatCode;
    protected String custcatCodePub;
    protected Long csJurisdictionId;
    protected String csJurisdictionCode;
    protected Boolean csIncorporatedInd;
    protected String csBillcycle;
    protected String csBillcycleDesc;
    protected Long csLimitTr1;
    protected String csLimitTr1Pub;
    protected Long csLimitTr2;
    protected String csLimitTr2Pub;
    protected Long csLimitTr3;
    protected String csLimitTr3Pub;
    protected Money csClimit;
    protected Boolean csContresp;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar csLastBcDate;
    protected Money csDeposit;
    protected String csCreditscore;
    protected String csCscreditStatus;
    protected String csCscreditRemark;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar csCscreditDate;
    protected Boolean csDunning;
    protected String csDunningMode;
    protected Boolean csPrepayment;
    protected String csCollector;
    protected Long csFcId;
    protected String csFcIdPub;
    protected Money csCscurbalance;
    protected Money csPrevbalance;
    protected Money csUnbilledAmount;
    protected String csPaybehaviour;
    protected BigInteger csNoBouncePay;
    protected Long csDealerid;
    protected String csDealeridPub;
    protected Boolean csInitPrepaidContrOwner;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar csCreationDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar csDeactivationDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar csSuspensionDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar csReactivationDate;
    protected String lastModificationUser;
    protected Long paymentRespId;
    protected String csPaymntRespCode;
    protected PartyRoleAssignmentsResponse partyRoleAssignments;
    protected String partyType;
    protected Boolean collInd;
    protected Boolean markedForRerating;
    protected String externalCustomerId;
    protected String externalCustomerSetId;
    protected Long maxCsLevel;
    protected String creditScore;
    protected String creditScoreProvider;
    protected String csCscreditUser;
    protected Boolean performCreditScoring;
    protected String cslvlname;
    protected Long adrNationality;
    protected String adrNationalityPub;
    protected Boolean adrEmployee;
    protected String csTestbillrun;

    /**
     * Obtient la valeur de la propri�t� tbAmount.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getTbAmount() {
        return tbAmount;
    }

    /**
     * D�finit la valeur de la propri�t� tbAmount.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setTbAmount(Money value) {
        this.tbAmount = value;
    }

    /**
     * Obtient la valeur de la propri�t� createdByUser.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreatedByUser() {
        return createdByUser;
    }

    /**
     * D�finit la valeur de la propri�t� createdByUser.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreatedByUser(String value) {
        this.createdByUser = value;
    }

    /**
     * Obtient la valeur de la propri�t� tbMode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTbMode() {
        return tbMode;
    }

    /**
     * D�finit la valeur de la propri�t� tbMode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTbMode(String value) {
        this.tbMode = value;
    }

    /**
     * Obtient la valeur de la propri�t� tbPurpose.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTbPurpose() {
        return tbPurpose;
    }

    /**
     * D�finit la valeur de la propri�t� tbPurpose.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTbPurpose(String value) {
        this.tbPurpose = value;
    }

    /**
     * Obtient la valeur de la propri�t� sioActionType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSioActionType() {
        return sioActionType;
    }

    /**
     * D�finit la valeur de la propri�t� sioActionType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSioActionType(String value) {
        this.sioActionType = value;
    }

    /**
     * Obtient la valeur de la propri�t� sioThresholdAmt.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getSioThresholdAmt() {
        return sioThresholdAmt;
    }

    /**
     * D�finit la valeur de la propri�t� sioThresholdAmt.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setSioThresholdAmt(Money value) {
        this.sioThresholdAmt = value;
    }

    /**
     * Obtient la valeur de la propri�t� maxCarryOverLenght.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getMaxCarryOverLenght() {
        return maxCarryOverLenght;
    }

    /**
     * D�finit la valeur de la propri�t� maxCarryOverLenght.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setMaxCarryOverLenght(Long value) {
        this.maxCarryOverLenght = value;
    }

    /**
     * Obtient la valeur de la propri�t� maxCarryOverPeriodType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMaxCarryOverPeriodType() {
        return maxCarryOverPeriodType;
    }

    /**
     * D�finit la valeur de la propri�t� maxCarryOverPeriodType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMaxCarryOverPeriodType(String value) {
        this.maxCarryOverPeriodType = value;
    }

    /**
     * Obtient la valeur de la propri�t� isIndividualOverdiscDisabled.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isIsIndividualOverdiscDisabled() {
        return isIndividualOverdiscDisabled;
    }

    /**
     * D�finit la valeur de la propri�t� isIndividualOverdiscDisabled.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setIsIndividualOverdiscDisabled(Boolean value) {
        this.isIndividualOverdiscDisabled = value;
    }

    /**
     * Obtient la valeur de la propri�t� familyId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFamilyId() {
        return familyId;
    }

    /**
     * D�finit la valeur de la propri�t� familyId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFamilyId(Long value) {
        this.familyId = value;
    }

    /**
     * Obtient la valeur de la propri�t� listOfAssignments.
     * 
     * @return
     *     possible object is
     *     {@link ListOfAssignmentsResponse }
     *     
     */
    public ListOfAssignmentsResponse getListOfAssignments() {
        return listOfAssignments;
    }

    /**
     * D�finit la valeur de la propri�t� listOfAssignments.
     * 
     * @param value
     *     allowed object is
     *     {@link ListOfAssignmentsResponse }
     *     
     */
    public void setListOfAssignments(ListOfAssignmentsResponse value) {
        this.listOfAssignments = value;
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
     * Obtient la valeur de la propri�t� csStatusDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCsStatusDate() {
        return csStatusDate;
    }

    /**
     * D�finit la valeur de la propri�t� csStatusDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCsStatusDate(XMLGregorianCalendar value) {
        this.csStatusDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� csActivationDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCsActivationDate() {
        return csActivationDate;
    }

    /**
     * D�finit la valeur de la propri�t� csActivationDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCsActivationDate(XMLGregorianCalendar value) {
        this.csActivationDate = value;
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
     * Obtient la valeur de la propri�t� tradeCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTradeCode() {
        return tradeCode;
    }

    /**
     * D�finit la valeur de la propri�t� tradeCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTradeCode(String value) {
        this.tradeCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� areaCode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAreaCode() {
        return areaCode;
    }

    /**
     * D�finit la valeur de la propri�t� areaCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAreaCode(Long value) {
        this.areaCode = value;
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
     * Obtient la valeur de la propri�t� csPassword.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsPassword() {
        return csPassword;
    }

    /**
     * D�finit la valeur de la propri�t� csPassword.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsPassword(String value) {
        this.csPassword = value;
    }

    /**
     * Obtient la valeur de la propri�t� rsCode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRsCode() {
        return rsCode;
    }

    /**
     * D�finit la valeur de la propri�t� rsCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRsCode(Long value) {
        this.rsCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� wpCode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getWpCode() {
        return wpCode;
    }

    /**
     * D�finit la valeur de la propri�t� wpCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setWpCode(Long value) {
        this.wpCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� srCode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSrCode() {
        return srCode;
    }

    /**
     * D�finit la valeur de la propri�t� srCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSrCode(Long value) {
        this.srCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� csRemark1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsRemark1() {
        return csRemark1;
    }

    /**
     * D�finit la valeur de la propri�t� csRemark1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsRemark1(String value) {
        this.csRemark1 = value;
    }

    /**
     * Obtient la valeur de la propri�t� csRemark2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsRemark2() {
        return csRemark2;
    }

    /**
     * D�finit la valeur de la propri�t� csRemark2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsRemark2(String value) {
        this.csRemark2 = value;
    }

    /**
     * Obtient la valeur de la propri�t� csBillInformation.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCsBillInformation() {
        return csBillInformation;
    }

    /**
     * D�finit la valeur de la propri�t� csBillInformation.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCsBillInformation(Boolean value) {
        this.csBillInformation = value;
    }

    /**
     * Obtient la valeur de la propri�t� expectPayCurrencyId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getExpectPayCurrencyId() {
        return expectPayCurrencyId;
    }

    /**
     * D�finit la valeur de la propri�t� expectPayCurrencyId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setExpectPayCurrencyId(Long value) {
        this.expectPayCurrencyId = value;
    }

    /**
     * Obtient la valeur de la propri�t� expectPayCurrencyIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExpectPayCurrencyIdPub() {
        return expectPayCurrencyIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� expectPayCurrencyIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExpectPayCurrencyIdPub(String value) {
        this.expectPayCurrencyIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csConvratetypePayment.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsConvratetypePayment() {
        return csConvratetypePayment;
    }

    /**
     * D�finit la valeur de la propri�t� csConvratetypePayment.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsConvratetypePayment(Long value) {
        this.csConvratetypePayment = value;
    }

    /**
     * Obtient la valeur de la propri�t� csConvratetypePaymentPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsConvratetypePaymentPub() {
        return csConvratetypePaymentPub;
    }

    /**
     * D�finit la valeur de la propri�t� csConvratetypePaymentPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsConvratetypePaymentPub(String value) {
        this.csConvratetypePaymentPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� refundCurrencyId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRefundCurrencyId() {
        return refundCurrencyId;
    }

    /**
     * D�finit la valeur de la propri�t� refundCurrencyId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRefundCurrencyId(Long value) {
        this.refundCurrencyId = value;
    }

    /**
     * Obtient la valeur de la propri�t� refundCurrencyIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRefundCurrencyIdPub() {
        return refundCurrencyIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� refundCurrencyIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRefundCurrencyIdPub(String value) {
        this.refundCurrencyIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csConvratetypeRefund.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsConvratetypeRefund() {
        return csConvratetypeRefund;
    }

    /**
     * D�finit la valeur de la propri�t� csConvratetypeRefund.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsConvratetypeRefund(Long value) {
        this.csConvratetypeRefund = value;
    }

    /**
     * Obtient la valeur de la propri�t� csConvratetypeRefundPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsConvratetypeRefundPub() {
        return csConvratetypeRefundPub;
    }

    /**
     * D�finit la valeur de la propri�t� csConvratetypeRefundPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsConvratetypeRefundPub(String value) {
        this.csConvratetypeRefundPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csCrcheckAgreed.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCsCrcheckAgreed() {
        return csCrcheckAgreed;
    }

    /**
     * D�finit la valeur de la propri�t� csCrcheckAgreed.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCsCrcheckAgreed(Boolean value) {
        this.csCrcheckAgreed = value;
    }

    /**
     * Obtient la valeur de la propri�t� custcatCode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCustcatCode() {
        return custcatCode;
    }

    /**
     * D�finit la valeur de la propri�t� custcatCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCustcatCode(Long value) {
        this.custcatCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� custcatCodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustcatCodePub() {
        return custcatCodePub;
    }

    /**
     * D�finit la valeur de la propri�t� custcatCodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustcatCodePub(String value) {
        this.custcatCodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csJurisdictionId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsJurisdictionId() {
        return csJurisdictionId;
    }

    /**
     * D�finit la valeur de la propri�t� csJurisdictionId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsJurisdictionId(Long value) {
        this.csJurisdictionId = value;
    }

    /**
     * Obtient la valeur de la propri�t� csJurisdictionCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsJurisdictionCode() {
        return csJurisdictionCode;
    }

    /**
     * D�finit la valeur de la propri�t� csJurisdictionCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsJurisdictionCode(String value) {
        this.csJurisdictionCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� csIncorporatedInd.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCsIncorporatedInd() {
        return csIncorporatedInd;
    }

    /**
     * D�finit la valeur de la propri�t� csIncorporatedInd.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCsIncorporatedInd(Boolean value) {
        this.csIncorporatedInd = value;
    }

    /**
     * Obtient la valeur de la propri�t� csBillcycle.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsBillcycle() {
        return csBillcycle;
    }

    /**
     * D�finit la valeur de la propri�t� csBillcycle.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsBillcycle(String value) {
        this.csBillcycle = value;
    }

    /**
     * Obtient la valeur de la propri�t� csBillcycleDesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsBillcycleDesc() {
        return csBillcycleDesc;
    }

    /**
     * D�finit la valeur de la propri�t� csBillcycleDesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsBillcycleDesc(String value) {
        this.csBillcycleDesc = value;
    }

    /**
     * Obtient la valeur de la propri�t� csLimitTr1.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsLimitTr1() {
        return csLimitTr1;
    }

    /**
     * D�finit la valeur de la propri�t� csLimitTr1.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsLimitTr1(Long value) {
        this.csLimitTr1 = value;
    }

    /**
     * Obtient la valeur de la propri�t� csLimitTr1Pub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsLimitTr1Pub() {
        return csLimitTr1Pub;
    }

    /**
     * D�finit la valeur de la propri�t� csLimitTr1Pub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsLimitTr1Pub(String value) {
        this.csLimitTr1Pub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csLimitTr2.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsLimitTr2() {
        return csLimitTr2;
    }

    /**
     * D�finit la valeur de la propri�t� csLimitTr2.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsLimitTr2(Long value) {
        this.csLimitTr2 = value;
    }

    /**
     * Obtient la valeur de la propri�t� csLimitTr2Pub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsLimitTr2Pub() {
        return csLimitTr2Pub;
    }

    /**
     * D�finit la valeur de la propri�t� csLimitTr2Pub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsLimitTr2Pub(String value) {
        this.csLimitTr2Pub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csLimitTr3.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsLimitTr3() {
        return csLimitTr3;
    }

    /**
     * D�finit la valeur de la propri�t� csLimitTr3.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsLimitTr3(Long value) {
        this.csLimitTr3 = value;
    }

    /**
     * Obtient la valeur de la propri�t� csLimitTr3Pub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsLimitTr3Pub() {
        return csLimitTr3Pub;
    }

    /**
     * D�finit la valeur de la propri�t� csLimitTr3Pub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsLimitTr3Pub(String value) {
        this.csLimitTr3Pub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csClimit.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getCsClimit() {
        return csClimit;
    }

    /**
     * D�finit la valeur de la propri�t� csClimit.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setCsClimit(Money value) {
        this.csClimit = value;
    }

    /**
     * Obtient la valeur de la propri�t� csContresp.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCsContresp() {
        return csContresp;
    }

    /**
     * D�finit la valeur de la propri�t� csContresp.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCsContresp(Boolean value) {
        this.csContresp = value;
    }

    /**
     * Obtient la valeur de la propri�t� csLastBcDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCsLastBcDate() {
        return csLastBcDate;
    }

    /**
     * D�finit la valeur de la propri�t� csLastBcDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCsLastBcDate(XMLGregorianCalendar value) {
        this.csLastBcDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� csDeposit.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getCsDeposit() {
        return csDeposit;
    }

    /**
     * D�finit la valeur de la propri�t� csDeposit.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setCsDeposit(Money value) {
        this.csDeposit = value;
    }

    /**
     * Obtient la valeur de la propri�t� csCreditscore.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsCreditscore() {
        return csCreditscore;
    }

    /**
     * D�finit la valeur de la propri�t� csCreditscore.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsCreditscore(String value) {
        this.csCreditscore = value;
    }

    /**
     * Obtient la valeur de la propri�t� csCscreditStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsCscreditStatus() {
        return csCscreditStatus;
    }

    /**
     * D�finit la valeur de la propri�t� csCscreditStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsCscreditStatus(String value) {
        this.csCscreditStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� csCscreditRemark.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsCscreditRemark() {
        return csCscreditRemark;
    }

    /**
     * D�finit la valeur de la propri�t� csCscreditRemark.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsCscreditRemark(String value) {
        this.csCscreditRemark = value;
    }

    /**
     * Obtient la valeur de la propri�t� csCscreditDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCsCscreditDate() {
        return csCscreditDate;
    }

    /**
     * D�finit la valeur de la propri�t� csCscreditDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCsCscreditDate(XMLGregorianCalendar value) {
        this.csCscreditDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� csDunning.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCsDunning() {
        return csDunning;
    }

    /**
     * D�finit la valeur de la propri�t� csDunning.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCsDunning(Boolean value) {
        this.csDunning = value;
    }

    /**
     * Obtient la valeur de la propri�t� csDunningMode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsDunningMode() {
        return csDunningMode;
    }

    /**
     * D�finit la valeur de la propri�t� csDunningMode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsDunningMode(String value) {
        this.csDunningMode = value;
    }

    /**
     * Obtient la valeur de la propri�t� csPrepayment.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCsPrepayment() {
        return csPrepayment;
    }

    /**
     * D�finit la valeur de la propri�t� csPrepayment.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCsPrepayment(Boolean value) {
        this.csPrepayment = value;
    }

    /**
     * Obtient la valeur de la propri�t� csCollector.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsCollector() {
        return csCollector;
    }

    /**
     * D�finit la valeur de la propri�t� csCollector.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsCollector(String value) {
        this.csCollector = value;
    }

    /**
     * Obtient la valeur de la propri�t� csFcId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsFcId() {
        return csFcId;
    }

    /**
     * D�finit la valeur de la propri�t� csFcId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsFcId(Long value) {
        this.csFcId = value;
    }

    /**
     * Obtient la valeur de la propri�t� csFcIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsFcIdPub() {
        return csFcIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� csFcIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsFcIdPub(String value) {
        this.csFcIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csCscurbalance.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getCsCscurbalance() {
        return csCscurbalance;
    }

    /**
     * D�finit la valeur de la propri�t� csCscurbalance.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setCsCscurbalance(Money value) {
        this.csCscurbalance = value;
    }

    /**
     * Obtient la valeur de la propri�t� csPrevbalance.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getCsPrevbalance() {
        return csPrevbalance;
    }

    /**
     * D�finit la valeur de la propri�t� csPrevbalance.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setCsPrevbalance(Money value) {
        this.csPrevbalance = value;
    }

    /**
     * Obtient la valeur de la propri�t� csUnbilledAmount.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getCsUnbilledAmount() {
        return csUnbilledAmount;
    }

    /**
     * D�finit la valeur de la propri�t� csUnbilledAmount.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setCsUnbilledAmount(Money value) {
        this.csUnbilledAmount = value;
    }

    /**
     * Obtient la valeur de la propri�t� csPaybehaviour.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsPaybehaviour() {
        return csPaybehaviour;
    }

    /**
     * D�finit la valeur de la propri�t� csPaybehaviour.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsPaybehaviour(String value) {
        this.csPaybehaviour = value;
    }

    /**
     * Obtient la valeur de la propri�t� csNoBouncePay.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCsNoBouncePay() {
        return csNoBouncePay;
    }

    /**
     * D�finit la valeur de la propri�t� csNoBouncePay.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCsNoBouncePay(BigInteger value) {
        this.csNoBouncePay = value;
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
     * Obtient la valeur de la propri�t� csInitPrepaidContrOwner.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCsInitPrepaidContrOwner() {
        return csInitPrepaidContrOwner;
    }

    /**
     * D�finit la valeur de la propri�t� csInitPrepaidContrOwner.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCsInitPrepaidContrOwner(Boolean value) {
        this.csInitPrepaidContrOwner = value;
    }

    /**
     * Obtient la valeur de la propri�t� csCreationDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCsCreationDate() {
        return csCreationDate;
    }

    /**
     * D�finit la valeur de la propri�t� csCreationDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCsCreationDate(XMLGregorianCalendar value) {
        this.csCreationDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� csDeactivationDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCsDeactivationDate() {
        return csDeactivationDate;
    }

    /**
     * D�finit la valeur de la propri�t� csDeactivationDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCsDeactivationDate(XMLGregorianCalendar value) {
        this.csDeactivationDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� csSuspensionDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCsSuspensionDate() {
        return csSuspensionDate;
    }

    /**
     * D�finit la valeur de la propri�t� csSuspensionDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCsSuspensionDate(XMLGregorianCalendar value) {
        this.csSuspensionDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� csReactivationDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCsReactivationDate() {
        return csReactivationDate;
    }

    /**
     * D�finit la valeur de la propri�t� csReactivationDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCsReactivationDate(XMLGregorianCalendar value) {
        this.csReactivationDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� lastModificationUser.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastModificationUser() {
        return lastModificationUser;
    }

    /**
     * D�finit la valeur de la propri�t� lastModificationUser.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastModificationUser(String value) {
        this.lastModificationUser = value;
    }

    /**
     * Obtient la valeur de la propri�t� paymentRespId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPaymentRespId() {
        return paymentRespId;
    }

    /**
     * D�finit la valeur de la propri�t� paymentRespId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPaymentRespId(Long value) {
        this.paymentRespId = value;
    }

    /**
     * Obtient la valeur de la propri�t� csPaymntRespCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsPaymntRespCode() {
        return csPaymntRespCode;
    }

    /**
     * D�finit la valeur de la propri�t� csPaymntRespCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsPaymntRespCode(String value) {
        this.csPaymntRespCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� partyRoleAssignments.
     * 
     * @return
     *     possible object is
     *     {@link PartyRoleAssignmentsResponse }
     *     
     */
    public PartyRoleAssignmentsResponse getPartyRoleAssignments() {
        return partyRoleAssignments;
    }

    /**
     * D�finit la valeur de la propri�t� partyRoleAssignments.
     * 
     * @param value
     *     allowed object is
     *     {@link PartyRoleAssignmentsResponse }
     *     
     */
    public void setPartyRoleAssignments(PartyRoleAssignmentsResponse value) {
        this.partyRoleAssignments = value;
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
     * Obtient la valeur de la propri�t� collInd.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCollInd() {
        return collInd;
    }

    /**
     * D�finit la valeur de la propri�t� collInd.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCollInd(Boolean value) {
        this.collInd = value;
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
     * Obtient la valeur de la propri�t� maxCsLevel.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getMaxCsLevel() {
        return maxCsLevel;
    }

    /**
     * D�finit la valeur de la propri�t� maxCsLevel.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setMaxCsLevel(Long value) {
        this.maxCsLevel = value;
    }

    /**
     * Obtient la valeur de la propri�t� creditScore.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreditScore() {
        return creditScore;
    }

    /**
     * D�finit la valeur de la propri�t� creditScore.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreditScore(String value) {
        this.creditScore = value;
    }

    /**
     * Obtient la valeur de la propri�t� creditScoreProvider.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreditScoreProvider() {
        return creditScoreProvider;
    }

    /**
     * D�finit la valeur de la propri�t� creditScoreProvider.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreditScoreProvider(String value) {
        this.creditScoreProvider = value;
    }

    /**
     * Obtient la valeur de la propri�t� csCscreditUser.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsCscreditUser() {
        return csCscreditUser;
    }

    /**
     * D�finit la valeur de la propri�t� csCscreditUser.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsCscreditUser(String value) {
        this.csCscreditUser = value;
    }

    /**
     * Obtient la valeur de la propri�t� performCreditScoring.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isPerformCreditScoring() {
        return performCreditScoring;
    }

    /**
     * D�finit la valeur de la propri�t� performCreditScoring.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setPerformCreditScoring(Boolean value) {
        this.performCreditScoring = value;
    }

    /**
     * Obtient la valeur de la propri�t� cslvlname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCslvlname() {
        return cslvlname;
    }

    /**
     * D�finit la valeur de la propri�t� cslvlname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCslvlname(String value) {
        this.cslvlname = value;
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
     * Obtient la valeur de la propri�t� csTestbillrun.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsTestbillrun() {
        return csTestbillrun;
    }

    /**
     * D�finit la valeur de la propri�t� csTestbillrun.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsTestbillrun(String value) {
        this.csTestbillrun = value;
    }

    @Override
    public String toString() {
        return "CustomerReadResponse{" +
                "tbAmount=" + tbAmount +
                ", createdByUser='" + createdByUser + '\'' +
                ", tbMode='" + tbMode + '\'' +
                ", tbPurpose='" + tbPurpose + '\'' +
                ", sioActionType='" + sioActionType + '\'' +
                ", sioThresholdAmt=" + sioThresholdAmt +
                ", maxCarryOverLenght=" + maxCarryOverLenght +
                ", maxCarryOverPeriodType='" + maxCarryOverPeriodType + '\'' +
                ", isIndividualOverdiscDisabled=" + isIndividualOverdiscDisabled +
                ", familyId=" + familyId +
                ", listOfAssignments=" + listOfAssignments +
                ", csId=" + csId +
                ", csIdPub='" + csIdPub + '\'' +
                ", csCode='" + csCode + '\'' +
                ", csStatus='" + csStatus + '\'' +
                ", csStatusDate=" + csStatusDate +
                ", csActivationDate=" + csActivationDate +
                ", csIdHigh=" + csIdHigh +
                ", csIdHighPub='" + csIdHighPub + '\'' +
                ", csLevelCode='" + csLevelCode + '\'' +
                ", paymentResp=" + paymentResp +
                ", prgCode='" + prgCode + '\'' +
                ", rpcode=" + rpcode +
                ", rpcodePub='" + rpcodePub + '\'' +
                ", tradeCode='" + tradeCode + '\'' +
                ", areaCode=" + areaCode +
                ", costId=" + costId +
                ", costCodePub='" + costCodePub + '\'' +
                ", csPassword='" + csPassword + '\'' +
                ", rsCode=" + rsCode +
                ", wpCode=" + wpCode +
                ", srCode=" + srCode +
                ", csRemark1='" + csRemark1 + '\'' +
                ", csRemark2='" + csRemark2 + '\'' +
                ", csBillInformation=" + csBillInformation +
                ", expectPayCurrencyId=" + expectPayCurrencyId +
                ", expectPayCurrencyIdPub='" + expectPayCurrencyIdPub + '\'' +
                ", csConvratetypePayment=" + csConvratetypePayment +
                ", csConvratetypePaymentPub='" + csConvratetypePaymentPub + '\'' +
                ", refundCurrencyId=" + refundCurrencyId +
                ", refundCurrencyIdPub='" + refundCurrencyIdPub + '\'' +
                ", csConvratetypeRefund=" + csConvratetypeRefund +
                ", csConvratetypeRefundPub='" + csConvratetypeRefundPub + '\'' +
                ", csCrcheckAgreed=" + csCrcheckAgreed +
                ", custcatCode=" + custcatCode +
                ", custcatCodePub='" + custcatCodePub + '\'' +
                ", csJurisdictionId=" + csJurisdictionId +
                ", csJurisdictionCode='" + csJurisdictionCode + '\'' +
                ", csIncorporatedInd=" + csIncorporatedInd +
                ", csBillcycle='" + csBillcycle + '\'' +
                ", csBillcycleDesc='" + csBillcycleDesc + '\'' +
                ", csLimitTr1=" + csLimitTr1 +
                ", csLimitTr1Pub='" + csLimitTr1Pub + '\'' +
                ", csLimitTr2=" + csLimitTr2 +
                ", csLimitTr2Pub='" + csLimitTr2Pub + '\'' +
                ", csLimitTr3=" + csLimitTr3 +
                ", csLimitTr3Pub='" + csLimitTr3Pub + '\'' +
                ", csClimit=" + csClimit +
                ", csContresp=" + csContresp +
                ", csLastBcDate=" + csLastBcDate +
                ", csDeposit=" + csDeposit +
                ", csCreditscore='" + csCreditscore + '\'' +
                ", csCscreditStatus='" + csCscreditStatus + '\'' +
                ", csCscreditRemark='" + csCscreditRemark + '\'' +
                ", csCscreditDate=" + csCscreditDate +
                ", csDunning=" + csDunning +
                ", csDunningMode='" + csDunningMode + '\'' +
                ", csPrepayment=" + csPrepayment +
                ", csCollector='" + csCollector + '\'' +
                ", csFcId=" + csFcId +
                ", csFcIdPub='" + csFcIdPub + '\'' +
                ", csCscurbalance=" + csCscurbalance +
                ", csPrevbalance=" + csPrevbalance +
                ", csUnbilledAmount=" + csUnbilledAmount +
                ", csPaybehaviour='" + csPaybehaviour + '\'' +
                ", csNoBouncePay=" + csNoBouncePay +
                ", csDealerid=" + csDealerid +
                ", csDealeridPub='" + csDealeridPub + '\'' +
                ", csInitPrepaidContrOwner=" + csInitPrepaidContrOwner +
                ", csCreationDate=" + csCreationDate +
                ", csDeactivationDate=" + csDeactivationDate +
                ", csSuspensionDate=" + csSuspensionDate +
                ", csReactivationDate=" + csReactivationDate +
                ", lastModificationUser='" + lastModificationUser + '\'' +
                ", paymentRespId=" + paymentRespId +
                ", csPaymntRespCode='" + csPaymntRespCode + '\'' +
                ", partyRoleAssignments=" + partyRoleAssignments +
                ", partyType='" + partyType + '\'' +
                ", collInd=" + collInd +
                ", markedForRerating=" + markedForRerating +
                ", externalCustomerId='" + externalCustomerId + '\'' +
                ", externalCustomerSetId='" + externalCustomerSetId + '\'' +
                ", maxCsLevel=" + maxCsLevel +
                ", creditScore='" + creditScore + '\'' +
                ", creditScoreProvider='" + creditScoreProvider + '\'' +
                ", csCscreditUser='" + csCscreditUser + '\'' +
                ", performCreditScoring=" + performCreditScoring +
                ", cslvlname='" + cslvlname + '\'' +
                ", adrNationality=" + adrNationality +
                ", adrNationalityPub='" + adrNationalityPub + '\'' +
                ", adrEmployee=" + adrEmployee +
                ", csTestbillrun='" + csTestbillrun + '\'' +
                '}';
    }
}
