//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.30 � 02:01:02 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractservicesread;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour portsListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="portsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="cospPortnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cospStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="cospPortNp" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cospPortNpPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "portsListpartResponse", propOrder = {

})
@XmlRootElement(name = "portsListpartResponse")
public class PortsListpartResponse {

    protected String cospPortnum;
    protected BigInteger cospStatus;
    protected Long cospPortNp;
    protected String cospPortNpPub;

    /**
     * Obtient la valeur de la propri�t� cospPortnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCospPortnum() {
        return cospPortnum;
    }

    /**
     * D�finit la valeur de la propri�t� cospPortnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCospPortnum(String value) {
        this.cospPortnum = value;
    }

    /**
     * Obtient la valeur de la propri�t� cospStatus.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCospStatus() {
        return cospStatus;
    }

    /**
     * D�finit la valeur de la propri�t� cospStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCospStatus(BigInteger value) {
        this.cospStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� cospPortNp.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCospPortNp() {
        return cospPortNp;
    }

    /**
     * D�finit la valeur de la propri�t� cospPortNp.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCospPortNp(Long value) {
        this.cospPortNp = value;
    }

    /**
     * Obtient la valeur de la propri�t� cospPortNpPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCospPortNpPub() {
        return cospPortNpPub;
    }

    /**
     * D�finit la valeur de la propri�t� cospPortNpPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCospPortNpPub(String value) {
        this.cospPortNpPub = value;
    }

}
