package api.cms.helper;

import org.apache.commons.lang3.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateParameter {
    static final String[] patterns = new String[]{
            "yyyy-MM-dd'T'HH:mm:ss.XXX",
            "yyyy-MM-dd'T'HH:mm:ss.S",
            "yyyy-MM-dd'T'HH:mm:ss"
    };

    public static Date parse(String dateString) throws ParseException {
        if(StringUtils.isBlank(dateString))
            return null;
        for(String pattern : patterns){
            try{
                return  new SimpleDateFormat(pattern).parse(dateString);
            }catch (ParseException e){

            }
        }
        throw  new ParseException("Unable to parse date string '"+ dateString +"'", 0);
    }

}
