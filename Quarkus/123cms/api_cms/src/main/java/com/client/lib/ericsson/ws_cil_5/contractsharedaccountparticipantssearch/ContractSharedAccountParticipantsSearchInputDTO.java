
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountparticipantssearch;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour contractSharedAccountParticipantsSearchInputDTO complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractSharedAccountParticipantsSearchInputDTO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="ownerCoId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="contractIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="sharedAccountPackageId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="shdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="customerCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="firstName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="companyName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="contractCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="msisdn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="lowerBoundary" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="upperBoundary" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="assignmentValidity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="searchCount" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractSharedAccountParticipantsSearchInputDTO", propOrder = {

})
public class ContractSharedAccountParticipantsSearchInputDTO {

    protected Long ownerCoId;
    protected String contractIdPub;
    protected Long sharedAccountPackageId;
    protected String shdes;
    protected String customerCode;
    protected String firstName;
    protected String lastName;
    protected String companyName;
    protected String contractCode;
    protected String msisdn;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar lowerBoundary;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar upperBoundary;
    protected String assignmentValidity;
    protected Long searchCount;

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
     * Obtient la valeur de la propri�t� contractIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContractIdPub() {
        return contractIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� contractIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContractIdPub(String value) {
        this.contractIdPub = value;
    }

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
     * Obtient la valeur de la propri�t� shdes.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getShdes() {
        return shdes;
    }

    /**
     * D�finit la valeur de la propri�t� shdes.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setShdes(String value) {
        this.shdes = value;
    }

    /**
     * Obtient la valeur de la propri�t� customerCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustomerCode() {
        return customerCode;
    }

    /**
     * D�finit la valeur de la propri�t� customerCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustomerCode(String value) {
        this.customerCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� firstName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * D�finit la valeur de la propri�t� firstName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFirstName(String value) {
        this.firstName = value;
    }

    /**
     * Obtient la valeur de la propri�t� lastName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * D�finit la valeur de la propri�t� lastName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastName(String value) {
        this.lastName = value;
    }

    /**
     * Obtient la valeur de la propri�t� companyName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * D�finit la valeur de la propri�t� companyName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCompanyName(String value) {
        this.companyName = value;
    }

    /**
     * Obtient la valeur de la propri�t� contractCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContractCode() {
        return contractCode;
    }

    /**
     * D�finit la valeur de la propri�t� contractCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContractCode(String value) {
        this.contractCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� msisdn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMsisdn() {
        return msisdn;
    }

    /**
     * D�finit la valeur de la propri�t� msisdn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMsisdn(String value) {
        this.msisdn = value;
    }

    /**
     * Obtient la valeur de la propri�t� lowerBoundary.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLowerBoundary() {
        return lowerBoundary;
    }

    /**
     * D�finit la valeur de la propri�t� lowerBoundary.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLowerBoundary(XMLGregorianCalendar value) {
        this.lowerBoundary = value;
    }

    /**
     * Obtient la valeur de la propri�t� upperBoundary.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getUpperBoundary() {
        return upperBoundary;
    }

    /**
     * D�finit la valeur de la propri�t� upperBoundary.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setUpperBoundary(XMLGregorianCalendar value) {
        this.upperBoundary = value;
    }

    /**
     * Obtient la valeur de la propri�t� assignmentValidity.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAssignmentValidity() {
        return assignmentValidity;
    }

    /**
     * D�finit la valeur de la propri�t� assignmentValidity.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAssignmentValidity(String value) {
        this.assignmentValidity = value;
    }

    /**
     * Obtient la valeur de la propri�t� searchCount.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSearchCount() {
        return searchCount;
    }

    /**
     * D�finit la valeur de la propri�t� searchCount.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSearchCount(Long value) {
        this.searchCount = value;
    }

}
