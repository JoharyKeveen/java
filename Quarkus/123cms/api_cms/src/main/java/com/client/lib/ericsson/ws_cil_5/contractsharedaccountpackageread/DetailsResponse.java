
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackageread;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour detailsResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="detailsResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="sharedAccountPackageAssignmentDetailDTO" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackageread}sharedAccountPackageAssignmentDetailDTO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "detailsResponse", propOrder = {
    "sharedAccountPackageAssignmentDetailDTO"
})
@XmlRootElement(name = "detailsResponse")
public class DetailsResponse {

    protected List<SharedAccountPackageAssignmentDetailDTO> sharedAccountPackageAssignmentDetailDTO;

    /**
     * Gets the value of the sharedAccountPackageAssignmentDetailDTO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the sharedAccountPackageAssignmentDetailDTO property.
     * 
     * <p>
     * For test.example, to add a new item, do as follows:
     * <pre>
     *    getSharedAccountPackageAssignmentDetailDTO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SharedAccountPackageAssignmentDetailDTO }
     * 
     * 
     */
    public List<SharedAccountPackageAssignmentDetailDTO> getSharedAccountPackageAssignmentDetailDTO() {
        if (sharedAccountPackageAssignmentDetailDTO == null) {
            sharedAccountPackageAssignmentDetailDTO = new ArrayList<SharedAccountPackageAssignmentDetailDTO>();
        }
        return this.sharedAccountPackageAssignmentDetailDTO;
    }

}
