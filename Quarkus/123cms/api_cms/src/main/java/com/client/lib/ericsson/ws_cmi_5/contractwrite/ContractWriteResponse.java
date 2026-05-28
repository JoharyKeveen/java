
package com.client.lib.ericsson.ws_cmi_5.contractwrite;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractWriteResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractWriteResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;all&gt;
 *         &lt;element name="autoassignedservices" type="{http://ericsson.com/services/ws_CMI_5/contractwrite}autoassignedservicesResponse" minOccurs="0"/&gt;
 *       &lt;/all&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractWriteResponse", propOrder = {

})
@XmlRootElement(name = "contractWriteResponse")
public class ContractWriteResponse extends WsReponse {

    protected AutoassignedservicesResponse autoassignedservices;

    /**
     * Obtient la valeur de la propriété autoassignedservices.
     * 
     * @return
     *     possible object is
     *     {@link AutoassignedservicesResponse }
     *     
     */
    public AutoassignedservicesResponse getAutoassignedservices() {
        return autoassignedservices;
    }

    /**
     * Définit la valeur de la propriété autoassignedservices.
     * 
     * @param value
     *     allowed object is
     *     {@link AutoassignedservicesResponse }
     *     
     */
    public void setAutoassignedservices(AutoassignedservicesResponse value) {
        this.autoassignedservices = value;
    }

}
