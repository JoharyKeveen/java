
package com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;


/**
 * <p>Classe Java pour dntypesRequest complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="dntypesRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="dnCode" type="{http://www.w3.org/2001/XMLSchema}long" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dntypesRequest", propOrder = {
    "dnCode"
})
public class DntypesRequest {

    @XmlElement(type = Long.class)
    protected List<Long> dnCode;

//    public List<Long> getDnCode() {
//        if (dnCode == null) {
//            dnCode = new ArrayList<Long>();
//        }
//        return this.dnCode;
//    }
//
//    public void setDnCode(List<Long> dnCode) {
//        this.dnCode = dnCode;
//    }


    public List<Long> getDnCode() {
        return dnCode;
    }

    public void setDnCode(List<Long> dnCode) {
        this.dnCode = dnCode;
    }
}
