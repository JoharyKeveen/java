//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.09.07 � 09:36:06 AM EAT 
//


package com.client.lib.ericsson.ws_cil_5.customerssearch;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour customersSearchResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="customersSearchResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="searchResult" type="{http://ericsson.com/services/ws_CIL_5/customerssearch}searchResultResponse" minOccurs="0"/>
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
@XmlType(name = "customersSearchResponse", propOrder = {

})
@XmlRootElement(name = "customersSearchResponse", namespace = "http://ericsson.com/services/ws_CIL_5/customerssearch")
public class CustomersSearchResponse extends WsReponse {

    protected SearchResultResponse searchResult;
    protected Boolean searchIsComplete;

    /**
     * Obtient la valeur de la propri�t� searchResult.
     * 
     * @return
     *     possible object is
     *     {@link SearchResultResponse }
     *     
     */
    public SearchResultResponse getSearchResult() {
        return searchResult;
    }

    /**
     * D�finit la valeur de la propri�t� searchResult.
     * 
     * @param value
     *     allowed object is
     *     {@link SearchResultResponse }
     *     
     */
    public void setSearchResult(SearchResultResponse value) {
        this.searchResult = value;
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

    @Override
    public String toString() {
        return "CustomersSearchResponse{" +
                "searchResult=" + searchResult +
                ", searchIsComplete=" + searchIsComplete +
                '}';
    }
}
