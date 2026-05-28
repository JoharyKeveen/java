//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.29 � 02:26:20 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractserviceswrite;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractServicesWriteResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractServicesWriteResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="autochangedservices" type="{http://ericsson.com/services/ws_CIL_5/contractserviceswrite}autochangedservicesResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractServicesWriteResponse", propOrder = {

})
@XmlRootElement(name = "contractServicesWriteResponse", namespace = "http://ericsson.com/services/ws_CIL_5/contractserviceswrite")
public class ContractServicesWriteResponse extends WsReponse {

    protected AutochangedservicesResponse autochangedservices;

    /**
     * Obtient la valeur de la propri�t� autochangedservices.
     * 
     * @return
     *     possible object is
     *     {@link AutochangedservicesResponse }
     *     
     */
    public AutochangedservicesResponse getAutochangedservices() {
        return autochangedservices;
    }

    /**
     * D�finit la valeur de la propri�t� autochangedservices.
     * 
     * @param value
     *     allowed object is
     *     {@link AutochangedservicesResponse }
     *     
     */
    public void setAutochangedservices(AutochangedservicesResponse value) {
        this.autochangedservices = value;
    }

}
