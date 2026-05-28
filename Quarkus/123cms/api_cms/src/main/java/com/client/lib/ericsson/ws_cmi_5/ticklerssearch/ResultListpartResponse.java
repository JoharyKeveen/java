
package com.client.lib.ericsson.ws_cmi_5.ticklerssearch;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigInteger;


/**
 * <p>Java class for resultListpartResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="resultListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="buId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="tickNumber" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="tickCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tickStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tickPriority" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="tickShdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tickLdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tickXcoord" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tickYcoord" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="lastSendDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="lastSendUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="creationDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="creationUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="firstDistribUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="secondDistribUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="thirdDistribUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="followUpCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="followUpDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="followUpUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="modifiedDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="modifiedUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "resultListpartResponse", propOrder = {

})
@XmlRootElement(name = "resultListpartResponse")
public class ResultListpartResponse {

    protected Long buId;
    protected Long tickNumber;
    protected String tickCode;
    protected String tickStatus;
    protected BigInteger tickPriority;
    protected String tickShdes;
    protected String tickLdes;
    protected String tickXcoord;
    protected String tickYcoord;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar lastSendDate;
    protected String lastSendUser;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar creationDate;
    protected String creationUser;
    protected String firstDistribUser;
    protected String secondDistribUser;
    protected String thirdDistribUser;
    protected String followUpCode;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar followUpDate;
    protected String followUpUser;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar modifiedDate;
    protected String modifiedUser;
    protected Long coId;
    protected String coIdPub;
    protected String csCode;
    protected Long csId;
    protected String csIdPub;
    protected String dirnum;

    /**
     * Gets the value of the buId property.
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
     * Sets the value of the buId property.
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
     * Gets the value of the tickNumber property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getTickNumber() {
        return tickNumber;
    }

    /**
     * Sets the value of the tickNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setTickNumber(Long value) {
        this.tickNumber = value;
    }

    /**
     * Gets the value of the tickCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTickCode() {
        return tickCode;
    }

    /**
     * Sets the value of the tickCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTickCode(String value) {
        this.tickCode = value;
    }

    /**
     * Gets the value of the tickStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTickStatus() {
        return tickStatus;
    }

    /**
     * Sets the value of the tickStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTickStatus(String value) {
        this.tickStatus = value;
    }

    /**
     * Gets the value of the tickPriority property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getTickPriority() {
        return tickPriority;
    }

    /**
     * Sets the value of the tickPriority property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setTickPriority(BigInteger value) {
        this.tickPriority = value;
    }

    /**
     * Gets the value of the tickShdes property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTickShdes() {
        return tickShdes;
    }

    /**
     * Sets the value of the tickShdes property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTickShdes(String value) {
        this.tickShdes = value;
    }

    /**
     * Gets the value of the tickLdes property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTickLdes() {
        return tickLdes;
    }

    /**
     * Sets the value of the tickLdes property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTickLdes(String value) {
        this.tickLdes = value;
    }

    /**
     * Gets the value of the tickXcoord property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTickXcoord() {
        return tickXcoord;
    }

    /**
     * Sets the value of the tickXcoord property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTickXcoord(String value) {
        this.tickXcoord = value;
    }

    /**
     * Gets the value of the tickYcoord property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTickYcoord() {
        return tickYcoord;
    }

    /**
     * Sets the value of the tickYcoord property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTickYcoord(String value) {
        this.tickYcoord = value;
    }

    /**
     * Gets the value of the lastSendDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLastSendDate() {
        return lastSendDate;
    }

    /**
     * Sets the value of the lastSendDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLastSendDate(XMLGregorianCalendar value) {
        this.lastSendDate = value;
    }

    /**
     * Gets the value of the lastSendUser property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastSendUser() {
        return lastSendUser;
    }

    /**
     * Sets the value of the lastSendUser property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastSendUser(String value) {
        this.lastSendUser = value;
    }

    /**
     * Gets the value of the creationDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCreationDate() {
        return creationDate;
    }

    /**
     * Sets the value of the creationDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCreationDate(XMLGregorianCalendar value) {
        this.creationDate = value;
    }

    /**
     * Gets the value of the creationUser property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreationUser() {
        return creationUser;
    }

    /**
     * Sets the value of the creationUser property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreationUser(String value) {
        this.creationUser = value;
    }

    /**
     * Gets the value of the firstDistribUser property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFirstDistribUser() {
        return firstDistribUser;
    }

    /**
     * Sets the value of the firstDistribUser property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFirstDistribUser(String value) {
        this.firstDistribUser = value;
    }

    /**
     * Gets the value of the secondDistribUser property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSecondDistribUser() {
        return secondDistribUser;
    }

    /**
     * Sets the value of the secondDistribUser property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSecondDistribUser(String value) {
        this.secondDistribUser = value;
    }

    /**
     * Gets the value of the thirdDistribUser property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getThirdDistribUser() {
        return thirdDistribUser;
    }

    /**
     * Sets the value of the thirdDistribUser property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setThirdDistribUser(String value) {
        this.thirdDistribUser = value;
    }

    /**
     * Gets the value of the followUpCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFollowUpCode() {
        return followUpCode;
    }

    /**
     * Sets the value of the followUpCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFollowUpCode(String value) {
        this.followUpCode = value;
    }

    /**
     * Gets the value of the followUpDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFollowUpDate() {
        return followUpDate;
    }

    /**
     * Sets the value of the followUpDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFollowUpDate(XMLGregorianCalendar value) {
        this.followUpDate = value;
    }

    /**
     * Gets the value of the followUpUser property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFollowUpUser() {
        return followUpUser;
    }

    /**
     * Sets the value of the followUpUser property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFollowUpUser(String value) {
        this.followUpUser = value;
    }

    /**
     * Gets the value of the modifiedDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getModifiedDate() {
        return modifiedDate;
    }

    /**
     * Sets the value of the modifiedDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setModifiedDate(XMLGregorianCalendar value) {
        this.modifiedDate = value;
    }

    /**
     * Gets the value of the modifiedUser property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getModifiedUser() {
        return modifiedUser;
    }

    /**
     * Sets the value of the modifiedUser property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setModifiedUser(String value) {
        this.modifiedUser = value;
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

    /**
     * Gets the value of the csCode property.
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
     * Sets the value of the csCode property.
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
     * Gets the value of the dirnum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDirnum() {
        return dirnum;
    }

    /**
     * Sets the value of the dirnum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirnum(String value) {
        this.dirnum = value;
    }

}
