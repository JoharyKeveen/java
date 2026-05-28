
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackagewrite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour contractAssignmentDTO complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractAssignmentDTO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="contract" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite}referenceDTO" minOccurs="0"/>
 *         &lt;element name="validFrom" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="validTo" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="role" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="details" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite}detailsRequest" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractAssignmentDTO", propOrder = {

})
public class ContractAssignmentDTO {

    protected ReferenceDTO contract;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar validFrom;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar validTo;
    @XmlElement(required = true)
    protected String role;
    protected DetailsRequest details;

    /**
     * Obtient la valeur de la propri�t� contract.
     * 
     * @return
     *     possible object is
     *     {@link ReferenceDTO }
     *     
     */
    public ReferenceDTO getContract() {
        return contract;
    }

    /**
     * D�finit la valeur de la propri�t� contract.
     * 
     * @param value
     *     allowed object is
     *     {@link ReferenceDTO }
     *     
     */
    public void setContract(ReferenceDTO value) {
        this.contract = value;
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
     * Obtient la valeur de la propri�t� role.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRole() {
        return role;
    }

    /**
     * D�finit la valeur de la propri�t� role.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRole(String value) {
        this.role = value;
    }

    /**
     * Obtient la valeur de la propri�t� details.
     * 
     * @return
     *     possible object is
     *     {@link DetailsRequest }
     *     
     */
    public DetailsRequest getDetails() {
        return details;
    }

    /**
     * D�finit la valeur de la propri�t� details.
     * 
     * @param value
     *     allowed object is
     *     {@link DetailsRequest }
     *     
     */
    public void setDetails(DetailsRequest value) {
        this.details = value;
    }

}
