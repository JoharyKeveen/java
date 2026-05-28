
package com.client.lib.ericsson.ws_cmi_3.financialtransactionsearch;

import javax.xml.bind.annotation.*;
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
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ignoreBuInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="transactionRefnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="entryDateFrom" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="entryDateUntil" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="refDateFrom" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="refDateUntil" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="paymentCurrencyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="minPaymentAmount" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="maxPaymentAmount" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="transCodes" type="{http://ericsson.com/services/ws_CMI_3/financialtransactionsearch}transCodesRequest" minOccurs="0"/>
 *         &lt;element name="transactionStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="openItems" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="correctable" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="resultLimit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="disableResultLimit" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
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
@XmlRootElement(name = "inputAttributes")
public class InputAttributes {

    protected Long csId;
    protected String csIdPub;
    protected Boolean ignoreBuInd;
    protected Long transactionId;
    protected String transactionRefnum;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar entryDateFrom;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar entryDateUntil;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar refDateFrom;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar refDateUntil;
    protected Long paymentCurrencyId;
    protected Double minPaymentAmount;
    protected Double maxPaymentAmount;
    protected TransCodesRequest transCodes;
    protected String transactionStatus;
    protected Boolean openItems;
    protected Boolean correctable;
    protected BigInteger resultLimit;
    protected Boolean disableResultLimit;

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
     * Obtient la valeur de la propriété entryDateFrom.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEntryDateFrom() {
        return entryDateFrom;
    }

    /**
     * Définit la valeur de la propriété entryDateFrom.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEntryDateFrom(XMLGregorianCalendar value) {
        this.entryDateFrom = value;
    }

    /**
     * Obtient la valeur de la propriété entryDateUntil.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEntryDateUntil() {
        return entryDateUntil;
    }

    /**
     * Définit la valeur de la propriété entryDateUntil.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEntryDateUntil(XMLGregorianCalendar value) {
        this.entryDateUntil = value;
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
     * Obtient la valeur de la propriété paymentCurrencyId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPaymentCurrencyId() {
        return paymentCurrencyId;
    }

    /**
     * Définit la valeur de la propriété paymentCurrencyId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPaymentCurrencyId(Long value) {
        this.paymentCurrencyId = value;
    }

    /**
     * Obtient la valeur de la propriété minPaymentAmount.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getMinPaymentAmount() {
        return minPaymentAmount;
    }

    /**
     * Définit la valeur de la propriété minPaymentAmount.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setMinPaymentAmount(Double value) {
        this.minPaymentAmount = value;
    }

    /**
     * Obtient la valeur de la propriété maxPaymentAmount.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getMaxPaymentAmount() {
        return maxPaymentAmount;
    }

    /**
     * Définit la valeur de la propriété maxPaymentAmount.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setMaxPaymentAmount(Double value) {
        this.maxPaymentAmount = value;
    }

    /**
     * Obtient la valeur de la propriété transCodes.
     * 
     * @return
     *     possible object is
     *     {@link TransCodesRequest }
     *     
     */
    public TransCodesRequest getTransCodes() {
        return transCodes;
    }

    /**
     * Définit la valeur de la propriété transCodes.
     * 
     * @param value
     *     allowed object is
     *     {@link TransCodesRequest }
     *     
     */
    public void setTransCodes(TransCodesRequest value) {
        this.transCodes = value;
    }

    /**
     * Obtient la valeur de la propriété transactionStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionStatus() {
        return transactionStatus;
    }

    /**
     * Définit la valeur de la propriété transactionStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionStatus(String value) {
        this.transactionStatus = value;
    }

    /**
     * Obtient la valeur de la propriété openItems.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isOpenItems() {
        return openItems;
    }

    /**
     * Définit la valeur de la propriété openItems.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setOpenItems(Boolean value) {
        this.openItems = value;
    }

    /**
     * Obtient la valeur de la propriété correctable.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCorrectable() {
        return correctable;
    }

    /**
     * Définit la valeur de la propriété correctable.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCorrectable(Boolean value) {
        this.correctable = value;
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

}
