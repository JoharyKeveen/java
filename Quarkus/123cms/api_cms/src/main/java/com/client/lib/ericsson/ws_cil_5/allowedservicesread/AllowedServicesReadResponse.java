
package com.client.lib.ericsson.ws_cil_5.allowedservicesread;

import com.client.lib.ericsson.ws_reponse.WsReponse;
import com.fasterxml.jackson.annotation.JsonInclude;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for allowedServicesReadResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="allowedServicesReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rpVscode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="listSpCode" type="{http://ericsson.com/services/ws_CIL_5/allowedservicesread}listSpCodeResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "allowedServicesReadResponse", propOrder = {

})
@XmlRootElement(name = "allowedServicesReadResponse")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AllowedServicesReadResponse  extends WsReponse {

    protected Long rpcode;
    protected String rpcodePub;
    protected Long rpVscode;
    protected ListSpCodeResponse listSpCode;

    /**
     * Gets the value of the rpcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRpcode() {
        return rpcode;
    }

    /**
     * Sets the value of the rpcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRpcode(Long value) {
        this.rpcode = value;
    }

    /**
     * Gets the value of the rpcodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRpcodePub() {
        return rpcodePub;
    }

    /**
     * Sets the value of the rpcodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRpcodePub(String value) {
        this.rpcodePub = value;
    }

    /**
     * Gets the value of the rpVscode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRpVscode() {
        return rpVscode;
    }

    /**
     * Sets the value of the rpVscode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRpVscode(Long value) {
        this.rpVscode = value;
    }

    /**
     * Gets the value of the listSpCode property.
     * 
     * @return
     *     possible object is
     *     {@link ListSpCodeResponse }
     *     
     */
    public ListSpCodeResponse getListSpCode() {
        return listSpCode;
    }

    /**
     * Sets the value of the listSpCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link ListSpCodeResponse }
     *     
     */
    public void setListSpCode(ListSpCodeResponse value) {
        this.listSpCode = value;
    }

    @Override
    public String toString() {
        return "AllowedServicesReadResponse{" +
                "rpcode=" + rpcode +
                ", rpcodePub='" + rpcodePub + '\'' +
                ", rpVscode=" + rpVscode +
                ", listSpCode=" + listSpCode +
                '}';
    }
}
