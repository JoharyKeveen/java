
package api.cms.domain.ContractRead;

import java.math.BigInteger;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Classe Java pour storageMediumsListpartResponse complex type.
 * 
 * &lt;p&gt;Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="storageMediumsListpartResponse"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;all&amp;gt;
 *         &amp;lt;element name="cdId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coStmedno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="smcId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="dlCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="portId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="portnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *       &amp;lt;/all&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "storageMediumsListpartResponse", propOrder = {

})
public class StorageMediumsListpartResponse {

    protected BigInteger cdId;
    protected String coStmedno;
    protected Long smcId;
    protected Long dlCode;
    protected Long portId;
    protected String portnum;

    /**
     * Obtient la valeur de la propri�t� cdId.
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
     * D�finit la valeur de la propri�t� cdId.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCdId(BigInteger value) {
        this.cdId = value;
    }

    /**
     * Obtient la valeur de la propri�t� coStmedno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoStmedno() {
        return coStmedno;
    }

    /**
     * D�finit la valeur de la propri�t� coStmedno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoStmedno(String value) {
        this.coStmedno = value;
    }

    /**
     * Obtient la valeur de la propri�t� smcId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSmcId() {
        return smcId;
    }

    /**
     * D�finit la valeur de la propri�t� smcId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSmcId(Long value) {
        this.smcId = value;
    }

    /**
     * Obtient la valeur de la propri�t� dlCode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDlCode() {
        return dlCode;
    }

    /**
     * D�finit la valeur de la propri�t� dlCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDlCode(Long value) {
        this.dlCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� portId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPortId() {
        return portId;
    }

    /**
     * D�finit la valeur de la propri�t� portId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPortId(Long value) {
        this.portId = value;
    }

    /**
     * Obtient la valeur de la propri�t� portnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPortnum() {
        return portnum;
    }

    /**
     * D�finit la valeur de la propri�t� portnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPortnum(String value) {
        this.portnum = value;
    }

}
