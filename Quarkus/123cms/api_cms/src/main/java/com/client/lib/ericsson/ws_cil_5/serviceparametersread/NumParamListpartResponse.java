
package com.client.lib.ericsson.ws_cil_5.serviceparametersread;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for numParamListpartResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="numParamListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="prmNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="predDependent" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="prmId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="prmIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="prmDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="beName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numAction" type="{http://ericsson.com/services/ws_CIL_5/serviceparametersread}numActionResponse" minOccurs="0"/>
 *         &lt;element name="portInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="netInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="ratingInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="resourcelike" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="overrideInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="responsePrmInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="purpose" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="type" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dataEntityName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numChPrm" type="{http://ericsson.com/services/ws_CIL_5/serviceparametersread}numChPrmResponse" minOccurs="0"/>
 *         &lt;element name="multValueInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="minValues" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="maxValues" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="dataType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="format" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pictureFormat" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="mandatoryValue" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="defValue" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="nValues" type="{http://ericsson.com/services/ws_CIL_5/serviceparametersread}nValuesResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "numParamListpartResponse", propOrder = {

})
public class NumParamListpartResponse {

    protected Long prmNo;
    protected Boolean predDependent;
    protected Long prmId;
    protected String prmIdPub;
    protected String prmDes;
    protected String beName;
    protected NumActionResponse numAction;
    protected Boolean portInd;
    protected Boolean netInd;
    protected Boolean ratingInd;
    protected String resourcelike;
    protected Boolean overrideInd;
    protected Boolean responsePrmInd;
    protected String purpose;
    protected String type;
    protected String dataEntityName;
    protected NumChPrmResponse numChPrm;
    protected Boolean multValueInd;
    protected BigInteger minValues;
    protected BigInteger maxValues;
    protected String dataType;
    protected String format;
    protected String pictureFormat;
    protected Boolean mandatoryValue;
    protected String defValue;
    protected NValuesResponse nValues;

    /**
     * Gets the value of the prmNo property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPrmNo() {
        return prmNo;
    }

    /**
     * Sets the value of the prmNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPrmNo(Long value) {
        this.prmNo = value;
    }

    /**
     * Gets the value of the predDependent property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isPredDependent() {
        return predDependent;
    }

    /**
     * Sets the value of the predDependent property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setPredDependent(Boolean value) {
        this.predDependent = value;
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
     * Gets the value of the prmDes property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrmDes() {
        return prmDes;
    }

    /**
     * Sets the value of the prmDes property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrmDes(String value) {
        this.prmDes = value;
    }

    /**
     * Gets the value of the beName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBeName() {
        return beName;
    }

    /**
     * Sets the value of the beName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBeName(String value) {
        this.beName = value;
    }

    /**
     * Gets the value of the numAction property.
     * 
     * @return
     *     possible object is
     *     {@link NumActionResponse }
     *     
     */
    public NumActionResponse getNumAction() {
        return numAction;
    }

    /**
     * Sets the value of the numAction property.
     * 
     * @param value
     *     allowed object is
     *     {@link NumActionResponse }
     *     
     */
    public void setNumAction(NumActionResponse value) {
        this.numAction = value;
    }

    /**
     * Gets the value of the portInd property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isPortInd() {
        return portInd;
    }

    /**
     * Sets the value of the portInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setPortInd(Boolean value) {
        this.portInd = value;
    }

    /**
     * Gets the value of the netInd property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isNetInd() {
        return netInd;
    }

    /**
     * Sets the value of the netInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setNetInd(Boolean value) {
        this.netInd = value;
    }

    /**
     * Gets the value of the ratingInd property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isRatingInd() {
        return ratingInd;
    }

    /**
     * Sets the value of the ratingInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setRatingInd(Boolean value) {
        this.ratingInd = value;
    }

    /**
     * Gets the value of the resourcelike property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResourcelike() {
        return resourcelike;
    }

    /**
     * Sets the value of the resourcelike property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResourcelike(String value) {
        this.resourcelike = value;
    }

    /**
     * Gets the value of the overrideInd property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isOverrideInd() {
        return overrideInd;
    }

    /**
     * Sets the value of the overrideInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setOverrideInd(Boolean value) {
        this.overrideInd = value;
    }

    /**
     * Gets the value of the responsePrmInd property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isResponsePrmInd() {
        return responsePrmInd;
    }

    /**
     * Sets the value of the responsePrmInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setResponsePrmInd(Boolean value) {
        this.responsePrmInd = value;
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
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setType(String value) {
        this.type = value;
    }

    /**
     * Gets the value of the dataEntityName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDataEntityName() {
        return dataEntityName;
    }

    /**
     * Sets the value of the dataEntityName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDataEntityName(String value) {
        this.dataEntityName = value;
    }

    /**
     * Gets the value of the numChPrm property.
     * 
     * @return
     *     possible object is
     *     {@link NumChPrmResponse }
     *     
     */
    public NumChPrmResponse getNumChPrm() {
        return numChPrm;
    }

    /**
     * Sets the value of the numChPrm property.
     * 
     * @param value
     *     allowed object is
     *     {@link NumChPrmResponse }
     *     
     */
    public void setNumChPrm(NumChPrmResponse value) {
        this.numChPrm = value;
    }

    /**
     * Gets the value of the multValueInd property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isMultValueInd() {
        return multValueInd;
    }

    /**
     * Sets the value of the multValueInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setMultValueInd(Boolean value) {
        this.multValueInd = value;
    }

    /**
     * Gets the value of the minValues property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getMinValues() {
        return minValues;
    }

    /**
     * Sets the value of the minValues property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setMinValues(BigInteger value) {
        this.minValues = value;
    }

    /**
     * Gets the value of the maxValues property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getMaxValues() {
        return maxValues;
    }

    /**
     * Sets the value of the maxValues property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setMaxValues(BigInteger value) {
        this.maxValues = value;
    }

    /**
     * Gets the value of the dataType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDataType() {
        return dataType;
    }

    /**
     * Sets the value of the dataType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDataType(String value) {
        this.dataType = value;
    }

    /**
     * Gets the value of the format property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFormat() {
        return format;
    }

    /**
     * Sets the value of the format property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFormat(String value) {
        this.format = value;
    }

    /**
     * Gets the value of the pictureFormat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPictureFormat() {
        return pictureFormat;
    }

    /**
     * Sets the value of the pictureFormat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPictureFormat(String value) {
        this.pictureFormat = value;
    }

    /**
     * Gets the value of the mandatoryValue property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isMandatoryValue() {
        return mandatoryValue;
    }

    /**
     * Sets the value of the mandatoryValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setMandatoryValue(Boolean value) {
        this.mandatoryValue = value;
    }

    /**
     * Gets the value of the defValue property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDefValue() {
        return defValue;
    }

    /**
     * Sets the value of the defValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDefValue(String value) {
        this.defValue = value;
    }

    /**
     * Gets the value of the nValues property.
     * 
     * @return
     *     possible object is
     *     {@link NValuesResponse }
     *     
     */
    public NValuesResponse getNValues() {
        return nValues;
    }

    /**
     * Sets the value of the nValues property.
     * 
     * @param value
     *     allowed object is
     *     {@link NValuesResponse }
     *     
     */
    public void setNValues(NValuesResponse value) {
        this.nValues = value;
    }

}
