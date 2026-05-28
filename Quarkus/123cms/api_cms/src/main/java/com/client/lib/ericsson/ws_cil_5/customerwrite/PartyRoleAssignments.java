package com.client.lib.ericsson.ws_cil_5.customerwrite;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**

 /**
 * <p>Classe Java pour partyRoleAssignmentsResponse complex type.
 *
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="partyRoleAssignmentsResponse">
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
@XmlType(name = "partyRoleAssignments", propOrder = {

})
@XmlRootElement(name = "partyRoleAssignments")
public class PartyRoleAssignments {

    protected Integer partyRoleId;
    protected String partyRoleName;
    protected String partyRoleDescription;


    public Integer getPartyRoleId() {
        return partyRoleId;
    }

    public void setPartyRoleId(Integer partyRoleId) {
        this.partyRoleId = partyRoleId;
    }

    public String getPartyRoleName() {
        return partyRoleName;
    }

    public void setPartyRoleName(String partyRoleName) {
        this.partyRoleName = partyRoleName;
    }

    public String getPartyRoleDescription() {
        return partyRoleDescription;
    }

    public void setPartyRoleDescription(String partyRoleDescription) {
        this.partyRoleDescription = partyRoleDescription;
    }
}
