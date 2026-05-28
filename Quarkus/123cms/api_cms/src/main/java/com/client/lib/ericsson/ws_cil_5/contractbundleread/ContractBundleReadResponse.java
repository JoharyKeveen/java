
package com.client.lib.ericsson.ws_cil_5.contractbundleread;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractBundleReadResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractBundleReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="contractbundle" type="{http://ericsson.com/services/ws_CIL_5/contractbundleread}contractbundleResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractBundleReadResponse", propOrder = {

})
@XmlRootElement(name = "contractBundleReadResponse")
public class ContractBundleReadResponse extends WsReponse {

    protected ContractbundleResponse contractbundle;

    /**
     * Obtient la valeur de la propri�t� contractbundle.
     * 
     * @return
     *     possible object is
     *     {@link ContractbundleResponse }
     *     
     */
    public ContractbundleResponse getContractbundle() {
        return contractbundle;
    }

    /**
     * D�finit la valeur de la propri�t� contractbundle.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractbundleResponse }
     *     
     */
    public void setContractbundle(ContractbundleResponse value) {
        this.contractbundle = value;
    }

    @Override
    public String toString() {
        return "ContractBundleReadResponse{" +
                "contractbundle=" + contractbundle +
                '}';
    }
}
