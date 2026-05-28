
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountparticipantssearch;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractSharedAccountParticipantsSearchResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractSharedAccountParticipantsSearchResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="searchResultListDTO" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountparticipantssearch}searchResultListDTO" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractSharedAccountParticipantsSearchResponse", propOrder = {

})
@XmlRootElement(name="contractSharedAccountParticipantsSearchResponse")
public class ContractSharedAccountParticipantsSearchResponse extends WsReponse {

    protected SearchResultListDTO searchResultListDTO;

    /**
     * Obtient la valeur de la propri�t� searchResultListDTO.
     * 
     * @return
     *     possible object is
     *     {@link SearchResultListDTO }
     *     
     */
    public SearchResultListDTO getSearchResultListDTO() {
        return searchResultListDTO;
    }

    /**
     * D�finit la valeur de la propri�t� searchResultListDTO.
     * 
     * @param value
     *     allowed object is
     *     {@link SearchResultListDTO }
     *     
     */
    public void setSearchResultListDTO(SearchResultListDTO value) {
        this.searchResultListDTO = value;
    }

}
