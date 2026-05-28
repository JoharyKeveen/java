package com.client.lib.ericsson.ws_cil_5.customernew;


import javax.xml.bind.annotation.*;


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
