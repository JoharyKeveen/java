
package com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour blocksListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="blocksListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="dnBlockSeqno" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dnBlockStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="size" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="low" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="high" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "blocksListpartResponse", propOrder = {

})
@XmlRootElement(name = "blocksListpartResponse")
public class BlocksListpartResponse {

    protected Long dnBlockSeqno;
    protected String dnBlockStatus;
    protected Long size;
    protected String low;
    protected String high;

    /**
     * Obtient la valeur de la propri�t� dnBlockSeqno.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDnBlockSeqno() {
        return dnBlockSeqno;
    }

    /**
     * D�finit la valeur de la propri�t� dnBlockSeqno.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDnBlockSeqno(Long value) {
        this.dnBlockSeqno = value;
    }

    /**
     * Obtient la valeur de la propri�t� dnBlockStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDnBlockStatus() {
        return dnBlockStatus;
    }

    /**
     * D�finit la valeur de la propri�t� dnBlockStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDnBlockStatus(String value) {
        this.dnBlockStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� size.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSize() {
        return size;
    }

    /**
     * D�finit la valeur de la propri�t� size.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSize(Long value) {
        this.size = value;
    }

    /**
     * Obtient la valeur de la propri�t� low.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLow() {
        return low;
    }

    /**
     * D�finit la valeur de la propri�t� low.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLow(String value) {
        this.low = value;
    }

    /**
     * Obtient la valeur de la propri�t� high.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHigh() {
        return high;
    }

    /**
     * D�finit la valeur de la propri�t� high.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHigh(String value) {
        this.high = value;
    }

}
