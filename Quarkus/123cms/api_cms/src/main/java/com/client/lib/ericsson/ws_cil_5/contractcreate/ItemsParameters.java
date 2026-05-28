
package com.client.lib.ericsson.ws_cil_5.contractcreate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour itemsParameters complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="itemsParameters">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="contractServiceParametersWrite" type="{http://ericsson.com/services/ws_CIL_5/contractserviceparameterswrite}contractServiceParametersWrite"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "itemsParameters",  propOrder = {
    "contractServiceParametersWrite",
})
public class ItemsParameters {
    @JsonIgnoreProperties(ignoreUnknown = true)
    protected ContractServiceParametersWrite contractServiceParametersWrite;

    public ContractServiceParametersWrite getContractServiceParametersWrite() {
        return contractServiceParametersWrite;
    }

    public void setContractServiceParametersWrite(ContractServiceParametersWrite contractServiceParametersWrite) {
        this.contractServiceParametersWrite = contractServiceParametersWrite;
    }
}
