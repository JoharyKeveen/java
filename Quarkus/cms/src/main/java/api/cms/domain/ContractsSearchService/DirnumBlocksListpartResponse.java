
package api.cms.domain.ContractsSearchService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Classe Java pour dirnumBlocksListpartResponse complex type.
 * 
 * &lt;p&gt;Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="dirnumBlocksListpartResponse"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;all&amp;gt;
 *         &amp;lt;element name="lowerExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="upperExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *       &amp;lt;/all&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dirnumBlocksListpartResponse", propOrder = {

})
public class DirnumBlocksListpartResponse {

    protected String lowerExt;
    protected String upperExt;

    /**
     * Obtient la valeur de la propri�t� lowerExt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLowerExt() {
        return lowerExt;
    }

    /**
     * D�finit la valeur de la propri�t� lowerExt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLowerExt(String value) {
        this.lowerExt = value;
    }

    /**
     * Obtient la valeur de la propri�t� upperExt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUpperExt() {
        return upperExt;
    }

    /**
     * D�finit la valeur de la propri�t� upperExt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUpperExt(String value) {
        this.upperExt = value;
    }

}
