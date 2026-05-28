package api.cms.resource.ws;


import api.cms.helper.DateParameter;
import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import com.client.lib.ericsson.ws_cil_5.customernew.Money;
import com.client.lib.ericsson.ws_cmi_3.financialtransactionsearch.FinancialTransactionSearchResponse;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Date;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

public class WsPaymentArrangementWrite {


}
