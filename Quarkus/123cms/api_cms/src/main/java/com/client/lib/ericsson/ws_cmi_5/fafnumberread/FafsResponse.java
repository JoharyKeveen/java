
package com.client.lib.ericsson.ws_cmi_5.fafnumberread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;


/**
 * <p>Java class for fafsResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="fafsResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="fAFInformationDTO" type="{http://ericsson.com/services/ws_CMI_5/fafnumberread}fAFInformationDTO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "fafsResponse", propOrder = {
    "fafInformationDTO"
})
public class FafsResponse {

    @XmlElement(name = "fAFInformationDTO")
    protected List<FAFInformationDTO> fafInformationDTO;

    /**
     * Gets the value of the fafInformationDTO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the fafInformationDTO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFAFInformationDTO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FAFInformationDTO }
     * 
     * 
     */
    public List<FAFInformationDTO> getFAFInformationDTO() {
        if (fafInformationDTO == null) {
            fafInformationDTO = new ArrayList<FAFInformationDTO>();
        }
        return this.fafInformationDTO;
    }

}
