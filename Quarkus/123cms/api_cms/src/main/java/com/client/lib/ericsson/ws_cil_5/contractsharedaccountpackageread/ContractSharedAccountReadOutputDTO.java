
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackageread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour contractSharedAccountReadOutputDTO complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractSharedAccountReadOutputDTO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="sharedAccountPackageId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ownerCoId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="selfParticipationFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="validFrom" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="validTo" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="assignSeq" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="gmdRequestId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="modUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="modDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="modType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="details" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackageread}detailsResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractSharedAccountReadOutputDTO", propOrder = {

})
public class ContractSharedAccountReadOutputDTO {

    protected Long sharedAccountPackageId;
    protected Long ownerCoId;
    protected Boolean selfParticipationFlag;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar validFrom;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar validTo;
    protected Long assignSeq;
    protected Long gmdRequestId;
    protected String modUser;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar modDate;
    protected String modType;
    protected DetailsResponse details;

    /**
     * Obtient la valeur de la propri�t� sharedAccountPackageId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSharedAccountPackageId() {
        return sharedAccountPackageId;
    }

    /**
     * D�finit la valeur de la propri�t� sharedAccountPackageId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSharedAccountPackageId(Long value) {
        this.sharedAccountPackageId = value;
    }

    /**
     * Obtient la valeur de la propri�t� ownerCoId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getOwnerCoId() {
        return ownerCoId;
    }

    /**
     * D�finit la valeur de la propri�t� ownerCoId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setOwnerCoId(Long value) {
        this.ownerCoId = value;
    }

    /**
     * Obtient la valeur de la propri�t� selfParticipationFlag.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isSelfParticipationFlag() {
        return selfParticipationFlag;
    }

    /**
     * D�finit la valeur de la propri�t� selfParticipationFlag.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setSelfParticipationFlag(Boolean value) {
        this.selfParticipationFlag = value;
    }

    /**
     * Obtient la valeur de la propri�t� validFrom.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getValidFrom() {
        return validFrom;
    }

    /**
     * D�finit la valeur de la propri�t� validFrom.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setValidFrom(XMLGregorianCalendar value) {
        this.validFrom = value;
    }

    /**
     * Obtient la valeur de la propri�t� validTo.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getValidTo() {
        return validTo;
    }

    /**
     * D�finit la valeur de la propri�t� validTo.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setValidTo(XMLGregorianCalendar value) {
        this.validTo = value;
    }

    /**
     * Obtient la valeur de la propri�t� assignSeq.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAssignSeq() {
        return assignSeq;
    }

    /**
     * D�finit la valeur de la propri�t� assignSeq.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAssignSeq(Long value) {
        this.assignSeq = value;
    }

    /**
     * Obtient la valeur de la propri�t� gmdRequestId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGmdRequestId() {
        return gmdRequestId;
    }

    /**
     * D�finit la valeur de la propri�t� gmdRequestId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGmdRequestId(Long value) {
        this.gmdRequestId = value;
    }

    /**
     * Obtient la valeur de la propri�t� modUser.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getModUser() {
        return modUser;
    }

    /**
     * D�finit la valeur de la propri�t� modUser.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setModUser(String value) {
        this.modUser = value;
    }

    /**
     * Obtient la valeur de la propri�t� modDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getModDate() {
        return modDate;
    }

    /**
     * D�finit la valeur de la propri�t� modDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setModDate(XMLGregorianCalendar value) {
        this.modDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� modType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getModType() {
        return modType;
    }

    /**
     * D�finit la valeur de la propri�t� modType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setModType(String value) {
        this.modType = value;
    }

    /**
     * Obtient la valeur de la propri�t� details.
     * 
     * @return
     *     possible object is
     *     {@link DetailsResponse }
     *     
     */
    public DetailsResponse getDetails() {
        return details;
    }

    /**
     * D�finit la valeur de la propri�t� details.
     * 
     * @param value
     *     allowed object is
     *     {@link DetailsResponse }
     *     
     */
    public void setDetails(DetailsResponse value) {
        this.details = value;
    }

}
