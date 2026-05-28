
package com.client.lib.ericsson.ws_cmi_5.customerpromotionsread;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for customerPromotionsReadResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="customerPromotionsReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="promotionPackages" type="{http://ericsson.com/services/ws_CMI_5/customerpromotionsread}promotionPackagesResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "customerPromotionsReadResponse", propOrder = {

})
@XmlRootElement(name = "customerPromotionsReadResponse")
public class CustomerPromotionsReadResponse extends WsReponse {

    protected PromotionPackagesResponse promotionPackages;

    /**
     * Gets the value of the promotionPackages property.
     * 
     * @return
     *     possible object is
     *     {@link PromotionPackagesResponse }
     *     
     */
    public PromotionPackagesResponse getPromotionPackages() {
        return promotionPackages;
    }

    /**
     * Sets the value of the promotionPackages property.
     * 
     * @param value
     *     allowed object is
     *     {@link PromotionPackagesResponse }
     *     
     */
    public void setPromotionPackages(PromotionPackagesResponse value) {
        this.promotionPackages = value;
    }

    @Override
    public String toString() {
        return "CustomerPromotionsReadResponse{" +
                "promotionPackages=" + promotionPackages +
                '}';
    }
}
