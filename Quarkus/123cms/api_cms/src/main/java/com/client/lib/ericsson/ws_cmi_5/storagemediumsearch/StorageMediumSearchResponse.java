
package com.client.lib.ericsson.ws_cmi_5.storagemediumsearch;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour storageMediumSearchResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="storageMediumSearchResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="allStoragemediums" type="{http://ericsson.com/services/ws_CMI_5/storagemediumsearch}allStoragemediumsResponse" minOccurs="0"/>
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
@XmlType(name = "storageMediumSearchResponse", propOrder = {

})
@XmlRootElement(name = "storageMediumSearchResponse")
public class StorageMediumSearchResponse extends WsReponse {

    protected AllStoragemediumsResponse allStoragemediums;
    protected Boolean searchIsComplete;

    /**
     * Obtient la valeur de la propriété allStoragemediums.
     * 
     * @return
     *     possible object is
     *     {@link AllStoragemediumsResponse }
     *     
     */
    public AllStoragemediumsResponse getAllStoragemediums() {
        return allStoragemediums;
    }

    /**
     * Définit la valeur de la propriété allStoragemediums.
     * 
     * @param value
     *     allowed object is
     *     {@link AllStoragemediumsResponse }
     *     
     */
    public void setAllStoragemediums(AllStoragemediumsResponse value) {
        this.allStoragemediums = value;
    }

    /**
     * Obtient la valeur de la propriété searchIsComplete.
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
     * Définit la valeur de la propriété searchIsComplete.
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
        return "StorageMediumSearchResponse{" +
                "allStoragemediums=" + allStoragemediums +
                ", searchIsComplete=" + searchIsComplete +
                '}';
    }
}
