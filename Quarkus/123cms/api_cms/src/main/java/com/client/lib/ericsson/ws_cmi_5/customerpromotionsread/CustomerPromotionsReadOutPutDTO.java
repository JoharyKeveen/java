
package com.client.lib.ericsson.ws_cmi_5.customerpromotionsread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for customerPromotionsReadOutPutDTO complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="customerPromotionsReadOutPutDTO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="promoPack" type="{http://ericsson.com/services/ws_CMI_5/customerpromotionsread}referenceDTO" minOccurs="0"/>
 *         &lt;element name="assignedSequence" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="assignedDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="deleteDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="promotionAssignmentState" type="{http://ericsson.com/services/ws_CMI_5/customerpromotionsread}promotionAssignmentStateResponse" minOccurs="0"/>
 *         &lt;element name="restrictedContracts" type="{http://ericsson.com/services/ws_CMI_5/customerpromotionsread}restrictedContractsResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "customerPromotionsReadOutPutDTO", propOrder = {

})
public class CustomerPromotionsReadOutPutDTO {

    protected ReferenceDTO promoPack;
    protected Long assignedSequence;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar assignedDate;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar deleteDate;
    protected PromotionAssignmentStateResponse promotionAssignmentState;
    protected RestrictedContractsResponse restrictedContracts;

    /**
     * Gets the value of the promoPack property.
     * 
     * @return
     *     possible object is
     *     {@link ReferenceDTO }
     *     
     */
    public ReferenceDTO getPromoPack() {
        return promoPack;
    }

    /**
     * Sets the value of the promoPack property.
     * 
     * @param value
     *     allowed object is
     *     {@link ReferenceDTO }
     *     
     */
    public void setPromoPack(ReferenceDTO value) {
        this.promoPack = value;
    }

    /**
     * Gets the value of the assignedSequence property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAssignedSequence() {
        return assignedSequence;
    }

    /**
     * Sets the value of the assignedSequence property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAssignedSequence(Long value) {
        this.assignedSequence = value;
    }

    /**
     * Gets the value of the assignedDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getAssignedDate() {
        return assignedDate;
    }

    /**
     * Sets the value of the assignedDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setAssignedDate(XMLGregorianCalendar value) {
        this.assignedDate = value;
    }

    /**
     * Gets the value of the deleteDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDeleteDate() {
        return deleteDate;
    }

    /**
     * Sets the value of the deleteDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDeleteDate(XMLGregorianCalendar value) {
        this.deleteDate = value;
    }

    /**
     * Gets the value of the promotionAssignmentState property.
     * 
     * @return
     *     possible object is
     *     {@link PromotionAssignmentStateResponse }
     *     
     */
    public PromotionAssignmentStateResponse getPromotionAssignmentState() {
        return promotionAssignmentState;
    }

    /**
     * Sets the value of the promotionAssignmentState property.
     * 
     * @param value
     *     allowed object is
     *     {@link PromotionAssignmentStateResponse }
     *     
     */
    public void setPromotionAssignmentState(PromotionAssignmentStateResponse value) {
        this.promotionAssignmentState = value;
    }

    /**
     * Gets the value of the restrictedContracts property.
     * 
     * @return
     *     possible object is
     *     {@link RestrictedContractsResponse }
     *     
     */
    public RestrictedContractsResponse getRestrictedContracts() {
        return restrictedContracts;
    }

    /**
     * Sets the value of the restrictedContracts property.
     * 
     * @param value
     *     allowed object is
     *     {@link RestrictedContractsResponse }
     *     
     */
    public void setRestrictedContracts(RestrictedContractsResponse value) {
        this.restrictedContracts = value;
    }

}
