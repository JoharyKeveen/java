
package com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour genericDirectoryNumberSearchResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="genericDirectoryNumberSearchResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="directorynumbers" type="{http://ericsson.com/services/ws_CIL_5/genericdirectorynumbersearch}directorynumbersResponse" minOccurs="0"/>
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
@XmlType(name = "genericDirectoryNumberSearchResponse", propOrder = {

})
@XmlRootElement(name = "genericDirectoryNumberSearchResponse")
public class GenericDirectoryNumberSearchResponse extends WsReponse {

    protected DirectorynumbersResponse directorynumbers;
    protected Boolean searchIsComplete;

    /**
     * Obtient la valeur de la propri�t� directorynumbers.
     * 
     * @return
     *     possible object is
     *     {@link DirectorynumbersResponse }
     *     
     */
    public DirectorynumbersResponse getDirectorynumbers() {
        return directorynumbers;
    }

    /**
     * D�finit la valeur de la propri�t� directorynumbers.
     * 
     * @param value
     *     allowed object is
     *     {@link DirectorynumbersResponse }
     *     
     */
    public void setDirectorynumbers(DirectorynumbersResponse value) {
        this.directorynumbers = value;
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
