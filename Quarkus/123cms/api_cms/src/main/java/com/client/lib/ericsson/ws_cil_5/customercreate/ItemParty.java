package com.client.lib.ericsson.ws_cil_5.customercreate;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour statesRequest complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="statesRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="item" type="{http://ericsson.com/services/ws_CIL_5/customernew}partyRoleAssignments" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "itemsParty",namespace = "http://ericsson.com/services/ws_CIL_5/customernew", propOrder = {
})
@XmlRootElement(name = "itemsParty")
public class ItemParty {
   protected PartyRoleAssignmentsNew item;

    public PartyRoleAssignmentsNew getItem() {
        return item;
    }

    public void setItem(PartyRoleAssignmentsNew item) {
        this.item = item;
    }
}

