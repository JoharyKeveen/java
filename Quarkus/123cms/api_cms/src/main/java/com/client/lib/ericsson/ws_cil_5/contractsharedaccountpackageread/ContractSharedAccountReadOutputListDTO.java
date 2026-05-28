
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackageread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractSharedAccountReadOutputListDTO complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractSharedAccountReadOutputListDTO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="outputList" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackageread}contractSharedAccountsResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractSharedAccountReadOutputListDTO", propOrder = {

})
public class ContractSharedAccountReadOutputListDTO {

    protected Long coId;
    protected ContractSharedAccountsResponse outputList;

    /**
     * Obtient la valeur de la propri�t� coId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoId() {
        return coId;
    }

    /**
     * D�finit la valeur de la propri�t� coId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoId(Long value) {
        this.coId = value;
    }

    /**
     * Obtient la valeur de la propri�t� outputList.
     * 
     * @return
     *     possible object is
     *     {@link ContractSharedAccountsResponse }
     *     
     */
    public ContractSharedAccountsResponse getOutputList() {
        return outputList;
    }

    /**
     * D�finit la valeur de la propri�t� outputList.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractSharedAccountsResponse }
     *     
     */
    public void setOutputList(ContractSharedAccountsResponse value) {
        this.outputList = value;
    }

}
