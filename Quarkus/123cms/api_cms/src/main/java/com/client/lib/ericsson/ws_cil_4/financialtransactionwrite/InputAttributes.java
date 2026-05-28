
package com.client.lib.ericsson.ws_cil_4.financialtransactionwrite;

import com.client.lib.lhsws.money.Money;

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
 * &lt;complexType name="inputAttributes">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="transactionRefnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="secTransactionId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="targetCsId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="targetCsIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="targetCsCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="transDocumentId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="entryDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="refDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="glAccount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="glAccountDis" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="glAccountPayDis" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="useCaseCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="reversalFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="handlingReasonId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="handlingReasonPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="remark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="payMethodId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="payMethodIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="batchNumber" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="bankId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="bankname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="bankAccount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="bankSubaccount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="validThrough" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="applyBankCharge" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="applyHandlingCharge" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="suspendDdebit" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="bankChargeAmount" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="handlingChargeAmount" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="exchangeRateDoc" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="amountCashPay" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountDiscountPay" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountPayDiscountPay" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="buId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="docGlAccount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="postingPeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="extSystem" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="transItems" type="{http://ericsson.com/services/ws_CIL_4/financialtransactionwrite}transItemsRequest" minOccurs="0"/>
 *         &lt;element name="details" type="{http://ericsson.com/services/ws_CIL_4/financialtransactionwrite}detailsRequest" minOccurs="0"/>
 *         &lt;element name="convDateInFc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="convDateCoCm" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="convDateCreateFc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="convDateCreateCo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="convRateType" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="glacodeExcDiffInc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="glacodeExcDiffExp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "inputAttributes", propOrder = {

})
public class InputAttributes {

    protected String transactionRefnum;
    protected Long transactionId;
    protected Long secTransactionId;
    protected Long csId;
    protected String csIdPub;
    protected Long targetCsId;
    protected String targetCsIdPub;
    protected String targetCsCode;
    protected Long transDocumentId;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar entryDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar refDate;
    protected String glAccount;
    protected String glAccountDis;
    protected String glAccountPayDis;
    protected String useCaseCode;
    protected Boolean reversalFlag;
    protected Long handlingReasonId;
    protected String handlingReasonPub;
    protected String remark;
    protected Long payMethodId;
    protected String payMethodIdPub;
    protected Long batchNumber;
    protected Long bankId;
    protected String bankname;
    protected String bankAccount;
    protected String bankSubaccount;
    protected String validThrough;
    protected Boolean applyBankCharge;
    protected Boolean applyHandlingCharge;
    protected Boolean suspendDdebit;
    protected Money bankChargeAmount;
    protected Money handlingChargeAmount;
    protected Long exchangeRateDoc;
    protected Money amountCashPay;
    protected Money amountDiscountPay;
    protected Money amountPayDiscountPay;
    protected Long buId;
    protected String docGlAccount;
    protected String postingPeriod;
    protected String extSystem;
    protected TransItemsRequest transItems;
    protected DetailsRequest details;
    protected String convDateInFc;
    protected String convDateCoCm;
    protected String convDateCreateFc;
    protected String convDateCreateCo;
    protected Long convRateType;
    protected String glacodeExcDiffInc;
    protected String glacodeExcDiffExp;

