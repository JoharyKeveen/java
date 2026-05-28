package com.client.lib.ericsson.ws_cil_5.customercreate;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour partyRoleAssignments complex type.
 *
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="partyRoleAssignments">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="partyRoleId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="partyRoleName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="partyRoleDescription" type="{http://lhsgroup.com/lhsws/money}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "partyRoleAssignments",namespace = "http://ericsson.com/services/ws_CIL_5/customernew",propOrder = {

})
@XmlRootElement(name = "partyRoleAssignments")
public class PartyRoleAssignmentsNew {

    protected Integer partyRoleId;
    protected String partyRoleName;
    protected String partyRoleDescription;

    /**
     * Obtient la valeur de la propriété partyRoleId.
     *
     * @return
     *     possible object is
     *     {@link Integer }
     *
     */
    public Integer getPartyRoleId() {
        return partyRoleId;
    }

    /**
     * Définit la valeur de la propriété partyRoleId.
     *
     * @param partyRoleId
     *     allowed object is
     *     {@link Integer }
     *
     */


    public void setPartyRoleId(Integer partyRoleId) {
        this.partyRoleId = partyRoleId;
    }

    /**
     * Obtient la valeur de la propriété PartyRoleName.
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
     * DEFINIR la valeur de la propriété PartyRoleName.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public void setPartyRoleName(String partyRoleName) {
        this.partyRoleName = partyRoleName;
    }
    /**
     * Obtient la valeur de la propriété PartyRoleDescription.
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
     * Definir la valeur de la propriété PartyRoleDescription.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */

    public void setPartyRoleDescription(String partyRoleDescription) {
        this.partyRoleDescription = partyRoleDescription;
    }

}
