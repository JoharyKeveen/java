//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.09.01 � 04:40:43 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractssearch;


import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractsSearchResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractsSearchResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="contracts" type="{http://ericsson.com/services/ws_CIL_5/contractssearch}contractsResponse" minOccurs="0"/>
 *         &lt;element name="searchIsComplete" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractsSearchResponse", propOrder = {

})

@XmlRootElement(name = "contractsSearchResponse", namespace = "http://ericsson.com/services/ws_CIL_5/contractssearch")
public class ContractsSearchResponse extends WsReponse {

    protected ContractsResponse contracts;
    protected Boolean searchIsComplete;

    /**
     * Obtient la valeur de la propri�t� contracts.
     * 
     * @return
     *     possible object is
     *     {@link ContractsResponse }
     *     
     */
    public ContractsResponse getContracts() {
        return contracts;
    }

    /**
     * D�finit la valeur de la propri�t� contracts.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractsResponse }
     *     
     */
    public void setContracts(ContractsResponse value) {
        this.contracts = value;
    }

    /**
     * Obtient la valeur de la propri�t� searchIsComplete.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isSearchIsComplete() {
        return searchIsComplete;
    }

    /**
     * D�finit la valeur de la propri�t� searchIsComplete.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setSearchIsComplete(Boolean value) {
        this.searchIsComplete = value;
    }

}
