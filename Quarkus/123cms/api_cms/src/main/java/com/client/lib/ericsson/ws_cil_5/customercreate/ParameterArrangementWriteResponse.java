package com.client.lib.ericsson.ws_cil_5.customercreate;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour parameterArrangementWriteResponse complex type.
 *
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="parameterArrangementWriteResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="cspId" type="{http://ericsson.com/services/ws_CIL_5/paymentarrangementwrite}long" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "parameterArrangementWriteResponse",namespace = "http://ericsson.com/services/ws_CIL_5/paymentarrangementwrite", propOrder = {

})
@XmlRootElement(name = "parameterArrangementWriteResponse")

public class ParameterArrangementWriteResponse {


    protected Long cspId;

    public Long getCspId() {
        return cspId;
    }

    public void setCspId(Long cspId) {
        this.cspId = cspId;
    }
}