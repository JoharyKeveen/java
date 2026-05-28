
package com.client.lib.ericsson.ws_cil_5.customerread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour partyRoleAssignmentsListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="partyRoleAssignmentsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="partyRoleId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="partyRoleShname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="partyRoleName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="partyRoleDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "partyRoleAssignmentsListpartResponse", propOrder = {

})
public class PartyRoleAssignmentsListpartResponse {

    protected Long partyRoleId;
    protected String partyRoleShname;
    protected String partyRoleName;
    protected String partyRoleDescription;

    /**
     * Obtient la valeur de la propri�t� partyRoleId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPartyRoleId() {
        return partyRoleId;
    }

    /**
     * D�finit la valeur de la propri�t� partyRoleId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPartyRoleId(Long value) {
        this.partyRoleId = value;
    }

    /**
     * Obtient la valeur de la propri�t� partyRoleShname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPartyRoleShname() {
        return partyRoleShname;
    }

    /**
     * D�finit la valeur de la propri�t� partyRoleShname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPartyRoleShname(String value) {
        this.partyRoleShname = value;
    }

    /**
     * Obtient la valeur de la propri�t� partyRoleName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPartyRoleName() {
        return partyRoleName;
    }

    /**
     * D�finit la valeur de la propri�t� partyRoleName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPartyRoleName(String value) {
        this.partyRoleName = value;
    }

    /**
     * Obtient la valeur de la propri�t� partyRoleDescription.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPartyRoleDescription() {
        return partyRoleDescription;
    }

    /**
     * D�finit la valeur de la propri�t� partyRoleDescription.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPartyRoleDescription(String value) {
        this.partyRoleDescription = value;
    }

}
