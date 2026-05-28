
package com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour directorynumbersListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="directorynumbersListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="dnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="npcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dnCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dnStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="portId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hlcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hmcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="des" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="vpnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="blocks" type="{http://ericsson.com/services/ws_CIL_5/genericdirectorynumbersearch}blocksResponse" minOccurs="0"/>
 *         &lt;element name="rscode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "directorynumbersListpartResponse", propOrder = {

})
@XmlRootElement(name = "directorynumbersListpartResponse")
public class DirectorynumbersListpartResponse {

    protected Long dnId;
    protected String dirnum;
    protected Long npcode;
    protected Long dnCode;
    protected String dnStatus;
    protected Long portId;
    protected Long hlcode;
    protected Long hmcode;
    protected String des;
    protected Long vpnId;
    protected BlocksResponse blocks;
    protected Long rscode;

    /**
     * Obtient la valeur de la propri�t� dnId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDnId() {
        return dnId;
    }

    /**
     * D�finit la valeur de la propri�t� dnId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDnId(Long value) {
        this.dnId = value;
    }

    /**
     * Obtient la valeur de la propri�t� dirnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDirnum() {
        return dirnum;
    }

    /**
     * D�finit la valeur de la propri�t� dirnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirnum(String value) {
        this.dirnum = value;
    }

    /**
     * Obtient la valeur de la propri�t� npcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getNpcode() {
        return npcode;
    }

    /**
     * D�finit la valeur de la propri�t� npcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setNpcode(Long value) {
        this.npcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� dnCode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDnCode() {
        return dnCode;
    }

    /**
     * D�finit la valeur de la propri�t� dnCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDnCode(Long value) {
        this.dnCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� dnStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDnStatus() {
        return dnStatus;
    }

    /**
     * D�finit la valeur de la propri�t� dnStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDnStatus(String value) {
        this.dnStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� portId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPortId() {
        return portId;
    }

    /**
     * D�finit la valeur de la propri�t� portId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPortId(Long value) {
        this.portId = value;
    }

    /**
     * Obtient la valeur de la propri�t� hlcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHlcode() {
        return hlcode;
    }

    /**
     * D�finit la valeur de la propri�t� hlcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHlcode(Long value) {
        this.hlcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� hmcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHmcode() {
        return hmcode;
    }

    /**
     * D�finit la valeur de la propri�t� hmcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHmcode(Long value) {
        this.hmcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� des.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDes() {
        return des;
    }

    /**
     * D�finit la valeur de la propri�t� des.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDes(String value) {
        this.des = value;
    }

    /**
     * Obtient la valeur de la propri�t� vpnId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getVpnId() {
        return vpnId;
    }

    /**
     * D�finit la valeur de la propri�t� vpnId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setVpnId(Long value) {
        this.vpnId = value;
    }

    /**
     * Obtient la valeur de la propri�t� blocks.
     * 
     * @return
     *     possible object is
     *     {@link BlocksResponse }
     *     
     */
    public BlocksResponse getBlocks() {
        return blocks;
    }

    /**
     * D�finit la valeur de la propri�t� blocks.
     * 
     * @param value
     *     allowed object is
     *     {@link BlocksResponse }
     *     
     */
    public void setBlocks(BlocksResponse value) {
        this.blocks = value;
    }

    /**
     * Obtient la valeur de la propri�t� rscode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRscode() {
        return rscode;
    }

    /**
     * D�finit la valeur de la propri�t� rscode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRscode(Long value) {
        this.rscode = value;
    }

}
