
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountparticipantssearch;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractSharedAccountParticipantsResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractSharedAccountParticipantsResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="sharedAccountParticipantDTO" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountparticipantssearch}sharedAccountParticipantDTO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractSharedAccountParticipantsResponse", propOrder = {
    "sharedAccountParticipantDTO"
})
@XmlRootElement(name = "contractSharedAccountParticipantsResponse")
public class ContractSharedAccountParticipantsResponse {

    protected List<SharedAccountParticipantDTO> sharedAccountParticipantDTO;

    /**
     * Gets the value of the sharedAccountParticipantDTO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the sharedAccountParticipantDTO property.
     * 
     * <p>
     * For test.example, to add a new item, do as follows:
     * <pre>
     *    getSharedAccountParticipantDTO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SharedAccountParticipantDTO }
     * 
     * 
     */
    public List<SharedAccountParticipantDTO> getSharedAccountParticipantDTO() {
        if (sharedAccountParticipantDTO == null) {
            sharedAccountParticipantDTO = new ArrayList<SharedAccountParticipantDTO>();
        }
        return this.sharedAccountParticipantDTO;
    }

}
