
package com.client.lib.ericsson.ws_cil_5.financialdocumentread;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour documentProcessingStatusHistoryListpartResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="documentProcessingStatusHistoryListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="statusSeqno" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="documentProcessingStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="statusDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="statusRemark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="statusUsername" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "documentProcessingStatusHistoryListpartResponse", propOrder = {

})
@XmlRootElement(name = "documentProcessingStatusHistoryListpartResponse")
public class DocumentProcessingStatusHistoryListpartResponse {

    protected Long statusSeqno;
    protected String documentProcessingStatus;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar statusDate;
    protected String statusRemark;
    protected String statusUsername;

    /**
     * Obtient la valeur de la propriété statusSeqno.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getStatusSeqno() {
        return statusSeqno;
    }

    /**
     * Définit la valeur de la propriété statusSeqno.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setStatusSeqno(Long value) {
        this.statusSeqno = value;
    }

    /**
     * Obtient la valeur de la propriété documentProcessingStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumentProcessingStatus() {
        return documentProcessingStatus;
    }

    /**
     * Définit la valeur de la propriété documentProcessingStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumentProcessingStatus(String value) {
        this.documentProcessingStatus = value;
    }

    /**
     * Obtient la valeur de la propriété statusDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getStatusDate() {
        return statusDate;
    }

    /**
     * Définit la valeur de la propriété statusDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setStatusDate(XMLGregorianCalendar value) {
        this.statusDate = value;
    }

    /**
     * Obtient la valeur de la propriété statusRemark.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatusRemark() {
        return statusRemark;
    }

    /**
     * Définit la valeur de la propriété statusRemark.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatusRemark(String value) {
        this.statusRemark = value;
    }

    /**
     * Obtient la valeur de la propriété statusUsername.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatusUsername() {
        return statusUsername;
    }

    /**
     * Définit la valeur de la propriété statusUsername.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatusUsername(String value) {
        this.statusUsername = value;
    }

}
