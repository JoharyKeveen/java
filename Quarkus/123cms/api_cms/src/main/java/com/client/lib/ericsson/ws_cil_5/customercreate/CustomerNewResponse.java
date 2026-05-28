package com.client.lib.ericsson.ws_cil_5.customercreate;

import com.client.lib.ericsson.ws_cil_5.customernew.Money;
import com.client.lib.ericsson.ws_cil_5.customernew.PartyRoleAssignments;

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
 *         &lt;element name="isIndividualOverdiscDisabled" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="familyId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csLevelCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="paymentResp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="prgCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="rpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="costId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="costCodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csPassword" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rsCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="wpCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csBillInformation" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="expectPayCurrencyId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="expectPayCurrencyIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/0>
 *         &lt;element name="csConvratetypePayment" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/0>
 *         &lt;element name="csConvratetypePaymentPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/0>
 *         &lt;element name="refundCurrencyId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/0>
 *         &lt;element name="refundCurrencyIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/0>
 *         &lt;element name="csConvratetypeRefundPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/0>
 *         &lt;element name="csCrcheckAgreed" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="custcatCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csIncorporatedInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csBillcycle" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csLimitTr1" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csLimitTr1Pub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csLimitTr2" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csLimitTr2Pub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csLimitTr3" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csLimitTr3Pub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csClimit" type="{http://www.w3.org/2001/XMLSchema}money" minOccurs="0"/>
 *         &lt;element name="csContresp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csDeposit" type="{http://www.w3.org/2001/XMLSchema}money" minOccurs="0"/>
 *         &lt;element name="csDunning" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csPrepayment" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csFcId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csFcIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCscurbalance" type="{http://www.w3.org/2001/XMLSchema}money" minOccurs="0"/>
 *         &lt;element name="csPrevbalance" type="{http://www.w3.org/2001/XMLSchema}money" minOccurs="0"/>
 *         &lt;element name="csUnbilledAmount" type="{http://www.w3.org/2001/XMLSchema}money" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="partyRoleAssignments" type="{http://www.w3.org/2001/XMLSchema}partyRoleAssignments" minOccurs="0"/>
 *         &lt;element name="partyType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCreationDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="performCreditScoring" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "customernewResponse", namespace = "http://ericsson.com/services/ws_CIL_5/customernew",propOrder = {

})
public class CustomerNewResponse {
    protected Boolean isIndividualOverdiscDisabled;
    protected Long familyId;
    protected String csStatus;
    protected Long csLevelCode;
    protected Boolean paymentResp;
    protected int prgCode;
    protected int rpcode;
    protected String rpcodePub;
    protected int costId;
    protected String costCodePub;
    protected String csPassword;
    protected int rsCode;
    protected int wpCode;
    protected Boolean csBillInformation;
    protected int expectPayCurrencyId;
    protected String expectPayCurrencyIdPub;
    protected int csConvratetypePayment;
    protected String csConvratetypePaymentPub;
    protected int refundCurrencyId;
    protected String refundCurrencyIdPub;
    protected String csConvratetypeRefundPub;
    protected Boolean csCrcheckAgreed;
    protected int custcatCode;
    protected Boolean csIncorporatedInd;
    protected int csBillcycle;
    protected int csLimitTr1;
    protected String csLimitTr1Pub;
    protected int csLimitTr2;
    protected String csLimitTr2Pub;
    protected int csLimitTr3;
    protected String csLimitTr3Pub;
    protected com.client.lib.ericsson.ws_cil_5.customernew.Money csClimit;
    protected Boolean csContresp;
    protected com.client.lib.ericsson.ws_cil_5.customernew.Money csDeposit;
    protected Boolean csDunning;
    protected Boolean csPrepayment;
    protected int csFcId;
    protected String csFcIdPub;
    protected com.client.lib.ericsson.ws_cil_5.customernew.Money csCscurbalance;
    protected com.client.lib.ericsson.ws_cil_5.customernew.Money csPrevbalance;
    protected Money csUnbilledAmount;
    protected Long csId;
    protected String csIdPub;
    protected PartyRoleAssignments partyRoleAssignments;
    protected String partyType;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar csCreationDate;
    protected Boolean performCreditScoring;

    public Boolean getIndividualOverdiscDisabled() {
        return isIndividualOverdiscDisabled;
    }

    public void setIndividualOverdiscDisabled(Boolean individualOverdiscDisabled) {
        isIndividualOverdiscDisabled = individualOverdiscDisabled;
    }

