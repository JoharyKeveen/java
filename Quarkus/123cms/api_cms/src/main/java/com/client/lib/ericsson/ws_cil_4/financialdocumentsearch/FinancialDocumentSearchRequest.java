
package com.client.lib.ericsson.ws_cil_4.financialdocumentsearch;


import com.client.lib.ericsson.ws_cil_4.sessionchange.SessionChangeRequest;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour financialDocumentSearchRequest complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="financialDocumentSearchRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="inputAttributes" type="{http://ericsson.com/services/ws_CIL_4/financialdocumentsearch}inputAttributes" minOccurs="0"/>
 *         &lt;element name="sessionChangeRequest" type="{http://ericsson.com/services/ws_CIL_4/sessionchange}sessionChangeRequest" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "financialDocumentSearchRequest", propOrder = {

})
@XmlRootElement(name = "financialDocumentSearchRequest")
public class FinancialDocumentSearchRequest {

    protected InputAttributes inputAttributes;
    protected SessionChangeRequest sessionChangeRequest;

    /**
     * Obtient la valeur de la propriété inputAttributes.
     * 
     * @return
     *     possible object is
     *     {@link InputAttributes }
     *     
     */
    public InputAttributes getInputAttributes() {
        return inputAttributes;
    }

    /**
     * Définit la valeur de la propriété inputAttributes.
     * 
     * @param value
     *     allowed object is
     *     {@link InputAttributes }
     *     
     */
    public void setInputAttributes(InputAttributes value) {
        this.inputAttributes = value;
    }

    /**
     * Obtient la valeur de la propriété sessionChangeRequest.
     * 
     * @return
     *     possible object is
     *     {@link SessionChangeRequest }
     *     
     */
    public SessionChangeRequest getSessionChangeRequest() {
        return sessionChangeRequest;
    }

    /**
     * Définit la valeur de la propriété sessionChangeRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link SessionChangeRequest }
     *     
     */
    public void setSessionChangeRequest(SessionChangeRequest value) {
        this.sessionChangeRequest = value;
    }

}
