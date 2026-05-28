package com.client.lib.ericsson.ws_cil_5.customercreate;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;



/**
 * <p>Classe Java pour customernew complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="customerNew">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="paymentResp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="isIndividualOverdiscDisabled" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="prgCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="costId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csPassword" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCrcheckAgreed" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="custcatCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csBillcycle" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csClimit" type="{http://www.w3.org/2001/XMLSchema}money" minOccurs="0"/>
 *         &lt;element name="csDeposit" type="{http://www.w3.org/2001/XMLSchema}money" minOccurs="0"/>
 *         &lt;element name="csDunning" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csPrepayment" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="partyRoleAssignments" type="{http://www.w3.org/2001/XMLSchema}itemsParty" minOccurs="0"/>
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
@XmlType(name = "customerNew", namespace = "http://ericsson.com/services/ws_CIL_5/customernew",propOrder = {

})
public class CustomerNew {
    protected Boolean paymentResp;
    protected Boolean isIndividualOverdiscDisabled;
    protected int prgCode;
    protected int rpcode;
    protected int costId;
    protected String csPassword;
    protected Boolean csCrcheckAgreed;
    protected int custcatCode;
    protected int csBillcycle;
    protected Money csClimit;
    protected Money csDeposit;
    protected Boolean csDunning;
    protected Boolean csPrepayment;
    protected Long csId;
    protected String csIdPub;
    protected ItemParty partyRoleAssignments;
    protected String partyType;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar csCreationDate;
    protected Boolean performCreditScoring;

    public Boolean getPaymentResp() {
        return paymentResp;
    }

    public void setPaymentResp(Boolean paymentResp) {
        this.paymentResp = paymentResp;
    }

    public Boolean getIndividualOverdiscDisabled() {
        return isIndividualOverdiscDisabled;
    }

    public void setIndividualOverdiscDisabled(Boolean individualOverdiscDisabled) {
        isIndividualOverdiscDisabled = individualOverdiscDisabled;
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

    public int getCostId() {
        return costId;
    }

    public void setCostId(int costId) {
        this.costId = costId;
    }

    public String getCsPassword() {
        return csPassword;
    }

    public void setCsPassword(String csPassword) {
        this.csPassword = csPassword;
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

    public int getCsBillcycle() {
        return csBillcycle;
    }

    public void setCsBillcycle(int csBillcycle) {
        this.csBillcycle = csBillcycle;
    }

    public Money getCsClimit() {
        return csClimit;
    }

    public void setCsClimit(Money csClimit) {
        this.csClimit = csClimit;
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

    public ItemParty getPartyRoleAssignments() {
        return partyRoleAssignments;
    }

    public void setPartyRoleAssignments(ItemParty partyRoleAssignments) {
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

