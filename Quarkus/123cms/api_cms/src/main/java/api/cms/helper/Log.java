package api.cms.helper;


import io.vertx.core.http.HttpServerRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.eclipse.microprofile.config.ConfigProvider;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Log {

    private static final Logger logger = LogManager.getLogger("ApicmsLogger");

    private static final DateFormat DATE_TIME_FORMAT = new SimpleDateFormat("HH:mm:ss.SSS");
    private static final DateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");
    private static final String LOG_FORMAT = "date=%s|origin=%s|ip_source=%s|user=%s|time_s=%s|time_e=%s|action=%s|url=%s|message=%s|result_code=%s|duration=%s";
    private static final String FORMAT_LOG_OFFER = "date=%s|origin=%s|ip_source=%s|%s|offer=%s|user=%s|time_s=%s|time_e=%s|action=%s|url=%s|message=%s|result_code=%s|duration=%s";
    private static final String FORMAT_LOG_MSISDN = "date=%s|origin=%s|ip_source=%s|%s|user=%s|time_s=%s|time_e=%s|action=%s|url=%s|message=%s|result_code=%s|duration=%s";
    private static final String AUTH_NAME = "Basic ";

    private static final String user = ConfigProvider.getConfig().getValue("cms.origin", String.class);

    private Log(){
    }

    public static Logger getLogger(){
        return logger;
    }

    public static void writeLog(HttpServerRequest request, String request_parameters, long start, String message, Integer codeResponse, String action, String ipSource, String origin){
        String param = request.params().toString();
        String url    = String.format(
                "%s|request_parameters=%s|method=%s|ip_action=%s",
                request.absoluteURI(),
                request_parameters,
                request.method().name(),
                request.remoteAddress().toString()
                );

        if(param != null)
            writeLog(param, url, start, message, codeResponse, action, ipSource, origin);
        else if(param != null)
            writeLog(param, url, start, message, codeResponse, action, ipSource, origin);
        else
            writeLog(url, start, message, codeResponse, action, ipSource, origin);
    }

    public static void writeLog(String msisdn, String offer ,String url, long start, String message, Integer codeResponse, String action, String ipSource, String origin){
        final long currentTimeMillis = System.currentTimeMillis();
        Date startDate               = new Date(start);
        Date endDate                 = new Date(currentTimeMillis);
        origin                       = (origin != null) ? origin : "NOT FOUND";
        getLogger().info(
                String.format(
                        FORMAT_LOG_OFFER,
                        DATE_FORMAT.format(endDate),
                        origin,
                        (ipSource == null?"0.0.0.0":ipSource),
                        msisdn,
                        offer,
                        user.trim().toUpperCase(),
                        DATE_TIME_FORMAT.format(startDate).toString(),
                        DATE_TIME_FORMAT.format(endDate).toString(),
                        action.trim().toLowerCase(),
                        url,
                        message,
                        codeResponse,
                        (System.currentTimeMillis() - start)
                )
        );
    }

    public static void writeLog(String msisdn, String url, long start, String message, Integer codeResponse, String action, String ipSource, String origin){
        final long currentTimeMillis = System.currentTimeMillis();
        Date startDate = new Date(start);
        Date endDate   = new Date(currentTimeMillis);
        origin         = (origin != null) ? origin : "NOT FOUND";
        String info    = String.format(
                FORMAT_LOG_MSISDN,
                DATE_FORMAT.format(endDate),
                origin,
                (ipSource == null?"0.0.0.0":ipSource),
                msisdn,
                user.trim().toUpperCase(),
                DATE_TIME_FORMAT.format(startDate).toString(),
                DATE_TIME_FORMAT.format(endDate).toString(),
                action.trim().toLowerCase(),
                url,
                message,
                codeResponse,
                (System.currentTimeMillis() - start));
        getLogger().info(info);
    }


    public static void writeLog(String url, long start, String message, Integer codeResponse, String action, String ipSource, String origin) {
        final long currentTimeMillis = System.currentTimeMillis();
        Date startDate = new Date(start);
        Date endDate = new Date(currentTimeMillis);
        origin = (origin != null) ? origin : "NOT FOUND";
        String info = String.format(
                LOG_FORMAT,
                DATE_FORMAT.format(endDate),
                origin,
                (ipSource == null ? "0.0.0.0" : ipSource),
                user.trim().toUpperCase(),
                DATE_TIME_FORMAT.format(startDate),
                DATE_TIME_FORMAT.format(endDate),
                action.trim().toLowerCase(),
                url,
                message,
                codeResponse,
                (System.currentTimeMillis() - start));
        getLogger().info(info);
    }
}