
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackageread;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour sharedAccountPackageAssignmentDetailDTO complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="sharedAccountPackageAssignmentDetailDTO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="accountId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="thresholdId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="thresholdValue" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "sharedAccountPackageAssignmentDetailDTO", propOrder = {

})
public class SharedAccountPackageAssignmentDetailDTO {

    protected Long accountId;
    protected BigInteger thresholdId;
    protected Double thresholdValue;

    /**
     * Obtient la valeur de la propri�t� accountId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAccountId() {
        return accountId;
    }

    /**
     * D�finit la valeur de la propri�t� accountId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAccountId(Long value) {
        this.accountId = value;
    }

    /**
     * Obtient la valeur de la propri�t� thresholdId.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getThresholdId() {
        return thresholdId;
    }

    /**
     * D�finit la valeur de la propri�t� thresholdId.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setThresholdId(BigInteger value) {
        this.thresholdId = value;
    }

    /**
     * Obtient la valeur de la propri�t� thresholdValue.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getThresholdValue() {
        return thresholdValue;
    }

    /**
     * D�finit la valeur de la propri�t� thresholdValue.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setThresholdValue(Double value) {
        this.thresholdValue = value;
    }

}
