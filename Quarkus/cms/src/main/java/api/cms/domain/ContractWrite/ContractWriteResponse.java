
package api.cms.domain.ContractWrite;

import api.cms.domain.WsReponse;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Classe Java pour contractWriteResponse complex type.
 * 
 * &lt;p&gt;Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="contractWriteResponse"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;all&amp;gt;
 *         &amp;lt;element name="autoassignedservices" type="{http://ericsson.com/services/ws_CMI_5/contractwrite}autoassignedservicesResponse" minOccurs="0"/&amp;gt;
 *       &amp;lt;/all&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractWriteResponse", propOrder = {

})
public class ContractWriteResponse extends WsReponse {

    protected AutoassignedservicesResponse autoassignedservices;

    /**
     * Obtient la valeur de la propri�t� autoassignedservices.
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
     * D�finit la valeur de la propri�t� autoassignedservices.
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
