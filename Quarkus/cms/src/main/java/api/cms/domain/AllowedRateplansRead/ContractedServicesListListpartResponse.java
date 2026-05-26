
package api.cms.domain.AllowedRateplansRead;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Classe Java pour contractedServicesListListpartResponse complex type.
 * 
 * &lt;p&gt;Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="contractedServicesListListpartResponse"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;all&amp;gt;
 *         &amp;lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="svShdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="svDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="servicepackagesList" type="{http://ericsson.com/services/ws_CMI_5/allowedrateplansread}servicepackagesListResponse" minOccurs="0"/&amp;gt;
 *       &amp;lt;/all&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractedServicesListListpartResponse", propOrder = {

})
public class ContractedServicesListListpartResponse {

    protected Long sncode;
    protected String sncodePub;
    protected String svShdes;
    protected String svDes;
    protected ServicepackagesListResponse servicepackagesList;

    /**
     * Obtient la valeur de la propri�t� sncode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSncode() {
        return sncode;
    }

    /**
     * D�finit la valeur de la propri�t� sncode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSncode(Long value) {
        this.sncode = value;
    }

    /**
     * Obtient la valeur de la propri�t� sncodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSncodePub() {
        return sncodePub;
    }

    /**
     * D�finit la valeur de la propri�t� sncodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSncodePub(String value) {
        this.sncodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� svShdes.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSvShdes() {
        return svShdes;
    }

    /**
     * D�finit la valeur de la propri�t� svShdes.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSvShdes(String value) {
        this.svShdes = value;
    }

    /**
     * Obtient la valeur de la propri�t� svDes.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSvDes() {
        return svDes;
    }

    /**
     * D�finit la valeur de la propri�t� svDes.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSvDes(String value) {
        this.svDes = value;
    }

    /**
     * Obtient la valeur de la propri�t� servicepackagesList.
     * 
     * @return
     *     possible object is
     *     {@link ServicepackagesListResponse }
     *     
     */
    public ServicepackagesListResponse getServicepackagesList() {
        return servicepackagesList;
    }

    /**
     * D�finit la valeur de la propri�t� servicepackagesList.
     * 
     * @param value
     *     allowed object is
     *     {@link ServicepackagesListResponse }
     *     
     */
    public void setServicepackagesList(ServicepackagesListResponse value) {
        this.servicepackagesList = value;
    }

}
