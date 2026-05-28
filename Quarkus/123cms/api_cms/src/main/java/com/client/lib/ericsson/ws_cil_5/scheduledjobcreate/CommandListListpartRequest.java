
package com.client.lib.ericsson.ws_cil_5.scheduledjobcreate;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import com.client.lib.lhsws.svlany.Svlany;


/**
 * <p>Java class for commandListListpartRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="commandListListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="commandName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="commandInput" type="{http://lhsgroup.com/lhsws/svlany}svlany" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "commandListListpartRequest", propOrder = {

})
public class CommandListListpartRequest {

    protected String commandName;
    protected Svlany commandInput;

    /**
     * Gets the value of the commandName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCommandName() {
        return commandName;
    }

    /**
     * Sets the value of the commandName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCommandName(String value) {
        this.commandName = value;
    }

    /**
     * Gets the value of the commandInput property.
     * 
     * @return
     *     possible object is
     *     {@link Svlany }
     *     
     */
    public Svlany getCommandInput() {
        return commandInput;
    }

    /**
     * Sets the value of the commandInput property.
     * 
     * @param value
     *     allowed object is
     *     {@link Svlany }
     *     
     */
    public void setCommandInput(Svlany value) {
        this.commandInput = value;
    }

}
