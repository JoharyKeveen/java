
package com.client.lib.ericsson.ws_cil_5.contractresourcesreplace;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractResourcesReplaceResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractResourcesReplaceResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="resNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="directoryNumbers" type="{http://ericsson.com/services/ws_CIL_5/contractresourcesreplace}directoryNumbersResponse" minOccurs="0"/>
 *         &lt;element name="ports" type="{http://ericsson.com/services/ws_CIL_5/contractresourcesreplace}portsResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractResourcesReplaceResponse", propOrder = {

})
@XmlRootElement(name = "contractResourcesReplaceResponse")
public class ContractResourcesReplaceResponse extends WsReponse {

    protected String resNum;
    protected DirectoryNumbersResponse directoryNumbers;
    protected PortsResponse ports;

    /**
     * Obtient la valeur de la propriété resNum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResNum() {
        return resNum;
    }

    /**
     * Définit la valeur de la propriété resNum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResNum(String value) {
        this.resNum = value;
    }

    /**
     * Obtient la valeur de la propriété directoryNumbers.
     * 
     * @return
     *     possible object is
     *     {@link DirectoryNumbersResponse }
     *     
     */
    public DirectoryNumbersResponse getDirectoryNumbers() {
        return directoryNumbers;
    }

    /**
     * Définit la valeur de la propriété directoryNumbers.
     * 
     * @param value
     *     allowed object is
     *     {@link DirectoryNumbersResponse }
     *     
     */
    public void setDirectoryNumbers(DirectoryNumbersResponse value) {
        this.directoryNumbers = value;
    }

    /**
     * Obtient la valeur de la propriété ports.
     * 
     * @return
     *     possible object is
     *     {@link PortsResponse }
     *     
     */
    public PortsResponse getPorts() {
        return ports;
    }

    /**
     * Définit la valeur de la propriété ports.
     * 
     * @param value
     *     allowed object is
     *     {@link PortsResponse }
     *     
     */
    public void setPorts(PortsResponse value) {
        this.ports = value;
    }

}
