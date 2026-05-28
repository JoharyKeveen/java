
package com.client.lib.ericsson.ws_cil_5.customercreate;
import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.*;



/**
 * <p>Classe Java pour customerCreateResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="customerCreateResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="customerNew" type="{http://lhsgroup.com/lhsws/money}customerNew" minOccurs="0"/>
 *         &lt;element name="paymentArrangementWrite" type="{http://www.w3.org/2001/XMLSchema}parameterArrangementWriteResponse" minOccurs="0"/>
 *         &lt;element name="addresses" type="{http://www.w3.org/2001/XMLSchema}addressesResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "customerCreateResponse", propOrder = {

})
@XmlRootElement(name = "customerCreateResponse")
public class CustomerCreateResponse extends WsReponse {
    protected CustomerNewResponse customerNew;
    protected ParameterArrangementWriteResponse paymentArrangementWrite;
    protected AddressesResponse addresses;

    public CustomerNewResponse getCustomerNew() {
        return customerNew;
    }

    public void setCustomerNew(CustomerNewResponse customerNew) {
        this.customerNew = customerNew;
    }

    public ParameterArrangementWriteResponse getPaymentArrangementWrite() {
        return paymentArrangementWrite;
    }

    public void setPaymentArrangementWrite(ParameterArrangementWriteResponse paymentArrangementWrite) {
        this.paymentArrangementWrite = paymentArrangementWrite;
    }

    public AddressesResponse getAddresses() {
        return addresses;
    }

    public void setAddresses(AddressesResponse addresses) {
        this.addresses = addresses;
    }
}
