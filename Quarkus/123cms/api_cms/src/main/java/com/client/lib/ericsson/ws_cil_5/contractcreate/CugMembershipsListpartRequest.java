package com.client.lib.ericsson.ws_cil_5.contractcreate;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>Classe Java pour cugMembershipsListpartRequest complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="cugMembershipsListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="cugId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="basicservicegroupassigments" type="{http://www.w3.org/2001/XMLSchema}basicservicegroupassigmentsRequest" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "cugMembershipsListpartRequest", propOrder = {

})
@XmlRootElement(name = "cugMembershipsListpartRequest")
public class CugMembershipsListpartRequest {

    protected Long cugId;
    protected BasicservicegroupassignementsRequest basicservicegroupassigments;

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
     * Obtient la valeur de la propri�t� basicservicegroupassigments.
     *
     * @return
     *     possible object is
     *     {@link BasicservicegroupassignementsRequest }
     *
     */
    public BasicservicegroupassignementsRequest getBasicservicegroupassigments() {
        return basicservicegroupassigments;
    }

    /**
     * D�finit la valeur de la propri�t� basicservicegroupassigments.
     *
     * @param value
     *     allowed object is
     *     {@link BasicservicegroupassignementsRequest }
     *
     */
    public void setBasicservicegroupassigments(BasicservicegroupassignementsRequest value) {
        this.basicservicegroupassigments = value;
    }

}
