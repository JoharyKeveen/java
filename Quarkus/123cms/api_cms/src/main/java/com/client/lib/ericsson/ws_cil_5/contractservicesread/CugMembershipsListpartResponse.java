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
 * <p>Classe Java pour cugMembershipsListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="cugMembershipsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="cugId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cugName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cugInterlockCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cugIndex" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="basicservicegroupassigments" type="{http://ericsson.com/services/ws_CIL_5/contractservicesread}basicservicegroupassigmentsResponse" minOccurs="0"/>
 *         &lt;element name="cugPendingStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "cugMembershipsListpartResponse", propOrder = {

})
@XmlRootElement(name = "cugMembershipsListpartResponse")
public class CugMembershipsListpartResponse {

    protected Long cugId;
    protected String cugName;
    protected String cugInterlockCode;
    protected Long cugIndex;
    protected BasicservicegroupassigmentsResponse basicservicegroupassigments;
    protected BigInteger cugPendingStatus;

    /**
     * Obtient la valeur de la propri�t� cugId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCugId() {
        return cugId;
    }

    /**
     * D�finit la valeur de la propri�t� cugId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCugId(Long value) {
        this.cugId = value;
    }

    /**
     * Obtient la valeur de la propri�t� cugName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCugName() {
        return cugName;
    }

    /**
     * D�finit la valeur de la propri�t� cugName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCugName(String value) {
        this.cugName = value;
    }

    /**
     * Obtient la valeur de la propri�t� cugInterlockCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCugInterlockCode() {
        return cugInterlockCode;
    }

    /**
     * D�finit la valeur de la propri�t� cugInterlockCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCugInterlockCode(String value) {
        this.cugInterlockCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� cugIndex.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCugIndex() {
        return cugIndex;
    }

    /**
     * D�finit la valeur de la propri�t� cugIndex.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCugIndex(Long value) {
        this.cugIndex = value;
    }

    /**
     * Obtient la valeur de la propri�t� basicservicegroupassigments.
     * 
     * @return
     *     possible object is
     *     {@link BasicservicegroupassigmentsResponse }
     *     
     */
    public BasicservicegroupassigmentsResponse getBasicservicegroupassigments() {
        return basicservicegroupassigments;
    }

    /**
     * D�finit la valeur de la propri�t� basicservicegroupassigments.
     * 
     * @param value
     *     allowed object is
     *     {@link BasicservicegroupassigmentsResponse }
     *     
     */
    public void setBasicservicegroupassigments(BasicservicegroupassigmentsResponse value) {
        this.basicservicegroupassigments = value;
    }

    /**
     * Obtient la valeur de la propri�t� cugPendingStatus.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCugPendingStatus() {
        return cugPendingStatus;
    }

    /**
     * D�finit la valeur de la propri�t� cugPendingStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCugPendingStatus(BigInteger value) {
        this.cugPendingStatus = value;
    }

}
