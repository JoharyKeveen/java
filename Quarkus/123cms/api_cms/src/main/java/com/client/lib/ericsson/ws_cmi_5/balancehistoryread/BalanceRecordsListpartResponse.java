
package com.client.lib.ericsson.ws_cmi_5.balancehistoryread;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for balanceRecordsListpartResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="balanceRecordsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="reasonId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="remark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="purpose" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="aggregatedValue" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="txTypeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="txTypePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="aggregatedCurrencyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="aggregatedCurrencyIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="aggregatedUmcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="aggregatedUmcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="remainingValue" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="remainingCurrencyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="remainingCurrencyIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="remainingUmcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="remainingUmcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="requestedCurrencyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="requestedCurrencyIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="requestedUmcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="requestedUmcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="requestedValue" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="endDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="resetDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="snapDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="voucherId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="requesterId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="requestId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="purchaseSeqNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "balanceRecordsListpartResponse", propOrder = {

})
@XmlRootElement(name = "balanceRecordsListpartResponse")
public class BalanceRecordsListpartResponse {

    protected Long reasonId;
    protected String remark;
    protected String purpose;
    protected Double aggregatedValue;
    protected Long txTypeId;
    protected String txTypePub;
    protected Long aggregatedCurrencyId;
    protected String aggregatedCurrencyIdPub;
    protected Long aggregatedUmcode;
    protected String aggregatedUmcodePub;
    protected Double remainingValue;
    protected Long remainingCurrencyId;
    protected String remainingCurrencyIdPub;
    protected Long remainingUmcode;
    protected String remainingUmcodePub;
    protected Long requestedCurrencyId;
    protected String requestedCurrencyIdPub;
    protected Long requestedUmcode;
    protected String requestedUmcodePub;
    protected Double requestedValue;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar endDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar resetDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar snapDate;
    protected String voucherId;
    protected Long requesterId;
    protected Long requestId;
    protected Long purchaseSeqNo;

