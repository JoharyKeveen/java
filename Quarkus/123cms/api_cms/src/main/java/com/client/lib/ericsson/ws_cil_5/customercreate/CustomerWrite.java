package com.client.lib.ericsson.ws_cil_5.customercreate;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>Classe Java pour customerWrite complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="customerWrite">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="csContresp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rsCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="partyRoleAssignments" type="{http://www.w3.org/2001/XMLSchema}itemsPartyCust" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "customerWrite", namespace = "http://ericsson.com/services/ws_CIL_5/customerwrite", propOrder = {

})
public class CustomerWrite {


    protected Boolean csContresp;
    protected String csStatus;
    protected Long rsCode;
    protected ItemPartyCust partyRoleAssignments;

    public Boolean getCsContresp() {
        return csContresp;
    }

    public void setCsContresp(Boolean csContresp) {
        this.csContresp = csContresp;
    }

    public String getCsStatus() {
        return csStatus;
    }

    public void setCsStatus(String csStatus) {
        this.csStatus = csStatus;
    }

    public Long getRsCode() {
        return rsCode;
    }

    public void setRsCode(Long rsCode) {
        this.rsCode = rsCode;
    }

    public ItemPartyCust getPartyRoleAssignments() {
        return partyRoleAssignments;
    }

    public void setPartyRoleAssignments(ItemPartyCust partyRoleAssignments) {
        this.partyRoleAssignments = partyRoleAssignments;
    }
}
