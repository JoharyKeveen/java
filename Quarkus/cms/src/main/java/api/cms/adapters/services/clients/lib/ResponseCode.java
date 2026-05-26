package api.cms.adapters.services.clients.lib;

public enum ResponseCode {
    OK(0,"Successful"),
    INIT(1,"Processing, action not finished"),
    ERROR_INPUT(2,"Input error"),
    EXCEPTION(3,"Processing error"),
    EXCEPTION_DB(4,"Exception Database error"),
    ORIGIN_NOT_FOUND(5,"Origin from Header not found"),
    DATE_NOT_FOUND(5,"Date from Header not found"),
    ERROR_INPUT_MSISDN(6,"Input error msisdn"),
    FAULT_SOAP(7,"Fault response WSDL"),
    PENDING(8,"Pending"),
    EXIST(9,"Already exists"),
    EXCEPTION_HTTP(10,"Processing error HTTP"),
    NO_KYC(11,"No KyC"),
    EXCEPTION_AIR(12,"Processing error AIR"),
    EXCEPTION_CMS(13,"Processing error CMS"),
    EXCEPTION_FTP(14,"Processing error FTP/SFTP"),
    NOT_FOUND(15,"Not Found");

    private Integer code;
    private String desc;

    ResponseCode(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        if(desc != null) this.desc = desc;
    }

