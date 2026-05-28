
package com.client.lib.ericsson.ws_cil_5.contractcreate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour itemsResources complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="itemsResources">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="contractServiceResourcesWrite" type="{http://www.w3.org/2001/XMLSchema}contractServiceResourcesWrite" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "itemsResources",  propOrder = {
    "contractServiceResourcesWrite"
})
public class ItemsResources {
    @JsonIgnoreProperties(ignoreUnknown = true)
    protected ContractServiceResourcesWrite contractServiceResourcesWrite;

    public ContractServiceResourcesWrite getContractServiceResourcesWrite() {
        return contractServiceResourcesWrite;
    }

    public void setContractServiceResourcesWrite(ContractServiceResourcesWrite contractServiceResourcesWrite) {
        this.contractServiceResourcesWrite = contractServiceResourcesWrite;
    }
}
