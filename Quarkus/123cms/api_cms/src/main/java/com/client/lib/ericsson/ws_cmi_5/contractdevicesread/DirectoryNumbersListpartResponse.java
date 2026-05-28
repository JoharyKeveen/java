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
 * <p>Classe Java pour directoryNumbersListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="directoryNumbersListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="dirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dnNpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dnNpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "directoryNumbersListpartResponse", propOrder = {

})
@XmlRootElement(name = "directoryNumbersListpartResponse")
public class DirectoryNumbersListpartResponse {

    protected String dirnum;
    protected Long dnNpcode;
    protected String dnNpcodePub;

    /**
     * Obtient la valeur de la propri�t� dirnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDirnum() {
        return dirnum;
    }

    /**
     * D�finit la valeur de la propri�t� dirnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirnum(String value) {
        this.dirnum = value;
    }

    /**
     * Obtient la valeur de la propri�t� dnNpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDnNpcode() {
        return dnNpcode;
    }

    /**
     * D�finit la valeur de la propri�t� dnNpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDnNpcode(Long value) {
        this.dnNpcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� dnNpcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDnNpcodePub() {
        return dnNpcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� dnNpcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDnNpcodePub(String value) {
        this.dnNpcodePub = value;
    }

}
