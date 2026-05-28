package com.client.lib.ericsson.ws_cmi_5.parameterread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

/**
        * <p>Java class for inputAttributes complex type.
        *
        * <p>The following schema fragment specifies the expected content contained within this class.
        *
        * <pre>
 * &lt;complexType name="inputAttributes">
         *   &lt;complexContent>
         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       &lt;all>
         *         &lt;element name="fupAppMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="sccode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="sccodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="prmId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="prmIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="getValues" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
         *         &lt;element name="prgCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="plcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="plcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="hlcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="hlcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="rpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="profileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="fuType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="networkActionId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="predVal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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

    protected String fupAppMethod;
    protected Long sccode;
    protected String sccodePub;
    protected Long prmId;
    protected String prmIdPub;
    protected Boolean getValues;
    protected String prgCode;
    protected Long plcode;
    protected String plcodePub;
    protected Long hlcode;
    protected String hlcodePub;
    protected Long rpcode;
    protected String rpcodePub;
    protected Long sncode;
    protected String sncodePub;
    protected Long profileId;
    protected String fuType;
    protected Long networkActionId;
    protected String predVal;
    protected Long csId;
    protected String csIdPub;
    protected Long coId;
    protected String coIdPub;

    /**
     * Gets the value of the fupAppMethod property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getFupAppMethod() {
        return fupAppMethod;
    }

    /**
     * Sets the value of the fupAppMethod property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setFupAppMethod(String value) {
        this.fupAppMethod = value;
    }

    /**
     * Gets the value of the sccode property.
     *
     * @return
     *     possible object is
     *     {@link Long }
     *
     */
    public Long getSccode() {
        return sccode;
    }

    /**
     * Sets the value of the sccode property.
     *
     * @param value
     *     allowed object is
     *     {@link Long }
     *
     */
    public void setSccode(Long value) {
        this.sccode = value;
    }

    /**
     * Gets the value of the sccodePub property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getSccodePub() {
        return sccodePub;
    }

    /**
     * Sets the value of the sccodePub property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setSccodePub(String value) {
        this.sccodePub = value;
    }

    /**
     * Gets the value of the prmId property.
     *
     * @return
     *     possible object is
     *     {@link Long }
     *
     */
    public Long getPrmId() {
        return prmId;
    }

    /**
     * Sets the value of the prmId property.
     *
     * @param value
     *     allowed object is
     *     {@link Long }
     *
     */
    public void setPrmId(Long value) {
        this.prmId = value;
    }

    /**
     * Gets the value of the prmIdPub property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPrmIdPub() {
        return prmIdPub;
    }

    /**
     * Sets the value of the prmIdPub property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPrmIdPub(String value) {
        this.prmIdPub = value;
    }

    /**
     * Gets the value of the getValues property.
     *
     * @return
     *     possible object is
     *     {@link Boolean }
     *
     */
    public Boolean isGetValues() {
        return getValues;
    }

    /**
     * Sets the value of the getValues property.
     *
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *
     */
    public void setGetValues(Boolean value) {
        this.getValues = value;
    }

    /**
     * Gets the value of the prgCode property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPrgCode() {
        return prgCode;
    }

    /**
     * Sets the value of the prgCode property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPrgCode(String value) {
        this.prgCode = value;
    }

    /**
     * Gets the value of the plcode property.
     *
     * @return
     *     possible object is
     *     {@link Long }
     *
     */
    public Long getPlcode() {
        return plcode;
    }

    /**
     * Sets the value of the plcode property.
     *
     * @param value
     *     allowed object is
     *     {@link Long }
     *
     */
    public void setPlcode(Long value) {
        this.plcode = value;
    }

    /**
     * Gets the value of the plcodePub property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPlcodePub() {
        return plcodePub;
    }

    /**
     * Sets the value of the plcodePub property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPlcodePub(String value) {
        this.plcodePub = value;
    }

    /**
     * Gets the value of the hlcode property.
     *
     * @return
     *     possible object is
     *     {@link Long }
     *
     */
    public Long getHlcode() {
        return hlcode;
    }

    /**
     * Sets the value of the hlcode property.
     *
     * @param value
     *     allowed object is
     *     {@link Long }
     *
     */
    public void setHlcode(Long value) {
        this.hlcode = value;
    }

    /**
     * Gets the value of the hlcodePub property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getHlcodePub() {
        return hlcodePub;
    }

    /**
     * Sets the value of the hlcodePub property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setHlcodePub(String value) {
        this.hlcodePub = value;
    }

    /**
     * Gets the value of the rpcode property.
     *
     * @return
     *     possible object is
     *     {@link Long }
     *
     */
    public Long getRpcode() {
        return rpcode;
    }

    /**
     * Sets the value of the rpcode property.
     *
     * @param value
     *     allowed object is
     *     {@link Long }
     *
     */
    public void setRpcode(Long value) {
        this.rpcode = value;
    }

    /**
     * Gets the value of the rpcodePub property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getRpcodePub() {
        return rpcodePub;
    }

    /**
     * Sets the value of the rpcodePub property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setRpcodePub(String value) {
        this.rpcodePub = value;
    }

    /**
     * Gets the value of the sncode property.
     *
     * @return
     *     possible object is
     *     {@link Long }
     *
     */
    public Long getSncode() {
        return sncode;
    }

    /**
     * Sets the value of the sncode property.
     *
     * @param value
     *     allowed object is
     *     {@link Long }
     *
     */
    public void setSncode(Long value) {
        this.sncode = value;
    }

    /**
     * Gets the value of the sncodePub property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getSncodePub() {
        return sncodePub;
    }

    /**
     * Sets the value of the sncodePub property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setSncodePub(String value) {
        this.sncodePub = value;
    }

    /**
     * Gets the value of the profileId property.
     *
     * @return
     *     possible object is
     *     {@link Long }
     *
     */
    public Long getProfileId() {
        return profileId;
    }

    /**
     * Sets the value of the profileId property.
     *
     * @param value
     *     allowed object is
     *     {@link Long }
     *
     */
    public void setProfileId(Long value) {
        this.profileId = value;
    }

    /**
     * Gets the value of the fuType property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getFuType() {
        return fuType;
    }

    /**
     * Sets the value of the fuType property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setFuType(String value) {
        this.fuType = value;
    }

    /**
     * Gets the value of the networkActionId property.
     *
     * @return
     *     possible object is
     *     {@link Long }
     *
     */
    public Long getNetworkActionId() {
        return networkActionId;
    }

    /**
     * Sets the value of the networkActionId property.
     *
     * @param value
     *     allowed object is
     *     {@link Long }
     *
     */
    public void setNetworkActionId(Long value) {
        this.networkActionId = value;
    }

    /**
     * Gets the value of the predVal property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPredVal() {
        return predVal;
    }

    /**
     * Sets the value of the predVal property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPredVal(String value) {
        this.predVal = value;
    }

    /**
     * Gets the value of the csId property.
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
     * Sets the value of the csId property.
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
     * Gets the value of the csIdPub property.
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
     * Sets the value of the csIdPub property.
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
     * Gets the value of the coId property.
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
     * Sets the value of the coId property.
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
     * Gets the value of the coIdPub property.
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
     * Sets the value of the coIdPub property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setCoIdPub(String value) {
        this.coIdPub = value;
    }

}

