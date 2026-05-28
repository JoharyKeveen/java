
package com.client.lib.ericsson.ws_cmi_5.usagedatarecordsread;

import com.client.lib.lhsws.money.Money;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for csDiscountsListListpartResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="csDiscountsListListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="ccipCoId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ccipCoIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ccipSncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ccipProfileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ccipFreeRateVol" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ccipFreeCl" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ccipRndVol" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ccipFreeAm" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="ccipFreeExtTax" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="bpId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="bundleId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "csDiscountsListListpartResponse", propOrder = {

})
@XmlRootElement(name = "csDiscountsListListpartResponse")
public class CsDiscountsListListpartResponse {

    protected Long ccipCoId;
    protected String ccipCoIdPub;
    protected Long ccipSncode;
    protected Long ccipProfileId;
    protected Long ccipFreeRateVol;
    protected Long ccipFreeCl;
    protected Long ccipRndVol;
    protected Money ccipFreeAm;
    protected Double ccipFreeExtTax;
    protected Long bpId;
    protected Long bundleId;
    protected Long productId;

    /**
     * Gets the value of the ccipCoId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCcipCoId() {
        return ccipCoId;
    }

    /**
     * Sets the value of the ccipCoId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCcipCoId(Long value) {
        this.ccipCoId = value;
    }

    /**
     * Gets the value of the ccipCoIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCcipCoIdPub() {
        return ccipCoIdPub;
    }

    /**
     * Sets the value of the ccipCoIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCcipCoIdPub(String value) {
        this.ccipCoIdPub = value;
    }

    /**
     * Gets the value of the ccipSncode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCcipSncode() {
        return ccipSncode;
    }

    /**
     * Sets the value of the ccipSncode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCcipSncode(Long value) {
        this.ccipSncode = value;
    }

    /**
     * Gets the value of the ccipProfileId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCcipProfileId() {
        return ccipProfileId;
    }

    /**
     * Sets the value of the ccipProfileId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCcipProfileId(Long value) {
        this.ccipProfileId = value;
    }

    /**
     * Gets the value of the ccipFreeRateVol property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCcipFreeRateVol() {
        return ccipFreeRateVol;
    }

    /**
     * Sets the value of the ccipFreeRateVol property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCcipFreeRateVol(Long value) {
        this.ccipFreeRateVol = value;
    }

    /**
     * Gets the value of the ccipFreeCl property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCcipFreeCl() {
        return ccipFreeCl;
    }

    /**
     * Sets the value of the ccipFreeCl property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCcipFreeCl(Long value) {
        this.ccipFreeCl = value;
    }

    /**
     * Gets the value of the ccipRndVol property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCcipRndVol() {
        return ccipRndVol;
    }

    /**
     * Sets the value of the ccipRndVol property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCcipRndVol(Long value) {
        this.ccipRndVol = value;
    }

    /**
     * Gets the value of the ccipFreeAm property.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getCcipFreeAm() {
        return ccipFreeAm;
    }

    /**
     * Sets the value of the ccipFreeAm property.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setCcipFreeAm(Money value) {
        this.ccipFreeAm = value;
    }

    /**
     * Gets the value of the ccipFreeExtTax property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getCcipFreeExtTax() {
        return ccipFreeExtTax;
    }

    /**
     * Sets the value of the ccipFreeExtTax property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setCcipFreeExtTax(Double value) {
        this.ccipFreeExtTax = value;
    }

    /**
     * Gets the value of the bpId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBpId() {
        return bpId;
    }

    /**
     * Sets the value of the bpId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBpId(Long value) {
        this.bpId = value;
    }

    /**
     * Gets the value of the bundleId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBundleId() {
        return bundleId;
    }

    /**
     * Sets the value of the bundleId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBundleId(Long value) {
        this.bundleId = value;
    }

    /**
     * Gets the value of the productId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getProductId() {
        return productId;
    }

    /**
     * Sets the value of the productId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setProductId(Long value) {
        this.productId = value;
    }

}
