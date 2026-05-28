package com.client.lib.ericsson.ws_cil_5.contractcreate;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;




/**
 * <p>Classe Java pour contractServicesAdd complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="contractServicesAdd">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="services" type="{http://www.w3.org/2001/XMLSchema}servicesRequest" minOccurs="0"/>
 *         &lt;element name="instanceId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="instanceIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="requestIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="effectiveDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractServicesAdd",  propOrder = {

})
public class ContractServicesAdd {

        protected ServicesRequest services;
        protected Long instanceId;
        protected String instanceIdPub;
        protected String requestIdPub;
        @XmlSchemaType(name = "dateTime")
        protected XMLGregorianCalendar effectiveDate;
        protected Long coId;
        protected String coIdPub;

        /**
         * Obtient la valeur de la propri�t� services.
         *
         * @return
         *     possible object is
         *     {@link ServicesRequest }
         *
         */
        public ServicesRequest getServices() {
            return services;
        }

        /**
         * D�finit la valeur de la propri�t� services.
         *
         * @param value
         *     allowed object is
         *     {@link ServicesRequest }
         *
         */
        public void setServices(ServicesRequest value) {
            this.services = value;
        }

        /**
         * Obtient la valeur de la propri�t� instanceId.
         *
         * @return
         *     possible object is
         *     {@link Long }
         *
         */
        public Long getInstanceId() {
            return instanceId;
        }

        /**
         * D�finit la valeur de la propri�t� instanceId.
         *
         * @param value
         *     allowed object is
         *     {@link Long }
         *
         */
        public void setInstanceId(Long value) {
            this.instanceId = value;
        }

        /**
         * Obtient la valeur de la propri�t� instanceIdPub.
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getInstanceIdPub() {
            return instanceIdPub;
        }

        /**
         * D�finit la valeur de la propri�t� instanceIdPub.
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setInstanceIdPub(String value) {
            this.instanceIdPub = value;
        }

        /**
         * Obtient la valeur de la propri�t� requestIdPub.
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getRequestIdPub() {
            return requestIdPub;
        }

        /**
         * D�finit la valeur de la propri�t� requestIdPub.
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setRequestIdPub(String value) {
            this.requestIdPub = value;
        }

        /**
         * Obtient la valeur de la propri�t� effectiveDate.
         *
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *
         */
        public XMLGregorianCalendar getEffectiveDate() {
            return effectiveDate;
        }

        /**
         * D�finit la valeur de la propri�t� effectiveDate.
         *
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *
         */
        public void setEffectiveDate(XMLGregorianCalendar value) {
            this.effectiveDate = value;
        }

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

}
