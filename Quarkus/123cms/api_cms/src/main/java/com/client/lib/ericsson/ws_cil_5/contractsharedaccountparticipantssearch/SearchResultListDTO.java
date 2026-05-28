
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountparticipantssearch;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour searchResultListDTO complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="searchResultListDTO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="outputList" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountparticipantssearch}contractSharedAccountParticipantsResponse" minOccurs="0"/>
 *         &lt;element name="isResultComplete" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "searchResultListDTO", propOrder = {

})
public class SearchResultListDTO {

    protected ContractSharedAccountParticipantsResponse outputList;
    protected Boolean isResultComplete;

    /**
     * Obtient la valeur de la propri�t� outputList.
     * 
     * @return
     *     possible object is
     *     {@link ContractSharedAccountParticipantsResponse }
     *     
     */
    public ContractSharedAccountParticipantsResponse getOutputList() {
        return outputList;
    }

    /**
     * D�finit la valeur de la propri�t� outputList.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractSharedAccountParticipantsResponse }
     *     
     */
    public void setOutputList(ContractSharedAccountParticipantsResponse value) {
        this.outputList = value;
    }

    /**
     * Obtient la valeur de la propri�t� isResultComplete.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isIsResultComplete() {
        return isResultComplete;
    }

    /**
     * D�finit la valeur de la propri�t� isResultComplete.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setIsResultComplete(Boolean value) {
        this.isResultComplete = value;
    }

}