    /**
     * Gets the value of the reasonId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getReasonId() {
        return reasonId;
    }

    /**
     * Sets the value of the reasonId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setReasonId(Long value) {
        this.reasonId = value;
    }

    /**
     * Gets the value of the remark property.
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
     * Sets the value of the remark property.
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
     * Gets the value of the purpose property.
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
     * Sets the value of the purpose property.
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
     * Gets the value of the aggregatedValue property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getAggregatedValue() {
        return aggregatedValue;
    }

    /**
     * Sets the value of the aggregatedValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setAggregatedValue(Double value) {
        this.aggregatedValue = value;
    }

    /**
     * Gets the value of the txTypeId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getTxTypeId() {
        return txTypeId;
    }

    /**
     * Sets the value of the txTypeId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setTxTypeId(Long value) {
        this.txTypeId = value;
    }

    /**
     * Gets the value of the txTypePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTxTypePub() {
        return txTypePub;
    }

    /**
     * Sets the value of the txTypePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTxTypePub(String value) {
        this.txTypePub = value;
    }

    /**
     * Gets the value of the aggregatedCurrencyId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAggregatedCurrencyId() {
        return aggregatedCurrencyId;
    }

    /**
     * Sets the value of the aggregatedCurrencyId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAggregatedCurrencyId(Long value) {
        this.aggregatedCurrencyId = value;
    }

    /**
     * Gets the value of the aggregatedCurrencyIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAggregatedCurrencyIdPub() {
        return aggregatedCurrencyIdPub;
    }

    /**
     * Sets the value of the aggregatedCurrencyIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAggregatedCurrencyIdPub(String value) {
        this.aggregatedCurrencyIdPub = value;
    }

    /**
     * Gets the value of the aggregatedUmcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAggregatedUmcode() {
        return aggregatedUmcode;
    }

    /**
     * Sets the value of the aggregatedUmcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAggregatedUmcode(Long value) {
        this.aggregatedUmcode = value;
    }

    /**
     * Gets the value of the aggregatedUmcodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAggregatedUmcodePub() {
        return aggregatedUmcodePub;
    }

    /**
     * Sets the value of the aggregatedUmcodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAggregatedUmcodePub(String value) {
        this.aggregatedUmcodePub = value;
    }

    /**
     * Gets the value of the remainingValue property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getRemainingValue() {
        return remainingValue;
    }

    /**
     * Sets the value of the remainingValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setRemainingValue(Double value) {
        this.remainingValue = value;
    }

    /**
     * Gets the value of the remainingCurrencyId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRemainingCurrencyId() {
        return remainingCurrencyId;
    }

    /**
     * Sets the value of the remainingCurrencyId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRemainingCurrencyId(Long value) {
        this.remainingCurrencyId = value;
    }

    /**
     * Gets the value of the remainingCurrencyIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRemainingCurrencyIdPub() {
        return remainingCurrencyIdPub;
    }

    /**
     * Sets the value of the remainingCurrencyIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRemainingCurrencyIdPub(String value) {
        this.remainingCurrencyIdPub = value;
    }

    /**
     * Gets the value of the remainingUmcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRemainingUmcode() {
        return remainingUmcode;
    }

    /**
     * Sets the value of the remainingUmcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRemainingUmcode(Long value) {
        this.remainingUmcode = value;
    }

    /**
     * Gets the value of the remainingUmcodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRemainingUmcodePub() {
        return remainingUmcodePub;
    }

    /**
     * Sets the value of the remainingUmcodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRemainingUmcodePub(String value) {
        this.remainingUmcodePub = value;
    }

    /**
     * Gets the value of the requestedCurrencyId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRequestedCurrencyId() {
        return requestedCurrencyId;
    }

    /**
     * Sets the value of the requestedCurrencyId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRequestedCurrencyId(Long value) {
        this.requestedCurrencyId = value;
    }

    /**
     * Gets the value of the requestedCurrencyIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRequestedCurrencyIdPub() {
        return requestedCurrencyIdPub;
    }

    /**
     * Sets the value of the requestedCurrencyIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRequestedCurrencyIdPub(String value) {
        this.requestedCurrencyIdPub = value;
    }

    /**
     * Gets the value of the requestedUmcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRequestedUmcode() {
        return requestedUmcode;
    }

    /**
     * Sets the value of the requestedUmcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRequestedUmcode(Long value) {
        this.requestedUmcode = value;
    }

    /**
     * Gets the value of the requestedUmcodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRequestedUmcodePub() {
        return requestedUmcodePub;
    }

    /**
     * Sets the value of the requestedUmcodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRequestedUmcodePub(String value) {
        this.requestedUmcodePub = value;
    }

    /**
     * Gets the value of the requestedValue property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getRequestedValue() {
        return requestedValue;
    }

    /**
     * Sets the value of the requestedValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setRequestedValue(Double value) {
        this.requestedValue = value;
    }

    /**
     * Gets the value of the endDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEndDate() {
        return endDate;
    }

    /**
     * Sets the value of the endDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEndDate(XMLGregorianCalendar value) {
        this.endDate = value;
    }

    /**
     * Gets the value of the resetDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getResetDate() {
        return resetDate;
    }

    /**
     * Sets the value of the resetDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setResetDate(XMLGregorianCalendar value) {
        this.resetDate = value;
    }

    /**
     * Gets the value of the snapDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getSnapDate() {
        return snapDate;
    }

    /**
     * Sets the value of the snapDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setSnapDate(XMLGregorianCalendar value) {
        this.snapDate = value;
    }

    /**
     * Gets the value of the voucherId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVoucherId() {
        return voucherId;
    }

    /**
     * Sets the value of the voucherId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVoucherId(String value) {
        this.voucherId = value;
    }

    /**
     * Gets the value of the requesterId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRequesterId() {
        return requesterId;
    }

    /**
     * Sets the value of the requesterId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRequesterId(Long value) {
        this.requesterId = value;
    }

    /**
     * Gets the value of the requestId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRequestId() {
        return requestId;
    }

    /**
     * Sets the value of the requestId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRequestId(Long value) {
        this.requestId = value;
    }

    /**
     * Gets the value of the purchaseSeqNo property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPurchaseSeqNo() {
        return purchaseSeqNo;
    }

    /**
     * Sets the value of the purchaseSeqNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPurchaseSeqNo(Long value) {
        this.purchaseSeqNo = value;
    }

}
