
package com.client.lib.ericsson.ws_cil_5.contractbundleread;

import javax.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;


/**
 * <p>Classe Java pour contractbundleinstancesResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractbundleinstancesResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="item" type="{http://ericsson.com/services/ws_CIL_5/contractbundleread}contractbundleinstancesListpartResponse" maxOccurs="unbounded"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractbundleinstancesResponse", propOrder = {
    "item"
})
@XmlRootElement(name = "contractbundleinstancesResponse")
public class ContractbundleinstancesResponse {

    @XmlElement(required = true)
    protected List<ContractbundleinstancesListpartResponse> item;

    /**
     * Gets the value of the item property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the item property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getItem().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractbundleinstancesListpartResponse }
     * 
     * 
     */
    public List<ContractbundleinstancesListpartResponse> getItem() {
        if (item == null) {
            item = new ArrayList<ContractbundleinstancesListpartResponse>();
        }
        return this.item;
    }

}