    /**
     * Obtient la valeur de la propriété transactionRefnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionRefnum() {
        return transactionRefnum;
    }

    /**
     * Définit la valeur de la propriété transactionRefnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionRefnum(String value) {
        this.transactionRefnum = value;
    }

    /**
     * Obtient la valeur de la propriété transactionId.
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
     * Définit la valeur de la propriété transactionId.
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
     * Obtient la valeur de la propriété secTransactionId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSecTransactionId() {
        return secTransactionId;
    }

    /**
     * Définit la valeur de la propriété secTransactionId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSecTransactionId(Long value) {
        this.secTransactionId = value;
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
     * Obtient la valeur de la propriété targetCsId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getTargetCsId() {
        return targetCsId;
    }

    /**
     * Définit la valeur de la propriété targetCsId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setTargetCsId(Long value) {
        this.targetCsId = value;
    }

    /**
     * Obtient la valeur de la propriété targetCsIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTargetCsIdPub() {
        return targetCsIdPub;
    }

    /**
     * Définit la valeur de la propriété targetCsIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTargetCsIdPub(String value) {
        this.targetCsIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété targetCsCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTargetCsCode() {
        return targetCsCode;
    }

    /**
     * Définit la valeur de la propriété targetCsCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTargetCsCode(String value) {
        this.targetCsCode = value;
    }

    /**
     * Obtient la valeur de la propriété transDocumentId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getTransDocumentId() {
        return transDocumentId;
    }

    /**
     * Définit la valeur de la propriété transDocumentId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setTransDocumentId(Long value) {
        this.transDocumentId = value;
    }

    /**
     * Obtient la valeur de la propriété entryDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEntryDate() {
        return entryDate;
    }

    /**
     * Définit la valeur de la propriété entryDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEntryDate(XMLGregorianCalendar value) {
        this.entryDate = value;
    }

    /**
     * Obtient la valeur de la propriété refDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getRefDate() {
        return refDate;
    }

    /**
     * Définit la valeur de la propriété refDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setRefDate(XMLGregorianCalendar value) {
        this.refDate = value;
    }

    /**
     * Obtient la valeur de la propriété glAccount.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGlAccount() {
        return glAccount;
    }

    /**
     * Définit la valeur de la propriété glAccount.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGlAccount(String value) {
        this.glAccount = value;
    }

    /**
     * Obtient la valeur de la propriété glAccountDis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGlAccountDis() {
        return glAccountDis;
    }

    /**
     * Définit la valeur de la propriété glAccountDis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGlAccountDis(String value) {
        this.glAccountDis = value;
    }

    /**
     * Obtient la valeur de la propriété glAccountPayDis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGlAccountPayDis() {
        return glAccountPayDis;
    }

    /**
     * Définit la valeur de la propriété glAccountPayDis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGlAccountPayDis(String value) {
        this.glAccountPayDis = value;
    }

    /**
     * Obtient la valeur de la propriété useCaseCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUseCaseCode() {
        return useCaseCode;
    }

    /**
     * Définit la valeur de la propriété useCaseCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUseCaseCode(String value) {
        this.useCaseCode = value;
    }

    /**
     * Obtient la valeur de la propriété reversalFlag.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isReversalFlag() {
        return reversalFlag;
    }

    /**
     * Définit la valeur de la propriété reversalFlag.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setReversalFlag(Boolean value) {
        this.reversalFlag = value;
    }

    /**
     * Obtient la valeur de la propriété handlingReasonId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHandlingReasonId() {
        return handlingReasonId;
    }

    /**
     * Définit la valeur de la propriété handlingReasonId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHandlingReasonId(Long value) {
        this.handlingReasonId = value;
    }

    /**
     * Obtient la valeur de la propriété handlingReasonPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHandlingReasonPub() {
        return handlingReasonPub;
    }

    /**
     * Définit la valeur de la propriété handlingReasonPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHandlingReasonPub(String value) {
        this.handlingReasonPub = value;
    }

    /**
     * Obtient la valeur de la propriété remark.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRemark() {
        return remark;
    }

    /**
     * Définit la valeur de la propriété remark.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRemark(String value) {
        this.remark = value;
    }

    /**
     * Obtient la valeur de la propriété payMethodId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPayMethodId() {
        return payMethodId;
    }

    /**
     * Définit la valeur de la propriété payMethodId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPayMethodId(Long value) {
        this.payMethodId = value;
    }

    /**
     * Obtient la valeur de la propriété payMethodIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPayMethodIdPub() {
        return payMethodIdPub;
    }

    /**
     * Définit la valeur de la propriété payMethodIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPayMethodIdPub(String value) {
        this.payMethodIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété batchNumber.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBatchNumber() {
        return batchNumber;
    }

    /**
     * Définit la valeur de la propriété batchNumber.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBatchNumber(Long value) {
        this.batchNumber = value;
    }

    /**
     * Obtient la valeur de la propriété bankId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBankId() {
        return bankId;
    }

    /**
     * Définit la valeur de la propriété bankId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBankId(Long value) {
        this.bankId = value;
    }

    /**
     * Obtient la valeur de la propriété bankname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBankname() {
        return bankname;
    }

    /**
     * Définit la valeur de la propriété bankname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBankname(String value) {
        this.bankname = value;
    }

    /**
     * Obtient la valeur de la propriété bankAccount.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBankAccount() {
        return bankAccount;
    }

    /**
     * Définit la valeur de la propriété bankAccount.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBankAccount(String value) {
        this.bankAccount = value;
    }

    /**
     * Obtient la valeur de la propriété bankSubaccount.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBankSubaccount() {
        return bankSubaccount;
    }

    /**
     * Définit la valeur de la propriété bankSubaccount.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBankSubaccount(String value) {
        this.bankSubaccount = value;
    }

    /**
     * Obtient la valeur de la propriété validThrough.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValidThrough() {
        return validThrough;
    }

    /**
     * Définit la valeur de la propriété validThrough.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValidThrough(String value) {
        this.validThrough = value;
    }

    /**
     * Obtient la valeur de la propriété applyBankCharge.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isApplyBankCharge() {
        return applyBankCharge;
    }

    /**
     * Définit la valeur de la propriété applyBankCharge.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setApplyBankCharge(Boolean value) {
        this.applyBankCharge = value;
    }

    /**
     * Obtient la valeur de la propriété applyHandlingCharge.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isApplyHandlingCharge() {
        return applyHandlingCharge;
    }

    /**
     * Définit la valeur de la propriété applyHandlingCharge.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setApplyHandlingCharge(Boolean value) {
        this.applyHandlingCharge = value;
    }

    /**
     * Obtient la valeur de la propriété suspendDdebit.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isSuspendDdebit() {
        return suspendDdebit;
    }

    /**
     * Définit la valeur de la propriété suspendDdebit.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setSuspendDdebit(Boolean value) {
        this.suspendDdebit = value;
    }

    /**
     * Obtient la valeur de la propriété bankChargeAmount.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getBankChargeAmount() {
        return bankChargeAmount;
    }

    /**
     * Définit la valeur de la propriété bankChargeAmount.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setBankChargeAmount(Money value) {
        this.bankChargeAmount = value;
    }

    /**
     * Obtient la valeur de la propriété handlingChargeAmount.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getHandlingChargeAmount() {
        return handlingChargeAmount;
    }

    /**
     * Définit la valeur de la propriété handlingChargeAmount.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setHandlingChargeAmount(Money value) {
        this.handlingChargeAmount = value;
    }

    /**
     * Obtient la valeur de la propriété exchangeRateDoc.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getExchangeRateDoc() {
        return exchangeRateDoc;
    }

    /**
     * Définit la valeur de la propriété exchangeRateDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setExchangeRateDoc(Long value) {
        this.exchangeRateDoc = value;
    }

    /**
     * Obtient la valeur de la propriété amountCashPay.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountCashPay() {
        return amountCashPay;
    }

    /**
     * Définit la valeur de la propriété amountCashPay.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountCashPay(Money value) {
        this.amountCashPay = value;
    }

    /**
     * Obtient la valeur de la propriété amountDiscountPay.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountDiscountPay() {
        return amountDiscountPay;
    }

    /**
     * Définit la valeur de la propriété amountDiscountPay.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountDiscountPay(Money value) {
        this.amountDiscountPay = value;
    }

    /**
     * Obtient la valeur de la propriété amountPayDiscountPay.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountPayDiscountPay() {
        return amountPayDiscountPay;
    }

    /**
     * Définit la valeur de la propriété amountPayDiscountPay.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountPayDiscountPay(Money value) {
        this.amountPayDiscountPay = value;
    }

    /**
     * Obtient la valeur de la propriété buId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBuId() {
        return buId;
    }

    /**
     * Définit la valeur de la propriété buId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBuId(Long value) {
        this.buId = value;
    }

    /**
     * Obtient la valeur de la propriété docGlAccount.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocGlAccount() {
        return docGlAccount;
    }

    /**
     * Définit la valeur de la propriété docGlAccount.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocGlAccount(String value) {
        this.docGlAccount = value;
    }

    /**
     * Obtient la valeur de la propriété postingPeriod.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPostingPeriod() {
        return postingPeriod;
    }

    /**
     * Définit la valeur de la propriété postingPeriod.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPostingPeriod(String value) {
        this.postingPeriod = value;
    }

    /**
     * Obtient la valeur de la propriété extSystem.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExtSystem() {
        return extSystem;
    }

    /**
     * Définit la valeur de la propriété extSystem.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExtSystem(String value) {
        this.extSystem = value;
    }

    /**
     * Obtient la valeur de la propriété transItems.
     * 
     * @return
     *     possible object is
     *     {@link TransItemsRequest }
     *     
     */
    public TransItemsRequest getTransItems() {
        return transItems;
    }

