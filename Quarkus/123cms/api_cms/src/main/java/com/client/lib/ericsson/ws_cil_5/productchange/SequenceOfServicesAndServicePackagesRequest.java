
package com.client.lib.ericsson.ws_cil_5.productchange;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour sequenceOfServicesAndServicePackagesRequest complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="sequenceOfServicesAndServicePackagesRequest"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="item" type="{http://ericsson.com/services/ws_CIL_5/productchange}sequenceOfServicesAndServicePackagesListpartRequest" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "sequenceOfServicesAndServicePackagesRequest", propOrder = {
    "item"
})
@XmlRootElement(name = "sequenceOfServicesAndServicePackagesRequest")
public class SequenceOfServicesAndServicePackagesRequest {

    protected List<SequenceOfServicesAndServicePackagesListpartRequest> item;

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
     * For test.example, to add a new item, do as follows:
     * <pre>
     *    getItem().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SequenceOfServicesAndServicePackagesListpartRequest }
     * 
     * 
     */
    public List<SequenceOfServicesAndServicePackagesListpartRequest> getItem() {
        if (item == null) {
            item = new ArrayList<SequenceOfServicesAndServicePackagesListpartRequest>();
        }
        return this.item;
    }

}