    public Long getFamilyId() {
        return familyId;
    }

    public void setFamilyId(Long familyId) {
        this.familyId = familyId;
    }

    public String getCsStatus() {
        return csStatus;
    }

    public void setCsStatus(String csStatus) {
        this.csStatus = csStatus;
    }

    public Long getCsLevelCode() {
        return csLevelCode;
    }

    public void setCsLevelCode(Long csLevelCode) {
        this.csLevelCode = csLevelCode;
    }

    public Boolean getPaymentResp() {
        return paymentResp;
    }

    public void setPaymentResp(Boolean paymentResp) {
        this.paymentResp = paymentResp;
    }

    public int getPrgCode() {
        return prgCode;
    }

    public void setPrgCode(int prgCode) {
        this.prgCode = prgCode;
    }

    public int getRpcode() {
        return rpcode;
    }

    public void setRpcode(int rpcode) {
        this.rpcode = rpcode;
    }

    public String getRpcodePub() {
        return rpcodePub;
    }

    public void setRpcodePub(String rpcodePub) {
        this.rpcodePub = rpcodePub;
    }

    public int getCostId() {
        return costId;
    }

    public void setCostId(int costId) {
        this.costId = costId;
    }

    public String getCostCodePub() {
        return costCodePub;
    }

    public void setCostCodePub(String costCodePub) {
        this.costCodePub = costCodePub;
    }

    public String getCsPassword() {
        return csPassword;
    }

    public void setCsPassword(String csPassword) {
        this.csPassword = csPassword;
    }

    public int getRsCode() {
        return rsCode;
    }

    public void setRsCode(int rsCode) {
        this.rsCode = rsCode;
    }

    public int getWpCode() {
        return wpCode;
    }

    public void setWpCode(int wpCode) {
        this.wpCode = wpCode;
    }

    public Boolean getCsBillInformation() {
        return csBillInformation;
    }

    public void setCsBillInformation(Boolean csBillInformation) {
        this.csBillInformation = csBillInformation;
    }

    public int getExpectPayCurrencyId() {
        return expectPayCurrencyId;
    }

    public void setExpectPayCurrencyId(int expectPayCurrencyId) {
        this.expectPayCurrencyId = expectPayCurrencyId;
    }

    public String getExpectPayCurrencyIdPub() {
        return expectPayCurrencyIdPub;
    }

    public void setExpectPayCurrencyIdPub(String expectPayCurrencyIdPub) {
        this.expectPayCurrencyIdPub = expectPayCurrencyIdPub;
    }

    public int getCsConvratetypePayment() {
        return csConvratetypePayment;
    }

    public void setCsConvratetypePayment(int csConvratetypePayment) {
        this.csConvratetypePayment = csConvratetypePayment;
    }

    public String getCsConvratetypePaymentPub() {
        return csConvratetypePaymentPub;
    }

    public void setCsConvratetypePaymentPub(String csConvratetypePaymentPub) {
        this.csConvratetypePaymentPub = csConvratetypePaymentPub;
    }

    public int getRefundCurrencyId() {
        return refundCurrencyId;
    }

    public void setRefundCurrencyId(int refundCurrencyId) {
        this.refundCurrencyId = refundCurrencyId;
    }

    public String getRefundCurrencyIdPub() {
        return refundCurrencyIdPub;
    }

    public void setRefundCurrencyIdPub(String refundCurrencyIdPub) {
        this.refundCurrencyIdPub = refundCurrencyIdPub;
    }

    public String getCsConvratetypeRefundPub() {
        return csConvratetypeRefundPub;
    }

    public void setCsConvratetypeRefundPub(String csConvratetypeRefundPub) {
        this.csConvratetypeRefundPub = csConvratetypeRefundPub;
    }

    public Boolean getCsCrcheckAgreed() {
        return csCrcheckAgreed;
    }

    public void setCsCrcheckAgreed(Boolean csCrcheckAgreed) {
        this.csCrcheckAgreed = csCrcheckAgreed;
    }

    public int getCustcatCode() {
        return custcatCode;
    }

    public void setCustcatCode(int custcatCode) {
        this.custcatCode = custcatCode;
    }

    public Boolean getCsIncorporatedInd() {
        return csIncorporatedInd;
    }

    public void setCsIncorporatedInd(Boolean csIncorporatedInd) {
        this.csIncorporatedInd = csIncorporatedInd;
    }

