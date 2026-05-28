
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountparticipantssearch;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour inputAttributes complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="inputAttributes">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="contractSharedAccountParticipantsSearchInputDTO" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountparticipantssearch}contractSharedAccountParticipantsSearchInputDTO" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "inputAttributes", propOrder = {

})
public class InputAttributes {

    protected ContractSharedAccountParticipantsSearchInputDTO contractSharedAccountParticipantsSearchInputDTO;

    /**
     * Obtient la valeur de la propri�t� contractSharedAccountParticipantsSearchInputDTO.
     * 
     * @return
     *     possible object is
     *     {@link ContractSharedAccountParticipantsSearchInputDTO }
     *     
     */
    public ContractSharedAccountParticipantsSearchInputDTO getContractSharedAccountParticipantsSearchInputDTO() {
        return contractSharedAccountParticipantsSearchInputDTO;
    }

    /**
     * D�finit la valeur de la propri�t� contractSharedAccountParticipantsSearchInputDTO.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractSharedAccountParticipantsSearchInputDTO }
     *     
     */
    public void setContractSharedAccountParticipantsSearchInputDTO(ContractSharedAccountParticipantsSearchInputDTO value) {
        this.contractSharedAccountParticipantsSearchInputDTO = value;
    }

}
