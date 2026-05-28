package com.client.lib.ericsson.ws_cil_5.contractnew;


import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractNewResponse complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="contractInfoReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractNewResponse", namespace = "http://ericsson.com/services/ws_CIL_5/contractnew", propOrder = {

})
@XmlRootElement(name = "contractNewResponse")
public class ContractNewResponse extends WsReponse {
    protected Long coId;
    protected String coIdPub;

    public Long getCoId() {
        return coId;
    }

    public void setCoId(Long coId) {
        this.coId = coId;
    }

    public String getCoIdPub() {
        return coIdPub;
    }

    public void setCoIdPub(String coIdPub) {
        this.coIdPub = coIdPub;
    }
}
