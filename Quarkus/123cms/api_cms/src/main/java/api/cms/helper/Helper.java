package api.cms.helper;

import api.cms.models.ApiError;
import io.smallrye.mutiny.Uni;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.WebClientOptions;
import io.vertx.mutiny.ext.web.codec.BodyCodec;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.CharacterIterator;
import java.text.Normalizer;
import java.text.StringCharacterIterator;
import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Helper {



        private static final Pattern MSISDN_PATTERN                             = Pattern.compile("^.*?([0-9]{9,12}?)$");
        private static final Pattern SECRET_CODE_NUMBER_PATTERN                 = Pattern.compile("^.*?([0-9]{4}?)$");
        private static final Pattern REFILL_ID_PATTERN                          = Pattern.compile("^([A-Za-z0-9]{1,20})$");
        private static final Pattern VOUCHER_SCRATCH_CARD_SERIAL_NUMBER_PATTERN = Pattern.compile("^.*?([0-9]{14}?)$");
        private static final Pattern ANY_DIGITS_PATTERN                         = Pattern.compile("^.*?([0-9]+?)$");
        public static final String APPLICATION_JSON_HEADER                      = "application/json";
        public static final String APPLICATION_JSON_WITH_UTF_8_HEADER           = "application/json; charset=utf-8";
        public static final String CONTENT_TYPE_HEADER                          = "content-type";
        public static final String ORIGIN_HOSTNAME_HEADER                       = "originhostname";
        public static final String ACCEPT_HEADER                                = "Accept";
        public static final String APICMS_ORIGIN_HEADER                            = "APICMS";
        public static final String KO_MESSAGE_TEXT                              = "KO";
        public static final String ORIGIN_HEADER                                = "Origin";
        public static final String USERNAME_TEXT                                = "username";
        public static final String PASSWORD_TEXT                                = "password";
        public static final String GRANT_TYPE_TEXT                              = "grant_type";
        public static final String ACCESS_TOKEN_TEXT                            = "access_token";
        public static final String BONUS_TEXT                                   = "bonus";
        public static final String OFFER_TEXT                                   = "offer";
        public static final String ERROR_TEXT                                   = "error";
        public static final String INFO_TEXT                                    = "info";
        public static final String WARN_TEXT                                    = "warn";
        public static final String REFILL_OM_TEXT                               = "refillom";
        private static final String HMAC_SHA1_ALGORITHM                         = "HmacSHA1";
        public static final String START_TEXT                                   = "start";
        public static final String MSISDN_TEXT                                  = "msisdn";
        public static final String ICCID_TEXT                                   = "iccid";
        public static final String URL_TEXT                                     = "url";
        public static final String MESSAGE_TEXT                                 = "message";
        public static final String RESPONSE_CODE_TEXT                           = "responseCode";
        public static final String METHOD_NAME_TEXT                             = "methodName";
        public static final String IP_SOURCE_TEXT                               = "ipSource";
        public static final String ORIGIN_TEXT                                  = "origin";
        public static final String DEFAULT_IP_ADDRESS                           = "0.0.0.0";
        public static final String DEBUG_TEXT                                   = "debug";
        public static final String DEFAULT_CHANNEl_NAME                         = "APICMS";
        public static final String CUSTOM_LOG_CONTENT_URL                       = "%s|requestParameters=%s|method=%s|ip_action=%s";


        public String convertValueLabel(long value, String unit){
                if (unit.equals("MGA")) return String.format("%,.2f MGA", (double)value);
                else if (unit.equals("SMS")) return value + " SMS";
                else if (unit.equals("O")) return Helper.humanReadableByteCountSI(value);
                else if (unit.equals("S")) return Helper.setSecondToTimeFormatted(value);
                else return value + " unspecified unit";
        }


        public static String setMsisdnTo26132XXXXXXX(String msisdn) {
                if (msisdn.length() > 12 || msisdn.isEmpty()) return null;
                else {
                        msisdn = getOrangeMsisdn(msisdn);
                        if (msisdn == null) return null;
                        else if (msisdn.startsWith("32")) msisdn = "261" + msisdn;
                        else if (msisdn.startsWith("032")) msisdn = "261" + msisdn.substring(1);

                        return msisdn;
                }
        }

        public static String setMsisdnTo032XXXXXXX(String msisdn) {
                if (msisdn != null || !msisdn.isEmpty()) {
                        msisdn = getOrangeMsisdn(msisdn);
                        if (msisdn == null) return null;
                        else if (msisdn.startsWith("26132")) msisdn = "0" + msisdn.substring(3);
                        else if (msisdn.startsWith("32")) msisdn = "0" + msisdn;

                        return msisdn;
                }

                return null;
        }

        private static boolean isOrangeMadagascarMsisdnValid(String msisdn) {
                return (msisdn.startsWith("26132") && msisdn.length() == 12) ||
                        (msisdn.startsWith("032") && msisdn.length() == 10) ||
                        (msisdn.startsWith("32") && msisdn.length() == 9);
        }

        private static String getOrangeMsisdn(String msisdn){
                msisdn = msisdnValid(msisdn);
                if (msisdn != null && isOrangeMadagascarMsisdnValid(msisdn))
                        return msisdn;

                return null;
        }


        public static String normalize(String value){
                if(value != null && !value.isEmpty()){
                        value = Normalizer.normalize(value, Normalizer.Form.NFD);
                        value = value.replaceAll("[^\\p{ASCII}]", "");
                        return value.toUpperCase();
                }
                return value;
        }

        public static <T> Collector<T, ?, T> transformToSingleton() {
                return Collectors.collectingAndThen(
                        Collectors.toList(),
                        list -> {
                                if (list.size() != 1) {
                                        throw new IllegalStateException();
                                }
                                return list.get(0);
                        }
                );
        }

        public static Predicate<? super Object> isEqual(Integer value) {
                return jsonObject -> new JsonObject(jsonObject.toString()).getInteger("id").equals(value);
        }

        public static Predicate<? super Object> isEqual(String key, Integer value) {
                return jsonObject -> new JsonObject(jsonObject.toString()).getInteger(key).equals(value);
        }

        public static Predicate<? super List<Object>> anyMatchObjectID(ToLongFunction<Object> predicate, long value) {
                return objects -> objects.stream().mapToLong(predicate).anyMatch(object -> object == value);
        }

        public static Predicate<? super Object> isEqual(String key, Long value) {
                return jsonObject -> new JsonObject(jsonObject.toString()).getLong(key).equals(value);
        }

        public static Predicate<? super Object> isEqual(String key, Boolean value) {
                return jsonObject -> new JsonObject(jsonObject.toString()).getBoolean(key).equals(value);
        }

        public static Predicate<? super Object> isEqual(String key, Object value) {
                return jsonObject -> new JsonObject(jsonObject.toString()).getJsonObject(key).equals(value);
        }

        public static Predicate<? super Object> containsRatingType(String key, String value) {
                return jsonObject -> new JsonObject(jsonObject.toString()).getJsonArray(key).contains(value);
        }

        public static Predicate<? super Object> isEqual(String key, String value) {
                return jsonObject -> new JsonObject(jsonObject.toString()).getString(key).equals(value);
        }

        public static Predicate<? super Object> containsKey(String key) {
                return jsonObject -> new JsonObject(jsonObject.toString()).containsKey(key);
        }

        public static String setLanguageIdValue(String language){
                String languageId = null;

                switch (language) {
                        case "fr":
                                languageId = "1";
                                break;
                        case "mg":
                                languageId = "2";
                                break;
                        case "en":
                                languageId = "3";
                                break;
                }

                return languageId;
        }

        public static String voucherScratchCardSerialNumberValid(String voucherSerialNumber){
                Matcher matcher = VOUCHER_SCRATCH_CARD_SERIAL_NUMBER_PATTERN.matcher(voucherSerialNumber);
                if (matcher.find()) return matcher.group(1);
                return null;
        }

        public static String secretCodeValid(String secretCode) {
                Matcher matcher = SECRET_CODE_NUMBER_PATTERN.matcher(secretCode);
                if (matcher.find()) return matcher.group(1);
                return null;
        }

        public static String getAnyDigitsOf(String anyDigits){
                Matcher matcher = ANY_DIGITS_PATTERN.matcher(anyDigits);
                if (matcher.find()) return matcher.group(1);
                return null;
        }

        public static String msisdnValid(String msisdn){
                Matcher matcher = MSISDN_PATTERN.matcher(msisdn);
                if (matcher.find()) return matcher.group(1);
                return null;
        }

        public static String refillIdValid(String refillId) {
                Matcher matcher = REFILL_ID_PATTERN.matcher(refillId);
                if (matcher.find()) return matcher.group(1);
                return null;
        }

        public static boolean isDigit(String value) {
                return value != null && ANY_DIGITS_PATTERN.matcher(value).find();
        }

        public static JsonArray sortJsonArrayByObjectID(JsonArray unsortedJson, final String keyID, String sortOrder){
                JsonArray sortedJsonArray   = new JsonArray();
                List<JsonObject> jsonValues = new ArrayList<>();

                for (int i = 0; i < unsortedJson.size(); i++) {
                        jsonValues.add(unsortedJson.getJsonObject(i));
                }

                Collections.sort( jsonValues, new Comparator<JsonObject>() {
                        private final String KEY_NAME = keyID;

                        @Override
                        public int compare(JsonObject object1, JsonObject object2) {
                                Integer objectID1 = object1.getInteger(KEY_NAME);
                                Integer objectID2 = object2.getInteger(KEY_NAME);

                                if (sortOrder.equals("asc"))
                                        return objectID1.compareTo(objectID2);
                                else
                                        return -objectID1.compareTo(objectID2);
                        }
                });

                for (int i = 0; i < unsortedJson.size(); i++) {
                        sortedJsonArray.add(jsonValues.get(i));
                }

                return sortedJsonArray;
        }

        public static JsonObject setResponseAsJsonObject(int code, int statusCode, String message, String reason){
                return new JsonObject()
                        .put("code", code)
                        .put("statusCode", statusCode)
                        .put(Helper.MESSAGE_TEXT, message)
                        .put("reason", reason);
        }

        public static String encryptInfo(String infoToEncrypt) {
                try {
                        MessageDigest crypt = MessageDigest.getInstance("SHA-1");
                        crypt.reset();
                        crypt.update(infoToEncrypt.getBytes(StandardCharsets.UTF_8));
                        return new BigInteger(1, crypt.digest()).toString(16);
                }
                catch (Exception ex){ return infoToEncrypt; }
        }

        public static String setHmacSha1Algorithm(String key, String value) {
                try {
                        Mac mac = Mac.getInstance(HMAC_SHA1_ALGORITHM);
                        mac.init(new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), HMAC_SHA1_ALGORITHM));
                        byte[] rawHmac = mac.doFinal(value.getBytes(StandardCharsets.UTF_8));

                        byte[] hexArray = {
                                (byte)'0', (byte)'1', (byte)'2', (byte)'3',
                                (byte)'4', (byte)'5', (byte)'6', (byte)'7',
                                (byte)'8', (byte)'9', (byte)'a', (byte)'b',
                                (byte)'c', (byte)'d', (byte)'e', (byte)'f'
                        };
                        byte[] hexChars = new byte[rawHmac.length * 2];
                        for ( int j = 0; j < rawHmac.length; j++ ) {
                                int v = rawHmac[j] & 0xFF;
                                hexChars[j * 2] = hexArray[v >>> 4];
                                hexChars[j * 2 + 1] = hexArray[v & 0x0F];
                        }
                        return new String(hexChars);
                }
                catch (Exception ex) {
                        throw new RuntimeException(ex);
                }
        }


        public static Uni<String> getBodyAsStringUni(final String url) {
                WebClientOptions options                        = new WebClientOptions().setTrustAll(true);
                io.vertx.mutiny.ext.web.client.WebClient client = io.vertx.mutiny.ext.web.client.WebClient.create(io.vertx.mutiny.core.Vertx.vertx(), options);
                return client.getAbs(url)
                        .as(BodyCodec.jsonObject())
                        .send()
                        .onItemOrFailure().transform((jsonObjectHttpResponse, throwable) -> {
                                if (jsonObjectHttpResponse.statusCode() == 200) {
                                        try{
                                                client.close();
                                                return jsonObjectHttpResponse.body().toString();
                                        }
                                        catch (Exception exception){ return ""; }
                                }
                                else{
                                        client.close();
                                        return getBodyAsStringUni(url).toString();
                                }
                        });
        }




        public static JsonObject getBodyAsJsonObject(final String url) {
                try {
                        return new JsonObject(getBodyAsStringUni(url).subscribeAsCompletionStage().get());
                }
                catch (InterruptedException | ExecutionException exception){
                        Thread.currentThread().interrupt();
                        return new JsonObject();
                }
        }


        public static ApiError setInternalServerError(){
                ApiError error = new ApiError();
                error.setCode(500);
                error.setMessage("Internal Error");
                error.setReason("500 Internal Error");

                return error;
        }


        private static String humanReadableByteCountSI(long bytes) {
                if (-1024 < bytes && bytes < 1024) return bytes + " Octet(s)";
                CharacterIterator ci = new StringCharacterIterator("kMGTPE");
                while (bytes <= -999_950 || bytes >= 999_950) {
                        bytes /= 1024;
                        ci.next();
                }
                return String.format("%.1f %co", bytes / 1024.0, ci.current());
        }

        private static String setSecondToTimeFormatted(long secondsValues) {
                long seconds = secondsValues % 60;
                long minutes = secondsValues / 60;
                if (minutes >= 60) {
                        long hours = minutes / 60;
                        minutes %= 60;
                        if( hours >= 24) {
                                long days = hours / 24;
                                return String.format("%d days %02d h %02d mn %02d secs", days, hours%24, minutes, seconds);
                        }
                        return String.format("%02d h %02d mn %02d secs", hours, minutes, seconds);
                }
                else if (minutes == 0 && seconds >= 0 && seconds < 59 ) return String.format("%02d second(s)", seconds);
                else if (minutes >= 1 && seconds == 0) return String.format("%02d mn", minutes);
                return String.format("%02d mn %02d secs", minutes, seconds);
        }


        public final static String soapMessageToString(SOAPMessage soapMessage){
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                        soapMessage.writeTo(byteArrayOutputStream);
                } catch (SOAPException e) {
                        e.printStackTrace();
                } catch (IOException e) {
                        e.printStackTrace();
                }
                String data = new String(byteArrayOutputStream.toByteArray());
                return data;
        }


}
