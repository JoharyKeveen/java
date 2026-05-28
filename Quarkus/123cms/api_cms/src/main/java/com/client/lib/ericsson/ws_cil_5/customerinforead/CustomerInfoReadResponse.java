
package com.client.lib.ericsson.ws_cil_5.customerinforead;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour customerInfoReadResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="customerInfoReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="text01" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text02" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text03" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text04" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text05" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text06" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text07" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text08" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text09" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text21" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text22" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text23" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text24" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text25" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text26" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text27" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text28" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text29" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text30" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="check01" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check02" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check03" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check04" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check05" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check06" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check07" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check08" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check09" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check10" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check11" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check12" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check13" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check14" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check15" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check16" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check17" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check18" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check19" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check20" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="combo01" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo02" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo03" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo04" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo05" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo06" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo07" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo08" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo09" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "customerInfoReadResponse", propOrder = {

})
@XmlRootElement(name = "customerInfoReadResponse")
public class CustomerInfoReadResponse extends WsReponse {

    protected String text01;
    protected String text02;
    protected String text03;
    protected String text04;
    protected String text05;
    protected String text06;
    protected String text07;
    protected String text08;
    protected String text09;
    protected String text10;
    protected String text11;
    protected String text12;
    protected String text13;
    protected String text14;
    protected String text15;
    protected String text16;
    protected String text17;
    protected String text18;
    protected String text19;
    protected String text20;
    protected String text21;
    protected String text22;
    protected String text23;
    protected String text24;
    protected String text25;
    protected String text26;
    protected String text27;
    protected String text28;
    protected String text29;
    protected String text30;
    protected Boolean check01;
    protected Boolean check02;
    protected Boolean check03;
    protected Boolean check04;
    protected Boolean check05;
    protected Boolean check06;
    protected Boolean check07;
    protected Boolean check08;
    protected Boolean check09;
    protected Boolean check10;
    protected Boolean check11;
    protected Boolean check12;
    protected Boolean check13;
    protected Boolean check14;
    protected Boolean check15;
    protected Boolean check16;
    protected Boolean check17;
    protected Boolean check18;
    protected Boolean check19;
    protected Boolean check20;
    protected String combo01;
    protected String combo02;
    protected String combo03;
    protected String combo04;
    protected String combo05;
    protected String combo06;
    protected String combo07;
    protected String combo08;
    protected String combo09;
    protected String combo10;
    protected String combo11;
    protected String combo12;
    protected String combo13;
    protected String combo14;
    protected String combo15;
    protected String combo16;
    protected String combo17;
    protected String combo18;
    protected String combo19;
    protected String combo20;
    protected Long csId;
    protected String csIdPub;

