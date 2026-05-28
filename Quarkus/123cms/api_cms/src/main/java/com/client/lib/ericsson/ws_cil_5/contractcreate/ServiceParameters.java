package com.client.lib.ericsson.ws_cil_5.contractcreate;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

/**
 * <p>Classe Java pour serviceParameters complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="serviceParameters">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="item" type="{http://www.w3.org/2001/XMLSchema}itemsParameters" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "serviceParameters", propOrder = {
        "item"
})
@XmlRootElement(name = "serviceParameters")
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServiceParameters {
    protected List<ItemsParameters> item;

    public List<ItemsParameters> getItem() {
        return item;
    }

    public void setItem(List<ItemsParameters> item) {
        this.item = item;
    }
}
