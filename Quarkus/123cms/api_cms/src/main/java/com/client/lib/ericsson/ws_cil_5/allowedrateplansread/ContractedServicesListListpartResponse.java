
package com.client.lib.ericsson.ws_cil_5.allowedrateplansread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for contractedServicesListListpartResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="contractedServicesListListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="svShdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="svDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="servicepackagesList" type="{http://ericsson.com/services/ws_CIL_5/allowedrateplansread}servicepackagesListResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractedServicesListListpartResponse", propOrder = {

})
public class ContractedServicesListListpartResponse {

    protected Long sncode;
    protected String sncodePub;
    protected String svShdes;
    protected String svDes;
    protected ServicepackagesListResponse servicepackagesList;

    /**
     * Gets the value of the sncode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSncode() {
        return sncode;
    }

    /**
     * Sets the value of the sncode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSncode(Long value) {
        this.sncode = value;
    }

    /**
     * Gets the value of the sncodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSncodePub() {
        return sncodePub;
    }

    /**
     * Sets the value of the sncodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSncodePub(String value) {
        this.sncodePub = value;
    }

    /**
     * Gets the value of the svShdes property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSvShdes() {
        return svShdes;
    }

    /**
     * Sets the value of the svShdes property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSvShdes(String value) {
        this.svShdes = value;
    }

    /**
     * Gets the value of the svDes property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSvDes() {
        return svDes;
    }

    /**
     * Sets the value of the svDes property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSvDes(String value) {
        this.svDes = value;
    }

    /**
     * Gets the value of the servicepackagesList property.
     * 
     * @return
     *     possible object is
     *     {@link ServicepackagesListResponse }
     *     
     */
    public ServicepackagesListResponse getServicepackagesList() {
        return servicepackagesList;
    }

    /**
     * Sets the value of the servicepackagesList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ServicepackagesListResponse }
     *     
     */
    public void setServicepackagesList(ServicepackagesListResponse value) {
        this.servicepackagesList = value;
    }

}
