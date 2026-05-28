
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackagewrite;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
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
 *         &lt;element name="accountId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="thresholdId" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         &lt;element name="thresholdValue" type="{http://www.w3.org/2001/XMLSchema}double"/>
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

    protected long accountId;
    @XmlElement(required = true)
    protected BigInteger thresholdId;
    protected double thresholdValue;

    /**
     * Obtient la valeur de la propri�t� accountId.
     * 
     */
    public long getAccountId() {
        return accountId;
    }

    /**
     * D�finit la valeur de la propri�t� accountId.
     * 
     */
    public void setAccountId(long value) {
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
     */
    public double getThresholdValue() {
        return thresholdValue;
    }

    /**
     * D�finit la valeur de la propri�t� thresholdValue.
     * 
     */
    public void setThresholdValue(double value) {
        this.thresholdValue = value;
    }

}
