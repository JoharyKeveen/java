package api.cms.config;

//import io.vertx.core.http.HttpServerRequest;
//import org.jboss.logging.Logger;
//
//import javax.ws.rs.NotFoundException;
//import javax.ws.rs.container.ContainerRequestContext;
//import javax.ws.rs.container.ContainerRequestFilter;
//import javax.ws.rs.core.Context;
//import javax.ws.rs.core.UriInfo;
//import javax.ws.rs.ext.Provider;
//
//@Provider
//public class LoggingFilter implements ContainerRequestFilter  {
//
//    private  static  final  Logger LOGGER =Logger.getLogger(LoggingFilter.class);
//
//    @Context
//    UriInfo info;
//
//    @Context
//    HttpServerRequest request;
//
//
//    @Override
//    public void filter(ContainerRequestContext context) throws NotFoundException {
//
//        final String method = context.getMethod();
//        final String path = info.getPath();
//        final String address = request.remoteAddress().toString();
//        final int result_code = request.response().getStatusCode();
//
//        LOGGER.infof("Request %s %s from IP %s result_code = %d", method, path, address,result_code);
//    }
//}