    /**
     * Définit la valeur de la propriété transItems.
     * 
     * @param value
     *     allowed object is
     *     {@link TransItemsRequest }
     *     
     */
    public void setTransItems(TransItemsRequest value) {
        this.transItems = value;
    }

    /**
     * Obtient la valeur de la propriété details.
     * 
     * @return
     *     possible object is
     *     {@link DetailsRequest }
     *     
     */
    public DetailsRequest getDetails() {
        return details;
    }

    /**
     * Définit la valeur de la propriété details.
     * 
     * @param value
     *     allowed object is
     *     {@link DetailsRequest }
     *     
     */
    public void setDetails(DetailsRequest value) {
        this.details = value;
    }

    /**
     * Obtient la valeur de la propriété convDateInFc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConvDateInFc() {
        return convDateInFc;
    }

    /**
     * Définit la valeur de la propriété convDateInFc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConvDateInFc(String value) {
        this.convDateInFc = value;
    }

    /**
     * Obtient la valeur de la propriété convDateCoCm.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConvDateCoCm() {
        return convDateCoCm;
    }

    /**
     * Définit la valeur de la propriété convDateCoCm.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConvDateCoCm(String value) {
        this.convDateCoCm = value;
    }

    /**
     * Obtient la valeur de la propriété convDateCreateFc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConvDateCreateFc() {
        return convDateCreateFc;
    }

    /**
     * Définit la valeur de la propriété convDateCreateFc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConvDateCreateFc(String value) {
        this.convDateCreateFc = value;
    }

    /**
     * Obtient la valeur de la propriété convDateCreateCo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConvDateCreateCo() {
        return convDateCreateCo;
    }

    /**
     * Définit la valeur de la propriété convDateCreateCo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConvDateCreateCo(String value) {
        this.convDateCreateCo = value;
    }

    /**
     * Obtient la valeur de la propriété convRateType.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getConvRateType() {
        return convRateType;
    }

    /**
     * Définit la valeur de la propriété convRateType.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setConvRateType(Long value) {
        this.convRateType = value;
    }

    /**
     * Obtient la valeur de la propriété glacodeExcDiffInc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGlacodeExcDiffInc() {
        return glacodeExcDiffInc;
    }

    /**
     * Définit la valeur de la propriété glacodeExcDiffInc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGlacodeExcDiffInc(String value) {
        this.glacodeExcDiffInc = value;
    }

    /**
     * Obtient la valeur de la propriété glacodeExcDiffExp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGlacodeExcDiffExp() {
        return glacodeExcDiffExp;
    }

    /**
     * Définit la valeur de la propriété glacodeExcDiffExp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGlacodeExcDiffExp(String value) {
        this.glacodeExcDiffExp = value;
    }

}
