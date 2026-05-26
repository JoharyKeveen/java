
package api.cms.domain.AddressWrite;

import api.cms.domain.WsReponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Classe Java pour addressWriteResponse complex type.
 * 
 * &lt;p&gt;Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="addressWriteResponse"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;all&amp;gt;
 *         &amp;lt;element name="adrSeq" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *       &amp;lt;/all&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@ApplicationScoped
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "addressWriteResponse", propOrder = {

})
public class AddressWriteResponse extends WsReponse {

    protected Long adrSeq;

    /**
     * Obtient la valeur de la propri�t� adrSeq.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAdrSeq() {
        return adrSeq;
    }

    /**
     * D�finit la valeur de la propri�t� adrSeq.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAdrSeq(Long value) {
        this.adrSeq = value;
    }

}