    /**
     * Obtient la valeur de la propriété text01.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText01() {
        return text01;
    }

    /**
     * Définit la valeur de la propriété text01.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText01(String value) {
        this.text01 = value;
    }

    /**
     * Obtient la valeur de la propriété text02.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText02() {
        return text02;
    }

    /**
     * Définit la valeur de la propriété text02.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText02(String value) {
        this.text02 = value;
    }

    /**
     * Obtient la valeur de la propriété text03.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText03() {
        return text03;
    }

    /**
     * Définit la valeur de la propriété text03.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText03(String value) {
        this.text03 = value;
    }

    /**
     * Obtient la valeur de la propriété text04.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText04() {
        return text04;
    }

    /**
     * Définit la valeur de la propriété text04.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText04(String value) {
        this.text04 = value;
    }

    /**
     * Obtient la valeur de la propriété text05.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText05() {
        return text05;
    }

    /**
     * Définit la valeur de la propriété text05.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText05(String value) {
        this.text05 = value;
    }

    /**
     * Obtient la valeur de la propriété text06.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText06() {
        return text06;
    }

    /**
     * Définit la valeur de la propriété text06.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText06(String value) {
        this.text06 = value;
    }

    /**
     * Obtient la valeur de la propriété text07.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText07() {
        return text07;
    }

    /**
     * Définit la valeur de la propriété text07.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText07(String value) {
        this.text07 = value;
    }

    /**
     * Obtient la valeur de la propriété text08.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText08() {
        return text08;
    }

    /**
     * Définit la valeur de la propriété text08.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText08(String value) {
        this.text08 = value;
    }

    /**
     * Obtient la valeur de la propriété text09.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText09() {
        return text09;
    }

    /**
     * Définit la valeur de la propriété text09.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText09(String value) {
        this.text09 = value;
    }

    /**
     * Obtient la valeur de la propriété text10.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText10() {
        return text10;
    }

    /**
     * Définit la valeur de la propriété text10.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText10(String value) {
        this.text10 = value;
    }

    /**
     * Obtient la valeur de la propriété text11.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText11() {
        return text11;
    }

    /**
     * Définit la valeur de la propriété text11.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText11(String value) {
        this.text11 = value;
    }

    /**
     * Obtient la valeur de la propriété text12.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText12() {
        return text12;
    }

    /**
     * Définit la valeur de la propriété text12.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText12(String value) {
        this.text12 = value;
    }

    /**
     * Obtient la valeur de la propriété text13.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText13() {
        return text13;
    }

    /**
     * Définit la valeur de la propriété text13.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText13(String value) {
        this.text13 = value;
    }

    /**
     * Obtient la valeur de la propriété text14.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText14() {
        return text14;
    }

    /**
     * Définit la valeur de la propriété text14.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText14(String value) {
        this.text14 = value;
    }

    /**
     * Obtient la valeur de la propriété text15.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText15() {
        return text15;
    }

    /**
     * Définit la valeur de la propriété text15.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText15(String value) {
        this.text15 = value;
    }

    /**
     * Obtient la valeur de la propriété text16.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText16() {
        return text16;
    }

    /**
     * Définit la valeur de la propriété text16.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText16(String value) {
        this.text16 = value;
    }

    /**
     * Obtient la valeur de la propriété text17.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText17() {
        return text17;
    }

    /**
     * Définit la valeur de la propriété text17.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText17(String value) {
        this.text17 = value;
    }

    /**
     * Obtient la valeur de la propriété text18.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText18() {
        return text18;
    }

    /**
     * Définit la valeur de la propriété text18.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText18(String value) {
        this.text18 = value;
    }

    /**
     * Obtient la valeur de la propriété text19.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText19() {
        return text19;
    }

    /**
     * Définit la valeur de la propriété text19.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText19(String value) {
        this.text19 = value;
    }

    /**
     * Obtient la valeur de la propriété text20.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText20() {
        return text20;
    }

    /**
     * Définit la valeur de la propriété text20.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText20(String value) {
        this.text20 = value;
    }

    /**
     * Obtient la valeur de la propriété text21.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText21() {
        return text21;
    }

    /**
     * Définit la valeur de la propriété text21.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText21(String value) {
        this.text21 = value;
    }

    /**
     * Obtient la valeur de la propriété text22.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText22() {
        return text22;
    }

    /**
     * Définit la valeur de la propriété text22.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText22(String value) {
        this.text22 = value;
    }

    /**
     * Obtient la valeur de la propriété text23.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText23() {
        return text23;
    }

    /**
     * Définit la valeur de la propriété text23.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText23(String value) {
        this.text23 = value;
    }

    /**
     * Obtient la valeur de la propriété text24.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText24() {
        return text24;
    }

    /**
     * Définit la valeur de la propriété text24.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText24(String value) {
        this.text24 = value;
    }

    /**
     * Obtient la valeur de la propriété text25.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText25() {
        return text25;
    }

    /**
     * Définit la valeur de la propriété text25.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText25(String value) {
        this.text25 = value;
    }

    /**
     * Obtient la valeur de la propriété text26.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText26() {
        return text26;
    }

    /**
     * Définit la valeur de la propriété text26.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText26(String value) {
        this.text26 = value;
    }

    /**
     * Obtient la valeur de la propriété text27.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText27() {
        return text27;
    }

    /**
     * Définit la valeur de la propriété text27.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText27(String value) {
        this.text27 = value;
    }

    /**
     * Obtient la valeur de la propriété text28.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText28() {
        return text28;
    }

    /**
     * Définit la valeur de la propriété text28.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText28(String value) {
        this.text28 = value;
    }

    /**
     * Obtient la valeur de la propriété text29.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText29() {
        return text29;
    }

    /**
     * Définit la valeur de la propriété text29.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText29(String value) {
        this.text29 = value;
    }

    /**
     * Obtient la valeur de la propriété text30.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText30() {
        return text30;
    }

    /**
     * Définit la valeur de la propriété text30.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText30(String value) {
        this.text30 = value;
    }

    /**
     * Obtient la valeur de la propriété check01.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck01() {
        return check01;
    }

    /**
     * Définit la valeur de la propriété check01.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck01(Boolean value) {
        this.check01 = value;
    }

    /**
     * Obtient la valeur de la propriété check02.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck02() {
        return check02;
    }

    /**
     * Définit la valeur de la propriété check02.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck02(Boolean value) {
        this.check02 = value;
    }

    /**
     * Obtient la valeur de la propriété check03.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck03() {
        return check03;
    }

    /**
     * Définit la valeur de la propriété check03.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck03(Boolean value) {
        this.check03 = value;
    }

    /**
     * Obtient la valeur de la propriété check04.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck04() {
        return check04;
    }

    /**
     * Définit la valeur de la propriété check04.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck04(Boolean value) {
        this.check04 = value;
    }

    /**
     * Obtient la valeur de la propriété check05.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck05() {
        return check05;
    }

    /**
     * Définit la valeur de la propriété check05.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck05(Boolean value) {
        this.check05 = value;
    }

    /**
     * Obtient la valeur de la propriété check06.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck06() {
        return check06;
    }

    /**
     * Définit la valeur de la propriété check06.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck06(Boolean value) {
        this.check06 = value;
    }

    /**
     * Obtient la valeur de la propriété check07.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck07() {
        return check07;
    }

    /**
     * Définit la valeur de la propriété check07.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck07(Boolean value) {
        this.check07 = value;
    }

    /**
     * Obtient la valeur de la propriété check08.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck08() {
        return check08;
    }

    /**
     * Définit la valeur de la propriété check08.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck08(Boolean value) {
        this.check08 = value;
    }

    /**
     * Obtient la valeur de la propriété check09.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck09() {
        return check09;
    }

    /**
     * Définit la valeur de la propriété check09.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck09(Boolean value) {
        this.check09 = value;
    }

    /**
     * Obtient la valeur de la propriété check10.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck10() {
        return check10;
    }

    /**
     * Définit la valeur de la propriété check10.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck10(Boolean value) {
        this.check10 = value;
    }

    /**
     * Obtient la valeur de la propriété check11.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck11() {
        return check11;
    }

    /**
     * Définit la valeur de la propriété check11.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck11(Boolean value) {
        this.check11 = value;
    }

    /**
     * Obtient la valeur de la propriété check12.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck12() {
        return check12;
    }

    /**
     * Définit la valeur de la propriété check12.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck12(Boolean value) {
        this.check12 = value;
    }

    /**
     * Obtient la valeur de la propriété check13.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck13() {
        return check13;
    }

    /**
     * Définit la valeur de la propriété check13.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck13(Boolean value) {
        this.check13 = value;
    }

    /**
     * Obtient la valeur de la propriété check14.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck14() {
        return check14;
    }

    /**
     * Définit la valeur de la propriété check14.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck14(Boolean value) {
        this.check14 = value;
    }

    /**
     * Obtient la valeur de la propriété check15.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck15() {
        return check15;
    }

    /**
     * Définit la valeur de la propriété check15.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck15(Boolean value) {
        this.check15 = value;
    }

    /**
     * Obtient la valeur de la propriété check16.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck16() {
        return check16;
    }

    /**
     * Définit la valeur de la propriété check16.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck16(Boolean value) {
        this.check16 = value;
    }

    /**
     * Obtient la valeur de la propriété check17.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck17() {
        return check17;
    }

    /**
     * Définit la valeur de la propriété check17.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck17(Boolean value) {
        this.check17 = value;
    }

    /**
     * Obtient la valeur de la propriété check18.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck18() {
        return check18;
    }

    /**
     * Définit la valeur de la propriété check18.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck18(Boolean value) {
        this.check18 = value;
    }

    /**
     * Obtient la valeur de la propriété check19.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck19() {
        return check19;
    }

    /**
     * Définit la valeur de la propriété check19.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck19(Boolean value) {
        this.check19 = value;
    }

    /**
     * Obtient la valeur de la propriété check20.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck20() {
        return check20;
    }

    /**
     * Définit la valeur de la propriété check20.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck20(Boolean value) {
        this.check20 = value;
    }

    /**
     * Obtient la valeur de la propriété combo01.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo01() {
        return combo01;
    }

    /**
     * Définit la valeur de la propriété combo01.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo01(String value) {
        this.combo01 = value;
    }

    /**
     * Obtient la valeur de la propriété combo02.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo02() {
        return combo02;
    }

    /**
     * Définit la valeur de la propriété combo02.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo02(String value) {
        this.combo02 = value;
    }

    /**
     * Obtient la valeur de la propriété combo03.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo03() {
        return combo03;
    }

    /**
     * Définit la valeur de la propriété combo03.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo03(String value) {
        this.combo03 = value;
    }

    /**
     * Obtient la valeur de la propriété combo04.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo04() {
        return combo04;
    }

    /**
     * Définit la valeur de la propriété combo04.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo04(String value) {
        this.combo04 = value;
    }

    /**
     * Obtient la valeur de la propriété combo05.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo05() {
        return combo05;
    }

    /**
     * Définit la valeur de la propriété combo05.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo05(String value) {
        this.combo05 = value;
    }

    /**
     * Obtient la valeur de la propriété combo06.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo06() {
        return combo06;
    }

    /**
     * Définit la valeur de la propriété combo06.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo06(String value) {
        this.combo06 = value;
    }

    /**
     * Obtient la valeur de la propriété combo07.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo07() {
        return combo07;
    }

    /**
     * Définit la valeur de la propriété combo07.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo07(String value) {
        this.combo07 = value;
    }

    /**
     * Obtient la valeur de la propriété combo08.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo08() {
        return combo08;
    }

    /**
     * Définit la valeur de la propriété combo08.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo08(String value) {
        this.combo08 = value;
    }

    /**
     * Obtient la valeur de la propriété combo09.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo09() {
        return combo09;
    }

    /**
     * Définit la valeur de la propriété combo09.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo09(String value) {
        this.combo09 = value;
    }

    /**
     * Obtient la valeur de la propriété combo10.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo10() {
        return combo10;
    }

    /**
     * Définit la valeur de la propriété combo10.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo10(String value) {
        this.combo10 = value;
    }

    /**
     * Obtient la valeur de la propriété combo11.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo11() {
        return combo11;
    }

    /**
     * Définit la valeur de la propriété combo11.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo11(String value) {
        this.combo11 = value;
    }

    /**
     * Obtient la valeur de la propriété combo12.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo12() {
        return combo12;
    }

    /**
     * Définit la valeur de la propriété combo12.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo12(String value) {
        this.combo12 = value;
    }

    /**
     * Obtient la valeur de la propriété combo13.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo13() {
        return combo13;
    }

    /**
     * Définit la valeur de la propriété combo13.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo13(String value) {
        this.combo13 = value;
    }

    /**
     * Obtient la valeur de la propriété combo14.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo14() {
        return combo14;
    }

    /**
     * Définit la valeur de la propriété combo14.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo14(String value) {
        this.combo14 = value;
    }

    /**
     * Obtient la valeur de la propriété combo15.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo15() {
        return combo15;
    }

    /**
     * Définit la valeur de la propriété combo15.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo15(String value) {
        this.combo15 = value;
    }

    /**
     * Obtient la valeur de la propriété combo16.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo16() {
        return combo16;
    }

    /**
     * Définit la valeur de la propriété combo16.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo16(String value) {
        this.combo16 = value;
    }

    /**
     * Obtient la valeur de la propriété combo17.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo17() {
        return combo17;
    }

    /**
     * Définit la valeur de la propriété combo17.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo17(String value) {
        this.combo17 = value;
    }

    /**
     * Obtient la valeur de la propriété combo18.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo18() {
        return combo18;
    }

    /**
     * Définit la valeur de la propriété combo18.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo18(String value) {
        this.combo18 = value;
    }

    /**
     * Obtient la valeur de la propriété combo19.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo19() {
        return combo19;
    }

    /**
     * Définit la valeur de la propriété combo19.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo19(String value) {
        this.combo19 = value;
    }

    /**
     * Obtient la valeur de la propriété combo20.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo20() {
        return combo20;
    }

    /**
     * Définit la valeur de la propriété combo20.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo20(String value) {
        this.combo20 = value;
    }

    /**
     * Obtient la valeur de la propriété csId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsId() {
        return csId;
    }

    /**
     * Définit la valeur de la propriété csId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsId(Long value) {
        this.csId = value;
    }

    /**
     * Obtient la valeur de la propriété csIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsIdPub() {
        return csIdPub;
    }

    /**
     * Définit la valeur de la propriété csIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsIdPub(String value) {
        this.csIdPub = value;
    }

    @Override
    public String toString() {
        return "CustomerInfoReadResponse{" +
                "text01='" + text01 + '\'' +
                ", text02='" + text02 + '\'' +
                ", text03='" + text03 + '\'' +
                ", text04='" + text04 + '\'' +
                ", text05='" + text05 + '\'' +
                ", text06='" + text06 + '\'' +
                ", text07='" + text07 + '\'' +
                ", text08='" + text08 + '\'' +
                ", text09='" + text09 + '\'' +
                ", text10='" + text10 + '\'' +
                ", text11='" + text11 + '\'' +
                ", text12='" + text12 + '\'' +
                ", text13='" + text13 + '\'' +
                ", text14='" + text14 + '\'' +
                ", text15='" + text15 + '\'' +
                ", text16='" + text16 + '\'' +
                ", text17='" + text17 + '\'' +
                ", text18='" + text18 + '\'' +
                ", text19='" + text19 + '\'' +
                ", text20='" + text20 + '\'' +
                ", text21='" + text21 + '\'' +
                ", text22='" + text22 + '\'' +
                ", text23='" + text23 + '\'' +
                ", text24='" + text24 + '\'' +
                ", text25='" + text25 + '\'' +
                ", text26='" + text26 + '\'' +
                ", text27='" + text27 + '\'' +
                ", text28='" + text28 + '\'' +
                ", text29='" + text29 + '\'' +
                ", text30='" + text30 + '\'' +
                ", check01=" + check01 +
                ", check02=" + check02 +
                ", check03=" + check03 +
                ", check04=" + check04 +
                ", check05=" + check05 +
                ", check06=" + check06 +
                ", check07=" + check07 +
                ", check08=" + check08 +
                ", check09=" + check09 +
                ", check10=" + check10 +
                ", check11=" + check11 +
                ", check12=" + check12 +
                ", check13=" + check13 +
                ", check14=" + check14 +
                ", check15=" + check15 +
                ", check16=" + check16 +
                ", check17=" + check17 +
                ", check18=" + check18 +
                ", check19=" + check19 +
                ", check20=" + check20 +
                ", combo01='" + combo01 + '\'' +
                ", combo02='" + combo02 + '\'' +
                ", combo03='" + combo03 + '\'' +
                ", combo04='" + combo04 + '\'' +
                ", combo05='" + combo05 + '\'' +
                ", combo06='" + combo06 + '\'' +
                ", combo07='" + combo07 + '\'' +
                ", combo08='" + combo08 + '\'' +
                ", combo09='" + combo09 + '\'' +
                ", combo10='" + combo10 + '\'' +
                ", combo11='" + combo11 + '\'' +
                ", combo12='" + combo12 + '\'' +
                ", combo13='" + combo13 + '\'' +
                ", combo14='" + combo14 + '\'' +
                ", combo15='" + combo15 + '\'' +
                ", combo16='" + combo16 + '\'' +
                ", combo17='" + combo17 + '\'' +
                ", combo18='" + combo18 + '\'' +
                ", combo19='" + combo19 + '\'' +
                ", combo20='" + combo20 + '\'' +
                ", csId=" + csId +
                ", csIdPub='" + csIdPub + '\'' +
                '}';
    }
}
