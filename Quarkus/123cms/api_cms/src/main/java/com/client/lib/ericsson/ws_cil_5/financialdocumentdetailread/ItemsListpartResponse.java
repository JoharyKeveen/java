
package com.client.lib.ericsson.ws_cil_5.financialdocumentdetailread;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;
import com.client.lib.lhsws.money.Money;


/**
 * <p>Classe Java pour itemsListpartResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="itemsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="transactionRefnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="amountCashPay" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountDiscountPay" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="amountCurrentPay" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="glAccount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="useCaseCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="transCodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="entryDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="refDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="convDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="postingDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="transactionDocumentNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="itemCreditDebitType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "itemsListpartResponse", propOrder = {

})
@XmlRootElement(name = "itemsListpartResponse")
public class ItemsListpartResponse {

    protected Long transactionId;
    protected String transactionRefnum;
    protected Money amountCashPay;
    protected Money amountDiscountPay;
    protected Money amountCurrentPay;
    protected String glAccount;
    protected String useCaseCode;
    protected String transCodePub;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar entryDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar refDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar convDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar postingDate;
    protected String transactionDocumentNo;
    protected String itemCreditDebitType;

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
     * Obtient la valeur de la propriété amountCurrentPay.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getAmountCurrentPay() {
        return amountCurrentPay;
    }

    /**
     * Définit la valeur de la propriété amountCurrentPay.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setAmountCurrentPay(Money value) {
        this.amountCurrentPay = value;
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
     * Obtient la valeur de la propriété transCodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransCodePub() {
        return transCodePub;
    }

    /**
     * Définit la valeur de la propriété transCodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransCodePub(String value) {
        this.transCodePub = value;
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
     * Obtient la valeur de la propriété transactionDocumentNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionDocumentNo() {
        return transactionDocumentNo;
    }

    /**
     * Définit la valeur de la propriété transactionDocumentNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionDocumentNo(String value) {
        this.transactionDocumentNo = value;
    }

    /**
     * Obtient la valeur de la propriété itemCreditDebitType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getItemCreditDebitType() {
        return itemCreditDebitType;
    }

    /**
     * Définit la valeur de la propriété itemCreditDebitType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setItemCreditDebitType(String value) {
        this.itemCreditDebitType = value;
    }

}
