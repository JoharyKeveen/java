
package api.cms.domain;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Classe Java pour sessionChangeRequest complex type.
 * 
 * &lt;p&gt;Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="sessionChangeRequest"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;all&amp;gt;
 *         &amp;lt;element name="values" type="{http://ericsson.com/services/ws_CIL_5/sessionchange}valuesRequest" minOccurs="0"/&amp;gt;
 *       &amp;lt;/all&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "sessionChangeRequest", propOrder = {

})
public class SessionChangeRequest {

    protected ValuesRequest values;

    /**
     * Obtient la valeur de la propri�t� values.
     * 
     * @return
     *     possible object is
     *     {@link ValuesRequest }
     *     
     */
    public ValuesRequest getValues() {
        return values;
    }

    /**
     * D�finit la valeur de la propri�t� values.
     * 
     * @param value
     *     allowed object is
     *     {@link ValuesRequest }
     *     
     */
    public void setValues(ValuesRequest value) {
        this.values = value;
    }

}
