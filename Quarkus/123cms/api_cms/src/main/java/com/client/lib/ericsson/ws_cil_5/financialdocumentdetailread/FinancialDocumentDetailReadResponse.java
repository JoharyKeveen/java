
package com.client.lib.ericsson.ws_cil_5.financialdocumentdetailread;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour financialDocumentDetailReadResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="financialDocumentDetailReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="documentId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="documentCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="items" type="{http://ericsson.com/services/ws_CIL_5/financialdocumentdetailread}itemsResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "financialDocumentDetailReadResponse", propOrder = {

})
@XmlRootElement(name = "financialDocumentDetailReadResponse")
public class FinancialDocumentDetailReadResponse extends WsReponse {

    protected Long documentId;
    protected String documentCode;
    protected ItemsResponse items;

    /**
     * Obtient la valeur de la propriété documentId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDocumentId() {
        return documentId;
    }

    /**
     * Définit la valeur de la propriété documentId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDocumentId(Long value) {
        this.documentId = value;
    }

    /**
     * Obtient la valeur de la propriété documentCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumentCode() {
        return documentCode;
    }

    /**
     * Définit la valeur de la propriété documentCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumentCode(String value) {
        this.documentCode = value;
    }

    /**
     * Obtient la valeur de la propriété items.
     * 
     * @return
     *     possible object is
     *     {@link ItemsResponse }
     *     
     */
    public ItemsResponse getItems() {
        return items;
    }

    /**
     * Définit la valeur de la propriété items.
     * 
     * @param value
     *     allowed object is
     *     {@link ItemsResponse }
     *     
     */
    public void setItems(ItemsResponse value) {
        this.items = value;
    }

    @Override
    public String toString() {
        return "FinancialDocumentDetailReadResponse{" +
                "documentId=" + documentId +
                ", documentCode='" + documentCode + '\'' +
                ", items=" + items +
                '}';
    }
}
