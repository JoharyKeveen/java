
package com.client.lib.ericsson.ws_cmi_5.usagedatarecordsread;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for usageDataRecordsReadResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="usageDataRecordsReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="output" type="{http://ericsson.com/services/ws_CMI_5/usagedatarecordsread}outputResponse" minOccurs="0"/>
 *         &lt;element name="searchIsComplete" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "usageDataRecordsReadResponse", propOrder = {

})
@XmlRootElement(name = "usageDataRecordsReadResponse")
public class UsageDataRecordsReadResponse extends WsReponse {

    protected OutputResponse output;
    protected Boolean searchIsComplete;

    /**
     * Gets the value of the output property.
     * 
     * @return
     *     possible object is
     *     {@link OutputResponse }
     *     
     */
    public OutputResponse getOutput() {
        return output;
    }

    /**
     * Sets the value of the output property.
     * 
     * @param value
     *     allowed object is
     *     {@link OutputResponse }
     *     
     */
    public void setOutput(OutputResponse value) {
        this.output = value;
    }

    /**
     * Gets the value of the searchIsComplete property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isSearchIsComplete() {
        return searchIsComplete;
    }

    /**
     * Sets the value of the searchIsComplete property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setSearchIsComplete(Boolean value) {
        this.searchIsComplete = value;
    }

    @Override
    public String toString() {
        return "UsageDataRecordsReadResponse{" +
                "output=" + output +
                ", searchIsComplete=" + searchIsComplete +
                '}';
    }
}
