package com.client.lib.ericsson.ws_cil_5.contractcreate;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>Classe Java pour contractCreateResponse complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="contractCreateResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="contractNew" type="{http://www.w3.org/2001/XMLSchema}contractNewResponse" minOccurs="0"/>
 *         &lt;element name="contractDeviceAdd" type="{http://www.w3.org/2001/XMLSchema}contractDeviceAddResponse" minOccurs="0"/>
 *         &lt;element name="contracWrite" type="{http://www.w3.org/2001/XMLSchema}wsResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractCreateResponse", propOrder = {

})
@XmlRootElement(name = "contractCreateResponse")
public class ContractCreateResponse extends WsReponse {
    protected ContractNewResponse contractNew;
    protected ContractDeviceAddResponse contractDeviceAdd;
    protected String contracWrite;

    public ContractNewResponse getContractNew() {
        return contractNew;
    }

    public void setContractNew(ContractNewResponse contractNew) {
        this.contractNew = contractNew;
    }

    public ContractDeviceAddResponse getContractDeviceAdd() {
        return contractDeviceAdd;
    }

    public void setContractDeviceAdd(ContractDeviceAddResponse contractDeviceAdd) {
        this.contractDeviceAdd = contractDeviceAdd;
    }

    public String getContracWrite() {
        return contracWrite;
    }

    public void setContracWrite(String contracWrite) {
        this.contracWrite = contracWrite;
    }
}
