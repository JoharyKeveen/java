
package com.client.lib.ericsson.ws_cmi_5.contractwrite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigInteger;


/**
 * <p>Classe Java pour coDevRetentionsListpartRequest complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="coDevRetentionsListpartRequest"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;all&gt;
 *         &lt;element name="retention" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *         &lt;element name="cdId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *       &lt;/all&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "coDevRetentionsListpartRequest", propOrder = {

})
@XmlRootElement(name = "coDevRetentionsListpartRequest")
public class CoDevRetentionsListpartRequest {

    protected BigInteger retention;
    protected BigInteger cdId;

    /**
     * Obtient la valeur de la propriété retention.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getRetention() {
        return retention;
    }

    /**
     * Définit la valeur de la propriété retention.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setRetention(BigInteger value) {
        this.retention = value;
    }

    /**
     * Obtient la valeur de la propriété cdId.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCdId() {
        return cdId;
    }

    /**
     * Définit la valeur de la propriété cdId.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCdId(BigInteger value) {
        this.cdId = value;
    }

}
