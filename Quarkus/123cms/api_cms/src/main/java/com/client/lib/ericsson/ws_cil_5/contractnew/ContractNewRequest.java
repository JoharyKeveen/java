package com.client.lib.ericsson.ws_cil_5.contractnew;


import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>Classe Java pour contractResourcesReplaceRequest complex type.
 *
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="contractResourcesReplaceRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="inputAttributes" type="{http://ericsson.com/services/ws_CIL_5/contractnew}inputAttributes" minOccurs="0"/>
 *         &lt;element name="sessionChangeRequest" type="{http://ericsson.com/services/ws_CIL_5/sessionchange}sessionChangeRequest" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractNewRequest", propOrder = {

})
@XmlRootElement(name = "contractNewRequest")
public class ContractNewRequest {
    protected InputAttributes inputAttributes;
    protected SessionChangeRequest sessionChangeRequest;

    public InputAttributes getInputAttributes() {
        return inputAttributes;
    }

    public void setInputAttributes(InputAttributes inputAttributes) {
        this.inputAttributes = inputAttributes;
    }

    public SessionChangeRequest getSessionChangeRequest() {
        return sessionChangeRequest;
    }

    public void setSessionChangeRequest(SessionChangeRequest sessionChangeRequest) {
        this.sessionChangeRequest = sessionChangeRequest;
    }
}