    public int getCsBillcycle() {
        return csBillcycle;
    }

    public void setCsBillcycle(int csBillcycle) {
        this.csBillcycle = csBillcycle;
    }

    public int getCsLimitTr1() {
        return csLimitTr1;
    }

    public void setCsLimitTr1(int csLimitTr1) {
        this.csLimitTr1 = csLimitTr1;
    }

    public String getCsLimitTr1Pub() {
        return csLimitTr1Pub;
    }

    public void setCsLimitTr1Pub(String csLimitTr1Pub) {
        this.csLimitTr1Pub = csLimitTr1Pub;
    }

    public int getCsLimitTr2() {
        return csLimitTr2;
    }

    public void setCsLimitTr2(int csLimitTr2) {
        this.csLimitTr2 = csLimitTr2;
    }

    public String getCsLimitTr2Pub() {
        return csLimitTr2Pub;
    }

    public void setCsLimitTr2Pub(String csLimitTr2Pub) {
        this.csLimitTr2Pub = csLimitTr2Pub;
    }

    public int getCsLimitTr3() {
        return csLimitTr3;
    }

    public void setCsLimitTr3(int csLimitTr3) {
        this.csLimitTr3 = csLimitTr3;
    }

    public String getCsLimitTr3Pub() {
        return csLimitTr3Pub;
    }

    public void setCsLimitTr3Pub(String csLimitTr3Pub) {
        this.csLimitTr3Pub = csLimitTr3Pub;
    }

    public Money getCsClimit() {
        return csClimit;
    }

    public void setCsClimit(Money csClimit) {
        this.csClimit = csClimit;
    }

    public Boolean getCsContresp() {
        return csContresp;
    }

    public void setCsContresp(Boolean csContresp) {
        this.csContresp = csContresp;
    }

    public Money getCsDeposit() {
        return csDeposit;
    }

    public void setCsDeposit(Money csDeposit) {
        this.csDeposit = csDeposit;
    }

    public Boolean getCsDunning() {
        return csDunning;
    }

    public void setCsDunning(Boolean csDunning) {
        this.csDunning = csDunning;
    }

    public Boolean getCsPrepayment() {
        return csPrepayment;
    }

    public void setCsPrepayment(Boolean csPrepayment) {
        this.csPrepayment = csPrepayment;
    }

    public int getCsFcId() {
        return csFcId;
    }

    public void setCsFcId(int csFcId) {
        this.csFcId = csFcId;
    }

    public String getCsFcIdPub() {
        return csFcIdPub;
    }

    public void setCsFcIdPub(String csFcIdPub) {
        this.csFcIdPub = csFcIdPub;
    }

    public Money getCsCscurbalance() {
        return csCscurbalance;
    }

    public void setCsCscurbalance(Money csCscurbalance) {
        this.csCscurbalance = csCscurbalance;
    }

    public Money getCsPrevbalance() {
        return csPrevbalance;
    }

    public void setCsPrevbalance(Money csPrevbalance) {
        this.csPrevbalance = csPrevbalance;
    }

    public Money getCsUnbilledAmount() {
        return csUnbilledAmount;
    }

    public void setCsUnbilledAmount(Money csUnbilledAmount) {
        this.csUnbilledAmount = csUnbilledAmount;
    }

    public Long getCsId() {
        return csId;
    }

    public void setCsId(Long csId) {
        this.csId = csId;
    }

    public String getCsIdPub() {
        return csIdPub;
    }

    public void setCsIdPub(String csIdPub) {
        this.csIdPub = csIdPub;
    }

    public PartyRoleAssignments getPartyRoleAssignments() {
        return partyRoleAssignments;
    }

    public void setPartyRoleAssignments(PartyRoleAssignments partyRoleAssignments) {
        this.partyRoleAssignments = partyRoleAssignments;
    }

    public String getPartyType() {
        return partyType;
    }

    public void setPartyType(String partyType) {
        this.partyType = partyType;
    }

    public XMLGregorianCalendar getCsCreationDate() {
        return csCreationDate;
    }

    public void setCsCreationDate(XMLGregorianCalendar csCreationDate) {
        this.csCreationDate = csCreationDate;
    }

    public Boolean getPerformCreditScoring() {
        return performCreditScoring;
    }

    public void setPerformCreditScoring(Boolean performCreditScoring) {
        this.performCreditScoring = performCreditScoring;
    }
}

