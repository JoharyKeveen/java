package com.client.lib.ericsson.ws_cil_5.customercreate;


import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour addressWriteResponse complex type.
 *
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="addressWriteResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;all&gt;
 *         &lt;element name="adrSeq" type="{http://ericsson.com/services/ws_CIL_5/addresswrite}long" minOccurs="0"/&gt;
 *       &lt;/all&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "addressWriteResponse",namespace = "http://ericsson.com/services/ws_CIL_5/addresswrite", propOrder = {

})
@XmlRootElement(name = "addressWriteResponse")
public class AddressWriteResponse extends WsReponse {

    protected Long adrSeq;

    /**
     * Obtient la valeur de la propriété adrSeq.
     *
     * @return
     *     possible object is
     *     {@link Long }
     *
     */
    public Long getAdrSeq() {
        return adrSeq;
    }

    /**
     * Définit la valeur de la propriété adrSeq.
     *
     * @param value
     *     allowed object is
     *     {@link Long }
     *
     */
    public void setAdrSeq(Long value) {
        this.adrSeq = value;
    }

    @Override
    public String toString() {
        return "AddressWriteResponse{" +
                "adrSeq=" + adrSeq +
                '}';
    }
}

