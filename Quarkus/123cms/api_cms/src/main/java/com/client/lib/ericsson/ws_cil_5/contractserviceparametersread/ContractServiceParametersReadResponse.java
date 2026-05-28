
package com.client.lib.ericsson.ws_cil_5.contractserviceparametersread;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractServiceParametersReadResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractServiceParametersReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="profileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="spcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="spcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numParams" type="{http://ericsson.com/services/ws_CIL_5/contractserviceparametersread}numParamsResponse" minOccurs="0"/>
 *         &lt;element name="intServices" type="{http://ericsson.com/services/ws_CIL_5/contractserviceparametersread}intServicesResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractServiceParametersReadResponse", propOrder = {

})
@XmlRootElement(name="contractServiceParametersReadResponse")
public class ContractServiceParametersReadResponse extends WsReponse {

    protected Long coId;
    protected String coIdPub;
    protected Long profileId;
    protected Long sncode;
    protected String sncodePub;
    protected Long spcode;
    protected String spcodePub;
    protected NumParamsResponse numParams;
    protected IntServicesResponse intServices;

    /**
     * Obtient la valeur de la propri�t� coId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoId() {
        return coId;
    }

    /**
     * D�finit la valeur de la propri�t� coId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoId(Long value) {
        this.coId = value;
    }

    /**
     * Obtient la valeur de la propri�t� coIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoIdPub() {
        return coIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� coIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoIdPub(String value) {
        this.coIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� profileId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getProfileId() {
        return profileId;
    }

    /**
     * D�finit la valeur de la propri�t� profileId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setProfileId(Long value) {
        this.profileId = value;
    }

    /**
     * Obtient la valeur de la propri�t� sncode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSncode() {
        return sncode;
    }

    /**
     * D�finit la valeur de la propri�t� sncode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSncode(Long value) {
        this.sncode = value;
    }

    /**
     * Obtient la valeur de la propri�t� sncodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSncodePub() {
        return sncodePub;
    }

    /**
     * D�finit la valeur de la propri�t� sncodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSncodePub(String value) {
        this.sncodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� spcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSpcode() {
        return spcode;
    }

    /**
     * D�finit la valeur de la propri�t� spcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSpcode(Long value) {
        this.spcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� spcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSpcodePub() {
        return spcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� spcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSpcodePub(String value) {
        this.spcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� numParams.
     * 
     * @return
     *     possible object is
     *     {@link NumParamsResponse }
     *     
     */
    public NumParamsResponse getNumParams() {
        return numParams;
    }

    /**
     * D�finit la valeur de la propri�t� numParams.
     * 
     * @param value
     *     allowed object is
     *     {@link NumParamsResponse }
     *     
     */
    public void setNumParams(NumParamsResponse value) {
        this.numParams = value;
    }

    /**
     * Obtient la valeur de la propri�t� intServices.
     * 
     * @return
     *     possible object is
     *     {@link IntServicesResponse }
     *     
     */
    public IntServicesResponse getIntServices() {
        return intServices;
    }

    /**
     * D�finit la valeur de la propri�t� intServices.
     * 
     * @param value
     *     allowed object is
     *     {@link IntServicesResponse }
     *     
     */
    public void setIntServices(IntServicesResponse value) {
        this.intServices = value;
    }

    @Override
    public String toString() {
        return "ContractServiceParametersReadResponse{" +
                "coId=" + coId +
                ", coIdPub='" + coIdPub + '\'' +
                ", profileId=" + profileId +
                ", sncode=" + sncode +
                ", sncodePub='" + sncodePub + '\'' +
                ", spcode=" + spcode +
                ", spcodePub='" + spcodePub + '\'' +
                ", numParams=" + numParams +
                ", intServices=" + intServices +
                '}';
    }
}
