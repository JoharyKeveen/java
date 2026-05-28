package api.cms.helper;

import api.cms.models.ApiError;
import io.vertx.core.http.HttpServerRequest;

public class ExceptionHandlerResponse {

  protected ExceptionHandlerResponse() {
    throw new IllegalStateException("ExceptionHandlerResponse Exception Error");
  }

  public static void handleExceptionApiResponse (HttpServerRequest request, long start, ApiError error, String action){
    String message = error.getMessage()+"| Reason: "+error.getReason();
    Log.writeLog(
            request,
            null,
            start,
            message,
            error.getCode(),
            action,
            request.host(),
            request.headers().get("ORIGIN")
    );

  }

}
