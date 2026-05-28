
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackageread;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractSharedAccountPackageReadResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractSharedAccountPackageReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="contractSharedAccountReadOutputListDTO" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackageread}contractSharedAccountReadOutputListDTO" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractSharedAccountPackageReadResponse", propOrder = {

})
@XmlRootElement(name="contractSharedAccountPackageReadResponse")
public class ContractSharedAccountPackageReadResponse extends WsReponse {

    protected ContractSharedAccountReadOutputListDTO contractSharedAccountReadOutputListDTO;

    /**
     * Obtient la valeur de la propri�t� contractSharedAccountReadOutputListDTO.
     * 
     * @return
     *     possible object is
     *     {@link ContractSharedAccountReadOutputListDTO }
     *     
     */
    public ContractSharedAccountReadOutputListDTO getContractSharedAccountReadOutputListDTO() {
        return contractSharedAccountReadOutputListDTO;
    }

    /**
     * D�finit la valeur de la propri�t� contractSharedAccountReadOutputListDTO.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractSharedAccountReadOutputListDTO }
     *     
     */
    public void setContractSharedAccountReadOutputListDTO(ContractSharedAccountReadOutputListDTO value) {
        this.contractSharedAccountReadOutputListDTO = value;
    }

}
