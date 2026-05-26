package api.cms.adapters.services.clients.lib;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;

public class MsisdnHelper {

    public MsisdnHelper(){}

    public static String msisdnTo32or37XXXXXXX(String msisdn){
        String clean = StringUtils.deleteWhitespace(msisdn);
        if(StringUtils.isBlank(msisdn))
            return null;

        if(clean.startsWith("+") || clean.startsWith("0"))
            clean = clean.substring(1);

        if(!NumberUtils.isDigits(clean)) //
            return  null;

        if(clean.startsWith("261")) //26132..... 32
            clean = clean.substring(3);

        if((clean.startsWith("32") || clean.startsWith("37")) && clean.length() == 9) //32 xx xxx xx
            return  clean;

        return null;
        }

    public static boolean isNumeric(String s) {
        return s != null && s.matches("[-+]?\\d*\\.?\\d+");
    }

    public static String msisdn32To261(String msisdn){
         String from32Or37 = msisdnTo32or37XXXXXXX(msisdn);
         if(StringUtils.isBlank(from32Or37))
             return null;
        return "261" + from32Or37 ;
    }

    public static String msisdnTo032(String msisdn){
        String from32Or37 = msisdnTo32or37XXXXXXX(msisdn);
        if(StringUtils.isBlank(from32Or37))
            return null;

        return "0" + from32Or37;
    }


}
