
package com.client.lib.ericsson.ws_cil_5.financialdocumentread;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;

import com.client.lib.ericsson.ws_reponse.WsReponse;
import com.client.lib.lhsws.money.Money;



/**
 * <p>Classe Java pour financialDocumentReadResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="financialDocumentReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="documentCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="documentId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="billingAccountId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="billingAccountCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="docType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="docCreditDebitType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="imageGenerated" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="extDocumentCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="buId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="entryDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="dueDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="refDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="extRefDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="discountDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="cancelDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="cancel" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="assDocumentId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="assDocumentCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="documentIdDepositRequest" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="documentCodeDepositRequest" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="user" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="modify" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="postingDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="postingPeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="glaccount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="directDebit" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="complaintDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="complaint" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rsId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rsIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="documentAmountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="openAmountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="takenDiscountAmountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="taxAmountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="docCurrId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="docCurrIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="proposedPayCurrId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="proposedPayCurrIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="proposedPayDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="discountBase" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="paymentModeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="documentProcessingStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="incomingDocPricingType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="incomingDocTaxPerItem" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="remark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="convDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="docConvRatetype" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="extSystem" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="purpose" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="refDoc" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="revDocument" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="revDocumentId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="revDocumentCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="paymentInstrId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="paymentInstrIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="currPaymentInstrStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="docItems" type="{http://ericsson.com/services/ws_CIL_5/financialdocumentread}docItemsResponse" minOccurs="0"/>
 *         &lt;element name="taxItems" type="{http://ericsson.com/services/ws_CIL_5/financialdocumentread}taxItemsResponse" minOccurs="0"/>
 *         &lt;element name="documentProcessingStatusHistory" type="{http://ericsson.com/services/ws_CIL_5/financialdocumentread}documentProcessingStatusHistoryResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "financialDocumentReadResponse", propOrder = {

})
@XmlRootElement(name = "financialDocumentReadResponse")
public class FinancialDocumentReadResponse extends WsReponse {

    protected String documentCode;
    protected Long documentId;
    protected Long csId;
    protected String csIdPub;
    protected Long coId;
    protected String coIdPub;
    protected Long billingAccountId;
    protected String billingAccountCode;
    protected String docType;
    protected String docCreditDebitType;
    protected Boolean imageGenerated;
    protected String extDocumentCode;
    protected Long buId;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar entryDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar dueDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar refDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar extRefDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar discountDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar cancelDate;
    protected Boolean cancel;
    protected Long assDocumentId;
    protected String assDocumentCode;
    protected Long documentIdDepositRequest;
    protected String documentCodeDepositRequest;
    protected String user;
    protected Boolean modify;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar postingDate;
    protected String postingPeriod;
    protected String glaccount;
    protected Boolean directDebit;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar complaintDate;
    protected String complaint;
    protected Long rsId;
    protected String rsIdPub;
    protected Money documentAmountDoc;
    protected Money openAmountDoc;
    protected Money takenDiscountAmountDoc;
    protected Money taxAmountDoc;
    protected Long docCurrId;
    protected String docCurrIdPub;
    protected Long proposedPayCurrId;
    protected String proposedPayCurrIdPub;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar proposedPayDate;
    protected Money discountBase;
    protected Long paymentModeId;
    protected String documentProcessingStatus;
    protected String incomingDocPricingType;
    protected Boolean incomingDocTaxPerItem;
    protected String remark;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar convDate;
    protected Long docConvRatetype;
    protected String extSystem;
    protected String purpose;
    protected Boolean refDoc;
    protected Boolean revDocument;
    protected Long revDocumentId;
    protected String revDocumentCode;
    protected Long paymentInstrId;
    protected String paymentInstrIdPub;
    protected String currPaymentInstrStatus;
    protected DocItemsResponse docItems;
    protected TaxItemsResponse taxItems;
    protected DocumentProcessingStatusHistoryResponse documentProcessingStatusHistory;

    /**
     * Obtient la valeur de la propriété documentCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumentCode() {
        return documentCode;
    }

    /**
     * Définit la valeur de la propriété documentCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumentCode(String value) {
        this.documentCode = value;
    }

    /**
     * Obtient la valeur de la propriété documentId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDocumentId() {
        return documentId;
    }

    /**
     * Définit la valeur de la propriété documentId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDocumentId(Long value) {
        this.documentId = value;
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
     * Obtient la valeur de la propriété billingAccountId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBillingAccountId() {
        return billingAccountId;
    }

    /**
     * Définit la valeur de la propriété billingAccountId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBillingAccountId(Long value) {
        this.billingAccountId = value;
    }

    /**
     * Obtient la valeur de la propriété billingAccountCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillingAccountCode() {
        return billingAccountCode;
    }

    /**
     * Définit la valeur de la propriété billingAccountCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillingAccountCode(String value) {
        this.billingAccountCode = value;
    }

    /**
     * Obtient la valeur de la propriété docType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocType() {
        return docType;
    }

    /**
     * Définit la valeur de la propriété docType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocType(String value) {
        this.docType = value;
    }

    /**
     * Obtient la valeur de la propriété docCreditDebitType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocCreditDebitType() {
        return docCreditDebitType;
    }

    /**
     * Définit la valeur de la propriété docCreditDebitType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocCreditDebitType(String value) {
        this.docCreditDebitType = value;
    }

    /**
     * Obtient la valeur de la propriété imageGenerated.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isImageGenerated() {
        return imageGenerated;
    }

    /**
     * Définit la valeur de la propriété imageGenerated.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setImageGenerated(Boolean value) {
        this.imageGenerated = value;
    }

    /**
     * Obtient la valeur de la propriété extDocumentCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExtDocumentCode() {
        return extDocumentCode;
    }

    /**
     * Définit la valeur de la propriété extDocumentCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExtDocumentCode(String value) {
        this.extDocumentCode = value;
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
     * Obtient la valeur de la propriété dueDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDueDate() {
        return dueDate;
    }

    /**
     * Définit la valeur de la propriété dueDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDueDate(XMLGregorianCalendar value) {
        this.dueDate = value;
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
     * Obtient la valeur de la propriété extRefDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getExtRefDate() {
        return extRefDate;
    }

    /**
     * Définit la valeur de la propriété extRefDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setExtRefDate(XMLGregorianCalendar value) {
        this.extRefDate = value;
    }

    /**
     * Obtient la valeur de la propriété discountDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDiscountDate() {
        return discountDate;
    }

    /**
     * Définit la valeur de la propriété discountDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDiscountDate(XMLGregorianCalendar value) {
        this.discountDate = value;
    }

    /**
     * Obtient la valeur de la propriété cancelDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCancelDate() {
        return cancelDate;
    }

    /**
     * Définit la valeur de la propriété cancelDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCancelDate(XMLGregorianCalendar value) {
        this.cancelDate = value;
    }

    /**
     * Obtient la valeur de la propriété cancel.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCancel() {
        return cancel;
    }

    /**
     * Définit la valeur de la propriété cancel.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCancel(Boolean value) {
        this.cancel = value;
    }

    /**
     * Obtient la valeur de la propriété assDocumentId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAssDocumentId() {
        return assDocumentId;
    }

    /**
     * Définit la valeur de la propriété assDocumentId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAssDocumentId(Long value) {
        this.assDocumentId = value;
    }

    /**
     * Obtient la valeur de la propriété assDocumentCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAssDocumentCode() {
        return assDocumentCode;
    }

    /**
     * Définit la valeur de la propriété assDocumentCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAssDocumentCode(String value) {
        this.assDocumentCode = value;
    }

    /**
     * Obtient la valeur de la propriété documentIdDepositRequest.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDocumentIdDepositRequest() {
        return documentIdDepositRequest;
    }

    /**
     * Définit la valeur de la propriété documentIdDepositRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDocumentIdDepositRequest(Long value) {
        this.documentIdDepositRequest = value;
    }

    /**
     * Obtient la valeur de la propriété documentCodeDepositRequest.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumentCodeDepositRequest() {
        return documentCodeDepositRequest;
    }

    /**
     * Définit la valeur de la propriété documentCodeDepositRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumentCodeDepositRequest(String value) {
        this.documentCodeDepositRequest = value;
    }

    /**
     * Obtient la valeur de la propriété user.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUser() {
        return user;
    }

    /**
     * Définit la valeur de la propriété user.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUser(String value) {
        this.user = value;
    }

    /**
     * Obtient la valeur de la propriété modify.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isModify() {
        return modify;
    }

    /**
     * Définit la valeur de la propriété modify.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setModify(Boolean value) {
        this.modify = value;
    }

    /**
     * Obtient la valeur de la propriété postingDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPostingDate() {
        return postingDate;
    }

    /**
     * Définit la valeur de la propriété postingDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPostingDate(XMLGregorianCalendar value) {
        this.postingDate = value;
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
     * Obtient la valeur de la propriété glaccount.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGlaccount() {
        return glaccount;
    }

    /**
     * Définit la valeur de la propriété glaccount.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGlaccount(String value) {
        this.glaccount = value;
    }

    /**
     * Obtient la valeur de la propriété directDebit.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isDirectDebit() {
        return directDebit;
    }

    /**
     * Définit la valeur de la propriété directDebit.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setDirectDebit(Boolean value) {
        this.directDebit = value;
    }

    /**
     * Obtient la valeur de la propriété complaintDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getComplaintDate() {
        return complaintDate;
    }

    /**
     * Définit la valeur de la propriété complaintDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setComplaintDate(XMLGregorianCalendar value) {
        this.complaintDate = value;
    }

    /**
     * Obtient la valeur de la propriété complaint.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComplaint() {
        return complaint;
    }

    /**
     * Définit la valeur de la propriété complaint.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComplaint(String value) {
        this.complaint = value;
    }

    /**
     * Obtient la valeur de la propriété rsId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRsId() {
        return rsId;
    }

    /**
     * Définit la valeur de la propriété rsId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRsId(Long value) {
        this.rsId = value;
    }

    /**
     * Obtient la valeur de la propriété rsIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRsIdPub() {
        return rsIdPub;
    }

    /**
     * Définit la valeur de la propriété rsIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRsIdPub(String value) {
        this.rsIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété documentAmountDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getDocumentAmountDoc() {
        return documentAmountDoc;
    }

    /**
     * Définit la valeur de la propriété documentAmountDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setDocumentAmountDoc(Money value) {
        this.documentAmountDoc = value;
    }

    /**
     * Obtient la valeur de la propriété openAmountDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getOpenAmountDoc() {
        return openAmountDoc;
    }

    /**
     * Définit la valeur de la propriété openAmountDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setOpenAmountDoc(Money value) {
        this.openAmountDoc = value;
    }

    /**
     * Obtient la valeur de la propriété takenDiscountAmountDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getTakenDiscountAmountDoc() {
        return takenDiscountAmountDoc;
    }

    /**
     * Définit la valeur de la propriété takenDiscountAmountDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setTakenDiscountAmountDoc(Money value) {
        this.takenDiscountAmountDoc = value;
    }

    /**
     * Obtient la valeur de la propriété taxAmountDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getTaxAmountDoc() {
        return taxAmountDoc;
    }

    /**
     * Définit la valeur de la propriété taxAmountDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setTaxAmountDoc(Money value) {
        this.taxAmountDoc = value;
    }

    /**
     * Obtient la valeur de la propriété docCurrId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDocCurrId() {
        return docCurrId;
    }

    /**
     * Définit la valeur de la propriété docCurrId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDocCurrId(Long value) {
        this.docCurrId = value;
    }

    /**
     * Obtient la valeur de la propriété docCurrIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocCurrIdPub() {
        return docCurrIdPub;
    }

    /**
     * Définit la valeur de la propriété docCurrIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocCurrIdPub(String value) {
        this.docCurrIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété proposedPayCurrId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getProposedPayCurrId() {
        return proposedPayCurrId;
    }

    /**
     * Définit la valeur de la propriété proposedPayCurrId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setProposedPayCurrId(Long value) {
        this.proposedPayCurrId = value;
    }

    /**
     * Obtient la valeur de la propriété proposedPayCurrIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProposedPayCurrIdPub() {
        return proposedPayCurrIdPub;
    }

    /**
     * Définit la valeur de la propriété proposedPayCurrIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProposedPayCurrIdPub(String value) {
        this.proposedPayCurrIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété proposedPayDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getProposedPayDate() {
        return proposedPayDate;
    }

    /**
     * Définit la valeur de la propriété proposedPayDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setProposedPayDate(XMLGregorianCalendar value) {
        this.proposedPayDate = value;
    }

    /**
     * Obtient la valeur de la propriété discountBase.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getDiscountBase() {
        return discountBase;
    }

    /**
     * Définit la valeur de la propriété discountBase.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setDiscountBase(Money value) {
        this.discountBase = value;
    }

    /**
     * Obtient la valeur de la propriété paymentModeId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPaymentModeId() {
        return paymentModeId;
    }

    /**
     * Définit la valeur de la propriété paymentModeId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPaymentModeId(Long value) {
        this.paymentModeId = value;
    }

    /**
     * Obtient la valeur de la propriété documentProcessingStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumentProcessingStatus() {
        return documentProcessingStatus;
    }

    /**
     * Définit la valeur de la propriété documentProcessingStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumentProcessingStatus(String value) {
        this.documentProcessingStatus = value;
    }

    /**
     * Obtient la valeur de la propriété incomingDocPricingType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIncomingDocPricingType() {
        return incomingDocPricingType;
    }

    /**
     * Définit la valeur de la propriété incomingDocPricingType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIncomingDocPricingType(String value) {
        this.incomingDocPricingType = value;
    }

    /**
     * Obtient la valeur de la propriété incomingDocTaxPerItem.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isIncomingDocTaxPerItem() {
        return incomingDocTaxPerItem;
    }

    /**
     * Définit la valeur de la propriété incomingDocTaxPerItem.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setIncomingDocTaxPerItem(Boolean value) {
        this.incomingDocTaxPerItem = value;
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
     * Obtient la valeur de la propriété convDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getConvDate() {
        return convDate;
    }

    /**
     * Définit la valeur de la propriété convDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setConvDate(XMLGregorianCalendar value) {
        this.convDate = value;
    }

    /**
     * Obtient la valeur de la propriété docConvRatetype.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDocConvRatetype() {
        return docConvRatetype;
    }

    /**
     * Définit la valeur de la propriété docConvRatetype.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDocConvRatetype(Long value) {
        this.docConvRatetype = value;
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
     * Obtient la valeur de la propriété purpose.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPurpose() {
        return purpose;
    }

    /**
     * Définit la valeur de la propriété purpose.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPurpose(String value) {
        this.purpose = value;
    }

    /**
     * Obtient la valeur de la propriété refDoc.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isRefDoc() {
        return refDoc;
    }

    /**
     * Définit la valeur de la propriété refDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setRefDoc(Boolean value) {
        this.refDoc = value;
    }

    /**
     * Obtient la valeur de la propriété revDocument.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isRevDocument() {
        return revDocument;
    }

    /**
     * Définit la valeur de la propriété revDocument.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setRevDocument(Boolean value) {
        this.revDocument = value;
    }

    /**
     * Obtient la valeur de la propriété revDocumentId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRevDocumentId() {
        return revDocumentId;
    }

    /**
     * Définit la valeur de la propriété revDocumentId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRevDocumentId(Long value) {
        this.revDocumentId = value;
    }

    /**
     * Obtient la valeur de la propriété revDocumentCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRevDocumentCode() {
        return revDocumentCode;
    }

    /**
     * Définit la valeur de la propriété revDocumentCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRevDocumentCode(String value) {
        this.revDocumentCode = value;
    }

    /**
     * Obtient la valeur de la propriété paymentInstrId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPaymentInstrId() {
        return paymentInstrId;
    }

    /**
     * Définit la valeur de la propriété paymentInstrId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPaymentInstrId(Long value) {
        this.paymentInstrId = value;
    }

    /**
     * Obtient la valeur de la propriété paymentInstrIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentInstrIdPub() {
        return paymentInstrIdPub;
    }

    /**
     * Définit la valeur de la propriété paymentInstrIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentInstrIdPub(String value) {
        this.paymentInstrIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété currPaymentInstrStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrPaymentInstrStatus() {
        return currPaymentInstrStatus;
    }

    /**
     * Définit la valeur de la propriété currPaymentInstrStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrPaymentInstrStatus(String value) {
        this.currPaymentInstrStatus = value;
    }

    /**
     * Obtient la valeur de la propriété docItems.
     * 
     * @return
     *     possible object is
     *     {@link DocItemsResponse }
     *     
     */
    public DocItemsResponse getDocItems() {
        return docItems;
    }

    /**
     * Définit la valeur de la propriété docItems.
     * 
     * @param value
     *     allowed object is
     *     {@link DocItemsResponse }
     *     
     */
    public void setDocItems(DocItemsResponse value) {
        this.docItems = value;
    }

    /**
     * Obtient la valeur de la propriété taxItems.
     * 
     * @return
     *     possible object is
     *     {@link TaxItemsResponse }
     *     
     */
    public TaxItemsResponse getTaxItems() {
        return taxItems;
    }

    /**
     * Définit la valeur de la propriété taxItems.
     * 
     * @param value
     *     allowed object is
     *     {@link TaxItemsResponse }
     *     
     */
    public void setTaxItems(TaxItemsResponse value) {
        this.taxItems = value;
    }

    /**
     * Obtient la valeur de la propriété documentProcessingStatusHistory.
     * 
     * @return
     *     possible object is
     *     {@link DocumentProcessingStatusHistoryResponse }
     *     
     */
    public DocumentProcessingStatusHistoryResponse getDocumentProcessingStatusHistory() {
        return documentProcessingStatusHistory;
    }

    /**
     * Définit la valeur de la propriété documentProcessingStatusHistory.
     * 
     * @param value
     *     allowed object is
     *     {@link DocumentProcessingStatusHistoryResponse }
     *     
     */
    public void setDocumentProcessingStatusHistory(DocumentProcessingStatusHistoryResponse value) {
        this.documentProcessingStatusHistory = value;
    }

}
