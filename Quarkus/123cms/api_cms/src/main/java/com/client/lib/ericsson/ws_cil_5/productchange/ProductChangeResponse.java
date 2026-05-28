
package com.client.lib.ericsson.ws_cil_5.productchange;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour productChangeResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="productChangeResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;all&gt;
 *         &lt;element name="servicesAdded" type="{http://ericsson.com/services/ws_CIL_5/productchange}servicesAddedResponse" minOccurs="0"/&gt;
 *         &lt;element name="servicesDropped" type="{http://ericsson.com/services/ws_CIL_5/productchange}servicesDroppedResponse" minOccurs="0"/&gt;
 *       &lt;/all&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "productChangeResponse", propOrder = {

})
@XmlRootElement(name = "productChangeResponse")
public class ProductChangeResponse extends WsReponse {

    protected ServicesAddedResponse servicesAdded;
    protected ServicesDroppedResponse servicesDropped;

    /**
     * Obtient la valeur de la propriété servicesAdded.
     * 
     * @return
     *     possible object is
     *     {@link ServicesAddedResponse }
     *     
     */
    public ServicesAddedResponse getServicesAdded() {
        return servicesAdded;
    }

    /**
     * Définit la valeur de la propriété servicesAdded.
     * 
     * @param value
     *     allowed object is
     *     {@link ServicesAddedResponse }
     *     
     */
    public void setServicesAdded(ServicesAddedResponse value) {
        this.servicesAdded = value;
    }

    /**
     * Obtient la valeur de la propriété servicesDropped.
     * 
     * @return
     *     possible object is
     *     {@link ServicesDroppedResponse }
     *     
     */
    public ServicesDroppedResponse getServicesDropped() {
        return servicesDropped;
    }

    /**
     * Définit la valeur de la propriété servicesDropped.
     * 
     * @param value
     *     allowed object is
     *     {@link ServicesDroppedResponse }
     *     
     */
    public void setServicesDropped(ServicesDroppedResponse value) {
        this.servicesDropped = value;
    }

}
