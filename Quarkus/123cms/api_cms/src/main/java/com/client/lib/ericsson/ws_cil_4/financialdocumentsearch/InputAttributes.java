
package com.client.lib.ericsson.ws_cil_4.financialdocumentsearch;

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
 * &lt;complexType name="inputAttributes">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="ignoreBuInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="searcher" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrLname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrFname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="billingAccountId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="billingAccountCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="documentCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="docTypes" type="{http://ericsson.com/services/ws_CIL_4/financialdocumentsearch}docTypesRequest" minOccurs="0"/>
 *         &lt;element name="creditDebit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="documentStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="extDocumentCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="extRefDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="refDateFrom" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="refDateUntil" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="refDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="dueDateFrom" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="dueDateUntil" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="documentAmountDocMin" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="documentAmountDocMax" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="documentCurrId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="documentCurrIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="proposedPayCurrId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="proposedPayCurrIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="documentProcessingStatuses" type="{http://ericsson.com/services/ws_CIL_4/financialdocumentsearch}documentProcessingStatusesRequest" minOccurs="0"/>
 *         &lt;element name="proposedPayDateFrom" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="proposedPayDateUntil" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="proposedPayMethodId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="proposedPayMethodIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="excludePayInstr" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="billSeqno" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="extDocIdForRef" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="refDocIdForExt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="excludeReverseDn" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="invoiceTransfer" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="refundable" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="resultLimit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="disableResultLimit" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="flagCase" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="flagMatchcode" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="rootCsId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rootCsIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ordrRefDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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

    protected Boolean ignoreBuInd;
    protected String searcher;
    protected Long csId;
    protected String csIdPub;
    protected String csCode;
    protected String adrLname;
    protected String adrFname;
    protected String adrName;
    protected Long billingAccountId;
    protected String billingAccountCode;
    protected String documentCode;
    protected DocTypesRequest docTypes;
    protected String creditDebit;
    protected String documentStatus;
    protected String extDocumentCode;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar extRefDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar refDateFrom;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar refDateUntil;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar refDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar dueDateFrom;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar dueDateUntil;
    protected Double documentAmountDocMin;
    protected Double documentAmountDocMax;
    protected Long documentCurrId;
    protected String documentCurrIdPub;
    protected Long proposedPayCurrId;
    protected String proposedPayCurrIdPub;
    protected DocumentProcessingStatusesRequest documentProcessingStatuses;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar proposedPayDateFrom;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar proposedPayDateUntil;
    protected Long proposedPayMethodId;
    protected String proposedPayMethodIdPub;
    protected Boolean excludePayInstr;
    protected Long billSeqno;
    protected Long extDocIdForRef;
    protected Long refDocIdForExt;
    protected Boolean excludeReverseDn;
    protected Boolean invoiceTransfer;
    protected Boolean refundable;
    protected BigInteger resultLimit;
    protected Boolean disableResultLimit;
    protected Boolean flagCase;
    protected Boolean flagMatchcode;
    protected Long rootCsId;
    protected String rootCsIdPub;
    protected String ordrRefDate;

    /**
     * Obtient la valeur de la propriété ignoreBuInd.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isIgnoreBuInd() {
        return ignoreBuInd;
    }

    /**
     * Définit la valeur de la propriété ignoreBuInd.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setIgnoreBuInd(Boolean value) {
        this.ignoreBuInd = value;
    }

    /**
     * Obtient la valeur de la propriété searcher.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSearcher() {
        return searcher;
    }

    /**
     * Définit la valeur de la propriété searcher.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSearcher(String value) {
        this.searcher = value;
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
     * Obtient la valeur de la propriété docTypes.
     * 
     * @return
     *     possible object is
     *     {@link DocTypesRequest }
     *     
     */
    public DocTypesRequest getDocTypes() {
        return docTypes;
    }

    /**
     * Définit la valeur de la propriété docTypes.
     * 
     * @param value
     *     allowed object is
     *     {@link DocTypesRequest }
     *     
     */
    public void setDocTypes(DocTypesRequest value) {
        this.docTypes = value;
    }

    /**
     * Obtient la valeur de la propriété creditDebit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreditDebit() {
        return creditDebit;
    }

    /**
     * Définit la valeur de la propriété creditDebit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreditDebit(String value) {
        this.creditDebit = value;
    }

    /**
     * Obtient la valeur de la propriété documentStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumentStatus() {
        return documentStatus;
    }

    /**
     * Définit la valeur de la propriété documentStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumentStatus(String value) {
        this.documentStatus = value;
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
     * Obtient la valeur de la propriété refDateFrom.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getRefDateFrom() {
        return refDateFrom;
    }

    /**
     * Définit la valeur de la propriété refDateFrom.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setRefDateFrom(XMLGregorianCalendar value) {
        this.refDateFrom = value;
    }

    /**
     * Obtient la valeur de la propriété refDateUntil.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getRefDateUntil() {
        return refDateUntil;
    }

    /**
     * Définit la valeur de la propriété refDateUntil.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setRefDateUntil(XMLGregorianCalendar value) {
        this.refDateUntil = value;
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
     * Obtient la valeur de la propriété dueDateFrom.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDueDateFrom() {
        return dueDateFrom;
    }

    /**
     * Définit la valeur de la propriété dueDateFrom.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDueDateFrom(XMLGregorianCalendar value) {
        this.dueDateFrom = value;
    }

    /**
     * Obtient la valeur de la propriété dueDateUntil.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDueDateUntil() {
        return dueDateUntil;
    }

    /**
     * Définit la valeur de la propriété dueDateUntil.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDueDateUntil(XMLGregorianCalendar value) {
        this.dueDateUntil = value;
    }

    /**
     * Obtient la valeur de la propriété documentAmountDocMin.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getDocumentAmountDocMin() {
        return documentAmountDocMin;
    }

    /**
     * Définit la valeur de la propriété documentAmountDocMin.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setDocumentAmountDocMin(Double value) {
        this.documentAmountDocMin = value;
    }

    /**
     * Obtient la valeur de la propriété documentAmountDocMax.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getDocumentAmountDocMax() {
        return documentAmountDocMax;
    }

    /**
     * Définit la valeur de la propriété documentAmountDocMax.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setDocumentAmountDocMax(Double value) {
        this.documentAmountDocMax = value;
    }

    /**
     * Obtient la valeur de la propriété documentCurrId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDocumentCurrId() {
        return documentCurrId;
    }

    /**
     * Définit la valeur de la propriété documentCurrId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDocumentCurrId(Long value) {
        this.documentCurrId = value;
    }

    /**
     * Obtient la valeur de la propriété documentCurrIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumentCurrIdPub() {
        return documentCurrIdPub;
    }

    /**
     * Définit la valeur de la propriété documentCurrIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumentCurrIdPub(String value) {
        this.documentCurrIdPub = value;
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
     * Obtient la valeur de la propriété documentProcessingStatuses.
     * 
     * @return
     *     possible object is
     *     {@link DocumentProcessingStatusesRequest }
     *     
     */
    public DocumentProcessingStatusesRequest getDocumentProcessingStatuses() {
        return documentProcessingStatuses;
    }

    /**
     * Définit la valeur de la propriété documentProcessingStatuses.
     * 
     * @param value
     *     allowed object is
     *     {@link DocumentProcessingStatusesRequest }
     *     
     */
    public void setDocumentProcessingStatuses(DocumentProcessingStatusesRequest value) {
        this.documentProcessingStatuses = value;
    }

    /**
     * Obtient la valeur de la propriété proposedPayDateFrom.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getProposedPayDateFrom() {
        return proposedPayDateFrom;
    }

    /**
     * Définit la valeur de la propriété proposedPayDateFrom.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setProposedPayDateFrom(XMLGregorianCalendar value) {
        this.proposedPayDateFrom = value;
    }

    /**
     * Obtient la valeur de la propriété proposedPayDateUntil.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getProposedPayDateUntil() {
        return proposedPayDateUntil;
    }

    /**
     * Définit la valeur de la propriété proposedPayDateUntil.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setProposedPayDateUntil(XMLGregorianCalendar value) {
        this.proposedPayDateUntil = value;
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
     * Obtient la valeur de la propriété proposedPayMethodIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProposedPayMethodIdPub() {
        return proposedPayMethodIdPub;
    }

    /**
     * Définit la valeur de la propriété proposedPayMethodIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProposedPayMethodIdPub(String value) {
        this.proposedPayMethodIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété excludePayInstr.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isExcludePayInstr() {
        return excludePayInstr;
    }

    /**
     * Définit la valeur de la propriété excludePayInstr.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setExcludePayInstr(Boolean value) {
        this.excludePayInstr = value;
    }

    /**
     * Obtient la valeur de la propriété billSeqno.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBillSeqno() {
        return billSeqno;
    }

    /**
     * Définit la valeur de la propriété billSeqno.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBillSeqno(Long value) {
        this.billSeqno = value;
    }

    /**
     * Obtient la valeur de la propriété extDocIdForRef.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getExtDocIdForRef() {
        return extDocIdForRef;
    }

    /**
     * Définit la valeur de la propriété extDocIdForRef.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setExtDocIdForRef(Long value) {
        this.extDocIdForRef = value;
    }

    /**
     * Obtient la valeur de la propriété refDocIdForExt.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRefDocIdForExt() {
        return refDocIdForExt;
    }

    /**
     * Définit la valeur de la propriété refDocIdForExt.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRefDocIdForExt(Long value) {
        this.refDocIdForExt = value;
    }

    /**
     * Obtient la valeur de la propriété excludeReverseDn.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isExcludeReverseDn() {
        return excludeReverseDn;
    }

    /**
     * Définit la valeur de la propriété excludeReverseDn.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setExcludeReverseDn(Boolean value) {
        this.excludeReverseDn = value;
    }

    /**
     * Obtient la valeur de la propriété invoiceTransfer.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isInvoiceTransfer() {
        return invoiceTransfer;
    }

    /**
     * Définit la valeur de la propriété invoiceTransfer.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setInvoiceTransfer(Boolean value) {
        this.invoiceTransfer = value;
    }

    /**
     * Obtient la valeur de la propriété refundable.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isRefundable() {
        return refundable;
    }

    /**
     * Définit la valeur de la propriété refundable.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setRefundable(Boolean value) {
        this.refundable = value;
    }

    /**
     * Obtient la valeur de la propriété resultLimit.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getResultLimit() {
        return resultLimit;
    }

    /**
     * Définit la valeur de la propriété resultLimit.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setResultLimit(BigInteger value) {
        this.resultLimit = value;
    }

    /**
     * Obtient la valeur de la propriété disableResultLimit.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isDisableResultLimit() {
        return disableResultLimit;
    }

    /**
     * Définit la valeur de la propriété disableResultLimit.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setDisableResultLimit(Boolean value) {
        this.disableResultLimit = value;
    }

    /**
     * Obtient la valeur de la propriété flagCase.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isFlagCase() {
        return flagCase;
    }

    /**
     * Définit la valeur de la propriété flagCase.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setFlagCase(Boolean value) {
        this.flagCase = value;
    }

    /**
     * Obtient la valeur de la propriété flagMatchcode.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isFlagMatchcode() {
        return flagMatchcode;
    }

    /**
     * Définit la valeur de la propriété flagMatchcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setFlagMatchcode(Boolean value) {
        this.flagMatchcode = value;
    }

    /**
     * Obtient la valeur de la propriété rootCsId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRootCsId() {
        return rootCsId;
    }

    /**
     * Définit la valeur de la propriété rootCsId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRootCsId(Long value) {
        this.rootCsId = value;
    }

    /**
     * Obtient la valeur de la propriété rootCsIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRootCsIdPub() {
        return rootCsIdPub;
    }

    /**
     * Définit la valeur de la propriété rootCsIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRootCsIdPub(String value) {
        this.rootCsIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété ordrRefDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOrdrRefDate() {
        return ordrRefDate;
    }

    /**
     * Définit la valeur de la propriété ordrRefDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOrdrRefDate(String value) {
        this.ordrRefDate = value;
    }

}
