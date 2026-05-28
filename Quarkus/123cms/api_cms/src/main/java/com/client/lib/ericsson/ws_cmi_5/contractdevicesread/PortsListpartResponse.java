//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.10.08 � 08:49:10 AM EAT 
//


package com.client.lib.ericsson.ws_cmi_5.contractdevicesread;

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
 *         &lt;element name="portNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="portNpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="portNpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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

    protected String portNum;
    protected Long portNpcode;
    protected String portNpcodePub;

    /**
     * Obtient la valeur de la propri�t� portNum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPortNum() {
        return portNum;
    }

    /**
     * D�finit la valeur de la propri�t� portNum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPortNum(String value) {
        this.portNum = value;
    }

    /**
     * Obtient la valeur de la propri�t� portNpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPortNpcode() {
        return portNpcode;
    }

    /**
     * D�finit la valeur de la propri�t� portNpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPortNpcode(Long value) {
        this.portNpcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� portNpcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPortNpcodePub() {
        return portNpcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� portNpcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPortNpcodePub(String value) {
        this.portNpcodePub = value;
    }

    @Override
    public String toString() {
        return "PortsListpartResponse{" +
                "portNum='" + portNum + '\'' +
                ", portNpcode=" + portNpcode +
                ", portNpcodePub='" + portNpcodePub + '\'' +
                '}';
    }
}
