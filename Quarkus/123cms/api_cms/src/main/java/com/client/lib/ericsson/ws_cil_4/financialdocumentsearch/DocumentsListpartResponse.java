
package com.client.lib.ericsson.ws_cil_4.financialdocumentsearch;


import com.client.lib.lhsws.money.Money;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour documentsListpartResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="documentsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="documentId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="documentCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="extDocumentCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="extRefDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrLname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrFname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="billingAccountId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="billingAccountCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="docType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="docCreditDebitType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="assDocumentId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="buId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="entryDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="dueDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="refDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="convDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="proposedPayCurrId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="proposedPayCurrIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="proposedPayDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="proposedPayMethodId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="discountDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="complaintDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="complaint" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="collInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="rsId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="documentAmountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="openAmountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="takenDiscountAmountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="grantedDiscountAmountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="taxAmountDoc" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="glCurrency" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="refDoc" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="revDocument" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="reversed" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="imageGenerated" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="paymentModeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="documentProcessingStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="paymentInstrId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="paymentInstrIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="currPaymentInstrStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "documentsListpartResponse", propOrder = {

})
@XmlRootElement(name = "documentsListpartResponse")
public class DocumentsListpartResponse {

    protected Long documentId;
    protected String documentCode;
    protected String extDocumentCode;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar extRefDate;
    protected Long csId;
    protected String csIdPub;
    protected String csCode;
    protected String adrLname;
    protected String adrFname;
    protected String adrName;
    protected Long coId;
    protected String coIdPub;
    protected Long billingAccountId;
    protected String billingAccountCode;
    protected String docType;
    protected String docCreditDebitType;
    protected Long assDocumentId;
    protected Long buId;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar entryDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar dueDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar refDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar convDate;
    protected Long proposedPayCurrId;
    protected String proposedPayCurrIdPub;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar proposedPayDate;
    protected Long proposedPayMethodId;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar discountDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar complaintDate;
    protected String complaint;
    protected Boolean collInd;
    protected Long rsId;
    protected Money documentAmountDoc;
    protected Money openAmountDoc;
    protected Money takenDiscountAmountDoc;
    protected Money grantedDiscountAmountDoc;
    protected Money taxAmountDoc;
    protected Long glCurrency;
    protected Boolean refDoc;
    protected Boolean revDocument;
    protected Boolean reversed;
    protected Boolean imageGenerated;
    protected Long paymentModeId;
    protected String documentProcessingStatus;
    protected Long paymentInstrId;
    protected String paymentInstrIdPub;
    protected String currPaymentInstrStatus;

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
     * Obtient la valeur de la propriété csCode.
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
     * Définit la valeur de la propriété csCode.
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
     * Obtient la valeur de la propriété adrLname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrLname() {
        return adrLname;
    }

    /**
     * Définit la valeur de la propriété adrLname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrLname(String value) {
        this.adrLname = value;
    }

    /**
     * Obtient la valeur de la propriété adrFname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrFname() {
        return adrFname;
    }

    /**
     * Définit la valeur de la propriété adrFname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrFname(String value) {
        this.adrFname = value;
    }

    /**
     * Obtient la valeur de la propriété adrName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrName() {
        return adrName;
    }

    /**
     * Définit la valeur de la propriété adrName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrName(String value) {
        this.adrName = value;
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
     * Obtient la valeur de la propriété proposedPayMethodId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getProposedPayMethodId() {
        return proposedPayMethodId;
    }

    /**
     * Définit la valeur de la propriété proposedPayMethodId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setProposedPayMethodId(Long value) {
        this.proposedPayMethodId = value;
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
     * Obtient la valeur de la propriété collInd.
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
     * Définit la valeur de la propriété collInd.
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
     * Obtient la valeur de la propriété grantedDiscountAmountDoc.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getGrantedDiscountAmountDoc() {
        return grantedDiscountAmountDoc;
    }

    /**
     * Définit la valeur de la propriété grantedDiscountAmountDoc.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setGrantedDiscountAmountDoc(Money value) {
        this.grantedDiscountAmountDoc = value;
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
     * Obtient la valeur de la propriété glCurrency.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGlCurrency() {
        return glCurrency;
    }

    /**
     * Définit la valeur de la propriété glCurrency.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGlCurrency(Long value) {
        this.glCurrency = value;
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
     * Obtient la valeur de la propriété reversed.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isReversed() {
        return reversed;
    }

    /**
     * Définit la valeur de la propriété reversed.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setReversed(Boolean value) {
        this.reversed = value;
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

}
