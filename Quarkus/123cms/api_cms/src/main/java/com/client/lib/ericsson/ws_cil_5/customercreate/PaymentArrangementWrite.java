package com.client.lib.ericsson.ws_cil_5.customercreate;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour paymentArrangementWrite complex type.
 *
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="paymentArrangementWrite">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="cspPmntId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cspCeiling" type="{http://www.w3.org/2001/XMLSchema}cspCeiling" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "paymentArrangementWrite",namespace = "http://ericsson.com/services/ws_CIL_5/paymentarrangementwrite",propOrder = {

})
@XmlRootElement(name = "paymentArrangementWrite")
public class PaymentArrangementWrite {
    protected Long cspPmntId;
    protected CspCeiling cspCeiling;


    public Long getCspPmntId() {
        return cspPmntId;
    }

    public void setCspPmntId(Long cspPmntId) {
        this.cspPmntId = cspPmntId;
    }

    public CspCeiling getCspCeiling() {
        return cspCeiling;
    }

    public void setCspCeiling(CspCeiling cspCeiling) {
        this.cspCeiling = cspCeiling;
    }
}
