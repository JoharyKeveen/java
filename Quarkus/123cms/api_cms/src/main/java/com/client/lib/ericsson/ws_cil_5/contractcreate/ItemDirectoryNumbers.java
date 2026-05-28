package com.client.lib.ericsson.ws_cil_5.contractcreate;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;




/**
 * <p>Classe Java pour directoryNumber complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="directoryNumber">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="dnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="mainDirnum" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="dirnumOnBill" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "itemdirectoryNumber", propOrder = {

})
@XmlRootElement(name = "itemdirectoryNumber")
public class ItemDirectoryNumbers {
    protected Long dnId;
    protected Boolean mainDirnum;
    protected Boolean dirnumOnBill;

    public Long getDnId() {
        return dnId;
    }

    public void setDnId(Long dnId) {
        this.dnId = dnId;
    }

    public Boolean getMainDirnum() {
        return mainDirnum;
    }

    public void setMainDirnum(Boolean mainDirnum) {
        this.mainDirnum = mainDirnum;
    }

    public Boolean getDirnumOnBill() {
        return dirnumOnBill;
    }

    public void setDirnumOnBill(Boolean dirnumOnBill) {
        this.dirnumOnBill = dirnumOnBill;
    }


}