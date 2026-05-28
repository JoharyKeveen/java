
package com.client.lib.ericsson.ws_cil_5.directorynumberstatuswrite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour inputAttributes complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="inputAttributes">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="plcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="plnetId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dnNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "inputAttributes", propOrder = {

})
@XmlRootElement(name = "inputAttributes")
public class InputAttributes {
    protected Long plcode;
    protected Long plnetId;
    protected String dnNum;
    protected String status;

    public Long getPlcode() {
        return plcode;
    }

    public void setPlcode(Long plcode) {
        this.plcode = plcode;
    }

    public Long getPlnetId() {
        return plnetId;
    }

    public void setPlnetId(Long plnetId) {
        this.plnetId = plnetId;
    }

    public String getDnNum() {
        return dnNum;
    }

    public void setDnNum(String dnNum) {
        this.dnNum = dnNum;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
