
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackageread;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractSharedAccountsResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractSharedAccountsResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="contractSharedAccountReadOutputDTO" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackageread}contractSharedAccountReadOutputDTO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractSharedAccountsResponse", propOrder = {
    "contractSharedAccountReadOutputDTO"
})
@XmlRootElement(name = "contractSharedAccountsResponse")
public class ContractSharedAccountsResponse {

    protected List<ContractSharedAccountReadOutputDTO> contractSharedAccountReadOutputDTO;

    /**
     * Gets the value of the contractSharedAccountReadOutputDTO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the contractSharedAccountReadOutputDTO property.
     * 
     * <p>
     * For test.example, to add a new item, do as follows:
     * <pre>
     *    getContractSharedAccountReadOutputDTO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractSharedAccountReadOutputDTO }
     * 
     * 
     */
    public List<ContractSharedAccountReadOutputDTO> getContractSharedAccountReadOutputDTO() {
        if (contractSharedAccountReadOutputDTO == null) {
            contractSharedAccountReadOutputDTO = new ArrayList<ContractSharedAccountReadOutputDTO>();
        }
        return this.contractSharedAccountReadOutputDTO;
    }

}
