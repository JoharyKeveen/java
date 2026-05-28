
package com.client.lib.ericsson.ws_cil_5.scheduledjobcreate;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.scheduledjobcreate package.
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _ScheduledJobCreateResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/scheduledjobcreate", "scheduledJobCreateResponse");
    private final static QName _ScheduledJobCreateRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/scheduledjobcreate", "scheduledJobCreateRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.scheduledjobcreate
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ScheduledJobCreateRequest }
     * 
     */
    public ScheduledJobCreateRequest createScheduledJobCreateRequest() {
        return new ScheduledJobCreateRequest();
    }

    /**
     * Create an instance of {@link ScheduledJobCreateResponse }
     * 
     */
    public ScheduledJobCreateResponse createScheduledJobCreateResponse() {
        return new ScheduledJobCreateResponse();
    }

    /**
     * Create an instance of {@link CommandListListpartRequest }
     * 
     */
    public CommandListListpartRequest createCommandListListpartRequest() {
        return new CommandListListpartRequest();
    }

    /**
     * Create an instance of {@link CommandListRequest }
     * 
     */
    public CommandListRequest createCommandListRequest() {
        return new CommandListRequest();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ScheduledJobCreateResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/scheduledjobcreate", name = "scheduledJobCreateResponse")
    public JAXBElement<ScheduledJobCreateResponse> createScheduledJobCreateResponse(ScheduledJobCreateResponse value) {
        return new JAXBElement<ScheduledJobCreateResponse>(_ScheduledJobCreateResponse_QNAME, ScheduledJobCreateResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ScheduledJobCreateRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/scheduledjobcreate", name = "scheduledJobCreateRequest")
    public JAXBElement<ScheduledJobCreateRequest> createScheduledJobCreateRequest(ScheduledJobCreateRequest value) {
        return new JAXBElement<ScheduledJobCreateRequest>(_ScheduledJobCreateRequest_QNAME, ScheduledJobCreateRequest.class, null, value);
    }

}
