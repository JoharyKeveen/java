
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackageread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour filterDTO complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="filterDTO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="fetchCurrentValid" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="fetchFutureValid" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="fetchNoLongerValid" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "filterDTO", propOrder = {

})
public class FilterDTO {

    protected Boolean fetchCurrentValid;
    protected Boolean fetchFutureValid;
    protected Boolean fetchNoLongerValid;

    /**
     * Obtient la valeur de la propri�t� fetchCurrentValid.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isFetchCurrentValid() {
        return fetchCurrentValid;
    }

    /**
     * D�finit la valeur de la propri�t� fetchCurrentValid.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setFetchCurrentValid(Boolean value) {
        this.fetchCurrentValid = value;
    }

    /**
     * Obtient la valeur de la propri�t� fetchFutureValid.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isFetchFutureValid() {
        return fetchFutureValid;
    }

    /**
     * D�finit la valeur de la propri�t� fetchFutureValid.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setFetchFutureValid(Boolean value) {
        this.fetchFutureValid = value;
    }

    /**
     * Obtient la valeur de la propri�t� fetchNoLongerValid.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isFetchNoLongerValid() {
        return fetchNoLongerValid;
    }

    /**
     * D�finit la valeur de la propri�t� fetchNoLongerValid.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setFetchNoLongerValid(Boolean value) {
        this.fetchNoLongerValid = value;
    }

}
