
package api.cms.domain.AllowedRateplansRead;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Classe Java pour servicepackagesListListpartResponse complex type.
 * 
 * &lt;p&gt;Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="servicepackagesListListpartResponse"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;all&amp;gt;
 *         &amp;lt;element name="spcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="spcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="spShdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="spDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *       &amp;lt;/all&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "servicepackagesListListpartResponse", propOrder = {

})
public class ServicepackagesListListpartResponse {

    protected Long spcode;
    protected String spcodePub;
    protected String spShdes;
    protected String spDes;

    /**
     * Obtient la valeur de la propri�t� spcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSpcode() {
        return spcode;
    }

    /**
     * D�finit la valeur de la propri�t� spcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSpcode(Long value) {
        this.spcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� spcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSpcodePub() {
        return spcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� spcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSpcodePub(String value) {
        this.spcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� spShdes.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSpShdes() {
        return spShdes;
    }

    /**
     * D�finit la valeur de la propri�t� spShdes.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSpShdes(String value) {
        this.spShdes = value;
    }

    /**
     * Obtient la valeur de la propri�t� spDes.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSpDes() {
        return spDes;
    }

    /**
     * D�finit la valeur de la propri�t� spDes.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSpDes(String value) {
        this.spDes = value;
    }

}
