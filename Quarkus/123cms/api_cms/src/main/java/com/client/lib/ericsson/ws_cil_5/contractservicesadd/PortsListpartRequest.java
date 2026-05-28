//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.29 � 04:32:39 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractservicesadd;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour portsListpartRequest complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="portsListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="portId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="npcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="npcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="extResourceTypeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "portsListpartRequest", propOrder = {

})
@XmlRootElement(name = "portsListpartRequest")
public class PortsListpartRequest {

    protected Long portId;
    protected Long npcode;
    protected String npcodePub;
    protected String extResourceTypeCode;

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
     * Obtient la valeur de la propri�t� npcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getNpcode() {
        return npcode;
    }

    /**
     * D�finit la valeur de la propri�t� npcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setNpcode(Long value) {
        this.npcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� npcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNpcodePub() {
        return npcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� npcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNpcodePub(String value) {
        this.npcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� extResourceTypeCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExtResourceTypeCode() {
        return extResourceTypeCode;
    }

    /**
     * D�finit la valeur de la propri�t� extResourceTypeCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExtResourceTypeCode(String value) {
        this.extResourceTypeCode = value;
    }

}
