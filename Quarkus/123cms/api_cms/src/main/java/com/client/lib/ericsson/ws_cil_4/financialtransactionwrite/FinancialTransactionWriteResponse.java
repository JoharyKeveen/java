
package com.client.lib.ericsson.ws_cil_4.financialtransactionwrite;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour financialTransactionWriteResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="financialTransactionWriteResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="resultList" type="{http://ericsson.com/services/ws_CIL_4/financialtransactionwrite}resultListResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "financialTransactionWriteResponse", propOrder = {

})
@XmlRootElement(name = "financialTransactionWriteResponse")
public class FinancialTransactionWriteResponse extends WsReponse {

    protected ResultListResponse resultList;

    /**
     * Obtient la valeur de la propriété resultList.
     * 
     * @return
     *     possible object is
     *     {@link ResultListResponse }
     *     
     */
    public ResultListResponse getResultList() {
        return resultList;
    }

    /**
     * Définit la valeur de la propriété resultList.
     * 
     * @param value
     *     allowed object is
     *     {@link ResultListResponse }
     *     
     */
    public void setResultList(ResultListResponse value) {
        this.resultList = value;
    }

}
