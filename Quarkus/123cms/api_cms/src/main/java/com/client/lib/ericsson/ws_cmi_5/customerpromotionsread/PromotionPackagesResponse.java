
package com.client.lib.ericsson.ws_cmi_5.customerpromotionsread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;


/**
 * <p>Java class for promotionPackagesResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="promotionPackagesResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="customerPromotionsReadOutPutDTO" type="{http://ericsson.com/services/ws_CMI_5/customerpromotionsread}customerPromotionsReadOutPutDTO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "promotionPackagesResponse", propOrder = {
    "customerPromotionsReadOutPutDTO"
})
@XmlRootElement(name = "promotionPackagesResponse")
public class PromotionPackagesResponse {

    protected List<CustomerPromotionsReadOutPutDTO> customerPromotionsReadOutPutDTO;

    /**
     * Gets the value of the customerPromotionsReadOutPutDTO property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the customerPromotionsReadOutPutDTO property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCustomerPromotionsReadOutPutDTO().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CustomerPromotionsReadOutPutDTO }
     * 
     * 
     */
    public List<CustomerPromotionsReadOutPutDTO> getCustomerPromotionsReadOutPutDTO() {
        if (customerPromotionsReadOutPutDTO == null) {
            customerPromotionsReadOutPutDTO = new ArrayList<CustomerPromotionsReadOutPutDTO>();
        }
        return this.customerPromotionsReadOutPutDTO;
    }

}