    public void setInfoAir(Integer code){
        this.code = code;
        this.desc = getInfoAir(code);
    }
    private  String getInfoAir(Integer code){
        String responseCode = String.format("%s",code);
        String readableValue = null;
        switch (responseCode)
        {
            case "0":
                readableValue = "Successful";
                break;
            case "1":
                readableValue = "Ok but supervision period exceeded";
                break;
            case "2":
                readableValue = "Ok but service fee period exceeded";
                break;
            case "100":
                readableValue = "Other Error";
                break;
            case "-120":
                readableValue = "Other Error";
                break;
            case "102":
                readableValue = "Subscriber not found";
                break;
            case "103":
                readableValue = "Account barred from refill";
                break;
            case "104":
                readableValue = "Temporary blocked";
                break;
            case "105":
                readableValue = "Dedicated account not allowed";
                break;
            case "106":
                readableValue = "Dedicated account negative";
                break;
            case "107":
                readableValue = "Voucher status used by same";
                break;
            case "108":
                readableValue = "Voucher status used by different";
                break;
            case "109":
                readableValue = "Voucher status unavailable";
                break;
            case "110":
                readableValue = "Voucher status expired";
                break;
            case "111":
                readableValue = "Voucher status stolen or missing";
                break;
            case "112":
                readableValue = "Voucher status damaged";
                break;
            case "113":
                readableValue = "Voucher status pending";
                break;
            case "114":
                readableValue = "Operation non permise. Vous avez effectue plus de 3 achats de ce forfait dans les 24 heures. Orange vous remercie.";
                break;
            case "115":
                readableValue = "Credit insuffisant. Achat non effectue.";//"Achat non autorisé.";
                break;
            case "117":
                readableValue = "Service class change not allowed";
                break;
            case "119":
                readableValue = "Invalid voucher activation code";
                break;
            case "120":
                readableValue = "Invalid refill profile";
                break;
            case "121":
                readableValue = "Supervision period too long";
                break;
            case "122":
                readableValue = "Service fee period too long";
                break;
            case "123":
                readableValue = "Votre forfait internet est encore valide.";
                break;
            case "124":
                readableValue = "Crédit insuffisant pour l'achat.";
                break;
            case "126":
                readableValue = "Votre forfait internet est encore valide.";
                break;
            case "127":
                readableValue = "Accumulator not available";
                break;
            case "128":
                readableValue = "Invalid PIN code";
                break;
            case "129":
                readableValue = "Faf number does not exist";
                break;
            case "130":
                readableValue = "Faf number not allowed, (see notAllowedReason for further information)";
                break;
            case "133":
                readableValue = "Service class list empty";
                break;
            case "134":
                readableValue = "Accumulator overflow";
                break;
            case "135":
                readableValue = "Accumulator underflow";
                break;
            case "136":
                readableValue = "Date adjustment error";
                break;
            case "137":
                readableValue = "Get balance and date not allowed";
                break;
            case "138":
                readableValue = "No PIN code registered";
                break;
            case "139":
                readableValue = "Dedicated account not defined";
                break;
            case "140":
                readableValue = "Invalid old Service Class";
                break;
            case "141":
                readableValue = "Invalid language";
                break;
            case "142":
                readableValue = "Subscriber already installed";
                break;
            case "143":
                readableValue = "Invalid master subscriber";
                break;
            case "144":
                readableValue = "Subscriber already activated";
                break;
            case "145":
                readableValue = "Already linked subordinate";
                break;
            case "146":
                readableValue = "Already linked as master";
                break;
            case "147":
                readableValue = "Invalid old community list";
                break;
            case "148":
                readableValue = "Invalid new community list";
                break;
            case "149":
                readableValue = "Invalid promotion plan end date";
                break;
            case "150":
                readableValue = "Invalid promotion plan. The promotion plan allocation was invalid.";
                break;
            case "151":
                readableValue = "Promotion plan not found";
                break;
            case "152":
                readableValue = "Deblocking of expired account";
                break;
            case "153":
                readableValue = "Dedicated account max credit limit exceeded";
                break;
            case "154":
                readableValue = "Invalid old SC date";
                break;
            case "155":
                readableValue = "Invalid new service class";
                break;
            case "156":
                readableValue = "Delete subscriber failed due to for example references to consumers exist at the provider.";
                break;
            case "157":
                readableValue = "Invalid account home region";
                break;
            case "158":
                readableValue = "Not used";
                break;
            case "159":
                readableValue = "Charged FaF not active for service class";
                break;
            case "160":
                readableValue = "Vous ne pouvez pas effectuer cet achat. Votre forfait internet est encore valide.";
                break;
            case "161":
                readableValue = "Failed to get location information";
                break;
            case "163":
                readableValue = "Invalid dedicated account period";
                break;
            case "164":
                readableValue = "Invalid dedicated account start date";
                break;
            case "165":
                readableValue = "Offer not found";
                break;
            case "166":
                readableValue = "Not used";
                break;
            case "167":
                readableValue = "Invalid unit type";
                break;
            case "168":
                readableValue = "Not used";
                break;
            case "176":
                readableValue = "Refill denied, First IVR call not made";
                break;
            case "177":
                readableValue = "Refill denied, Account not active";
                break;
            case "178":
                readableValue = "Refill denied, Service fee period expired";
                break;
            case "179":
                readableValue = "Refill denied, Supervision period expired";
                break;
            case "190":
                readableValue = "The PAM service id provided in the request already exist";
                break;
            case "191":
                readableValue = "The PAM service id provided in the request was out of range, or did not exist";
                break;
            case "192":
                readableValue = "The old PAM class id provided in the request was incorrect or did not match the existing PAM class id for the account";
                break;
            case "193":
                readableValue = "The PAM class id or new PAM class id provided in the request was incorrect";
                break;
            case "194":
                readableValue = "The old schedule id provided in the request was incorrect or did not match the existing schedule id for the account";
                break;
            case "195":
                readableValue = "The schedule id or new schedule id provided in the request was incorrect";
                break;
            case "196":
                readableValue = "Invalid deferred to date";
                break;
            case "197":
                readableValue = "Periodic account management evaluation failed";
                break;
            case "198":
                readableValue = "Too many PAM services given in the sequence or the number of services on the account would be exceeded";
                break;
            case "199":
                readableValue = "The PAM period, provided or calculated, could not be found in the schedule";
                break;
            case "200":
                readableValue = "The PAM class id or new PAM class id provided in the request does not exist";
                break;
            case "201":
                readableValue = "The schedule id or new schedule id provided in the request did not exist or no valid period found";
                break;
            case "202":
                readableValue = "Invalid PAM indicator";
                break;
            case "203":
                readableValue = "Subscriber installed but marked for deletion";
                break;
            case "204":
                readableValue = "Inconsistency between given current value and Account Database state";
                break;
            case "205":
                readableValue = "Max number of FaF indicators exceeded";
                break;
            case "206":
                readableValue = "FaF indicator already exists";
                break;
            case "207":
                readableValue = "Invalid accumulator end date";
                break;
            case "208":
                readableValue = "Invalid accumulator service class";
                break;
            case "209":
                readableValue = "Invalid dedicated account expiry date";
                break;
            case "210":
                readableValue = "Invalid dedicated account service class";
                break;
            case "211":
                readableValue = "Delete dedicated account failed";
                break;
            case "212":
                readableValue = "Crop of composite dedicated account not allowed";
                break;
            case "213":
                readableValue = "Sub dedicated account not defined";
                break;
            case "214":
                readableValue = "One or several of the provided offers are not defined or there is a mismatch between provided offer type and the offer type definition. Also used in case the offer type is not supported for the requested update.";
                break;
            case "215":
                readableValue = "Too many offers of the type Multi User Identification given in the sequence or the Multi User Identification offer is already activated for the subscriber.";
                break;
            case "216":
                readableValue = "Usage threshold not found in definition";
                break;
            case "217":
                readableValue = "Usage counter not found in definition";
                break;
            case "218":
                readableValue = "The usage threshold does not exist on the account";
                break;
            case "219":
                readableValue = "Usage counter value out of bounds";
                break;
            case "220":
                readableValue = "The supplied value type does not match the definition";
                break;
            case "221":
                readableValue = "No subordinate subscribers connected to the account";
                break;
            case "222":
                readableValue = "Dedicated account can not be deleted because of it is in use";
                break;
            case "223":
                readableValue = "Service failed because new offer date provided in the request was incorrect.(PC:08204)";
                break;
            case "224":
                readableValue = "The old offer date provided in the request did not match the current date.(PC:08204)";
                break;
            case "225":
                readableValue = "The offer start date can not be changed because the offer is already active.(PC:08204)";
                break;
            case "226":
                readableValue = "Invalid PAM Period Relative Dates Start PAM Period Indicator";
                break;
            case "227":
                readableValue = "Invalid PAM Period Relative Dates Expiry PAM Period Indicator";
                break;
            case "230":
                readableValue = "Not allowed to convert to other type of lifetime(1)";
                break;
            case "232":
                readableValue = "Not allowed to delete PAM service ID in use. The PAM Service ID is used by an Offer, DA, or sub-DA's Relative Dates.";
                break;
            case "233":
                readableValue = "Invalid PAM Service Priority";
                break;
            case "234":
                readableValue = "Old PAM service priority provided in the request was incorrect or did not match the existing PAM service priority for the account.";
                break;
            case "235":
                readableValue = "Not allowed to connect the PAM Class to the PAM Service. The account already has a bill cycle service. Only one bill cycle per account is allowed.";
                break;
            case "236":
                readableValue = "PAM Service Priority is already used for some other PAM service.";
                break;
            case "237":
                readableValue = "Not allowed to add a Provider ID to another offer type than provider account offer.";
                break;
            case "238":
                readableValue = "Not allowed to create a provider account offer without providing a Provider ID.";
                break;
            case "239":
                readableValue = "The request failed because the given time restriction does not exist.";
                break;
            case "240":
                readableValue = "The request failed because the end time was before the start time.";
                break;
            case "241":
                readableValue = "The timezone could not be found in the timezone mapping table.";
                break;
            case "242":
                readableValue = "Discount not defined";
                break;
            case "243":
                readableValue = "Missing associated party ID for provider owned personal usage counter.";
                break;
            case "244":
                readableValue = "Associated party ID not allowed for provider owned common usage counter.";
                break;
            case "245":
                readableValue = "Provider owned common usage counter can not have personal usage threshold.";
                break;
            case "246":
                readableValue = "The common usage threshold does not exist on the account.";
                break;
            case "247":
                readableValue = "Product not found";
                break;
            case "248":
                readableValue = "Shared account offer is not allowed on a subordinate subscriber.";
                break;
            case "249":
                readableValue = "The product id specified was invalid, or a product id was expected but not supplied.";
                break;
            case "250":
                readableValue = "Communication ID change failed. Insufficient funds.";
                break;
            case "251":
                readableValue = "Communication ID change failed. AIA/MSISDN mismatch.";
                break;
            case "252":
                readableValue = "Communication ID change failed. Invalid combination of values.";
                break;
            case "253":
                readableValue = "Communication ID change failed. Previous MSISDN Change pending.";
                break;
            case "254":
                readableValue = "Communication ID change failed. New MSISDN not available.";
                break;
            case "255":
                readableValue = "Operation not allowed on subordinate subscriber";
                break;
            case "256":
                readableValue = "Attribute name does not exist";
                break;
            case "257":
                readableValue = "Operation not allowed since End of Provisioning is set";
                break;
            case "258":
                readableValue = "Attribute value does not exist";
                break;
            case "259":
                readableValue = "Attribute value already exists";
                break;
            case "260":
                readableValue = "Capability not available";
                break;
            case "261":
                readableValue = "Invalid Capability combination";
                break;
            case "262":
                readableValue = "Attribute update action not allowed for this attribute";
                break;
            case "263":
                readableValue = "Attribute value is not possible to override for the subscriber";
                break;
            case "264":
                readableValue = "The result of the operation would be a nominal value that is out of bounds.";
                break;
            case "999":
                readableValue = "Other Error No Retry";
                break;
            case "-500":
                readableValue = "Nous nous excusons pour ce problème, pourriez-vous réessayer plus tard ?";
                break;
            default:break;
        }
        return readableValue != null ? readableValue : this.desc;
    }
}
