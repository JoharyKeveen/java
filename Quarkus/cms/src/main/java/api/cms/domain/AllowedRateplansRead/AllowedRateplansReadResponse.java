
package api.cms.domain.AllowedRateplansRead;

import api.cms.domain.WsReponse;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Classe Java pour allowedRateplansReadResponse complex type.
 * 
 * &lt;p&gt;Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="allowedRateplansReadResponse"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;all&amp;gt;
 *         &amp;lt;element name="defPrgRpCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="numRp" type="{http://ericsson.com/services/ws_CMI_5/allowedrateplansread}numRpResponse" minOccurs="0"/&amp;gt;
 *       &amp;lt;/all&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "allowedRateplansReadResponse", propOrder = {

})
public class AllowedRateplansReadResponse extends WsReponse {

    protected Long defPrgRpCode;
    protected NumRpResponse numRp;

    /**
     * Obtient la valeur de la propri�t� defPrgRpCode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDefPrgRpCode() {
        return defPrgRpCode;
    }

    /**
     * D�finit la valeur de la propri�t� defPrgRpCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDefPrgRpCode(Long value) {
        this.defPrgRpCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� numRp.
     * 
     * @return
     *     possible object is
     *     {@link NumRpResponse }
     *     
     */
    public NumRpResponse getNumRp() {
        return numRp;
    }

    /**
     * D�finit la valeur de la propri�t� numRp.
     * 
     * @param value
     *     allowed object is
     *     {@link NumRpResponse }
     *     
     */
    public void setNumRp(NumRpResponse value) {
        this.numRp = value;
    }

}
