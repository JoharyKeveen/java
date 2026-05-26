
package api.cms.domain.AllowedRateplansRead;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Classe Java pour numRpListpartResponse complex type.
 * 
 * &lt;p&gt;Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="numRpListpartResponse"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;all&amp;gt;
 *         &amp;lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="rpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="rpVscode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="rpShdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="rpDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="contractedServicesList" type="{http://ericsson.com/services/ws_CMI_5/allowedrateplansread}contractedServicesListResponse" minOccurs="0"/&amp;gt;
 *       &amp;lt;/all&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "numRpListpartResponse", propOrder = {

})
public class NumRpListpartResponse {

    protected Long rpcode;
    protected String rpcodePub;
    protected Long rpVscode;
    protected String rpShdes;
    protected String rpDes;
    protected ContractedServicesListResponse contractedServicesList;

    /**
     * Obtient la valeur de la propri�t� rpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRpcode() {
        return rpcode;
    }

    /**
     * D�finit la valeur de la propri�t� rpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRpcode(Long value) {
        this.rpcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� rpcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRpcodePub() {
        return rpcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� rpcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRpcodePub(String value) {
        this.rpcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� rpVscode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRpVscode() {
        return rpVscode;
    }

    /**
     * D�finit la valeur de la propri�t� rpVscode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRpVscode(Long value) {
        this.rpVscode = value;
    }

    /**
     * Obtient la valeur de la propri�t� rpShdes.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRpShdes() {
        return rpShdes;
    }

    /**
     * D�finit la valeur de la propri�t� rpShdes.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRpShdes(String value) {
        this.rpShdes = value;
    }

    /**
     * Obtient la valeur de la propri�t� rpDes.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRpDes() {
        return rpDes;
    }

    /**
     * D�finit la valeur de la propri�t� rpDes.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRpDes(String value) {
        this.rpDes = value;
    }

    /**
     * Obtient la valeur de la propri�t� contractedServicesList.
     * 
     * @return
     *     possible object is
     *     {@link ContractedServicesListResponse }
     *     
     */
    public ContractedServicesListResponse getContractedServicesList() {
        return contractedServicesList;
    }

    /**
     * D�finit la valeur de la propri�t� contractedServicesList.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractedServicesListResponse }
     *     
     */
    public void setContractedServicesList(ContractedServicesListResponse value) {
        this.contractedServicesList = value;
    }

}
