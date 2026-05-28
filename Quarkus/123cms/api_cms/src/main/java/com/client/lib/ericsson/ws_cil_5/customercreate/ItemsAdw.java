package com.client.lib.ericsson.ws_cil_5.customercreate;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour itemsAdw complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="itemsAdw">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="addressWrite" type="{http://ericsson.com/services/ws_CIL_5/addresswrite}addressWriteResponse" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "itemsAdw",propOrder = {
})
@XmlRootElement(name = "itemsAdw")
public class ItemsAdw {

    protected AddressWriteResponse addressWrite;

    public AddressWriteResponse getAddressWriteResponse() {
        return addressWrite;
    }

    public void setAddressWriteResponse(AddressWriteResponse addressWriteResponse) {
        this.addressWrite = addressWriteResponse;
    }
}

