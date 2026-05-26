package api.cms.domain.AddressWrite;


import jakarta.enterprise.context.ApplicationScoped;

import java.util.Date;

@ApplicationScoped
public class ModAddressWrite {
    private Long csId;
    private String csIdPub;
    private Date adrBirthdt;
    private String adrSex;
    private String adrNationalityPub;
    private String masCodePub;
    private String ttlIdPub;
    private String adrFname;
    private String adrLname;
    private String adrJbdes;
    private String adrCity;
    private String adrZip;
    private String adrStreet;
    private String adrEmail;
    private Long idtypeCode;
    private String adrIdno;
    private String countryIdPub;
    private Long countryId;
    private String adrStreetno;
    private Long adrNationality;
    private String adrPhn1Area;
    private String adrPhn1;
    private String adrPhn2Area;
    private String adrPhn2;

    public Long getCsId() {
        return csId;
    }

    public void setCsId(Long csId) {
        this.csId = csId;
    }

    public String getCsIdPub() {
        return csIdPub;
    }

    public void setCsIdPub(String csIdPub) {
        this.csIdPub = csIdPub;
    }

    public Date getAdrBirthdt() {
        return adrBirthdt;
    }

    public void setAdrBirthdt(Date adrBirthdt) {
        this.adrBirthdt = adrBirthdt;
    }

    public String getAdrSex() {
        return adrSex;
    }

    public void setAdrSex(String adrSex) {
        this.adrSex = adrSex;
    }

    public String getAdrNationalityPub() {
        return adrNationalityPub;
    }

    public void setAdrNationalityPub(String adrNationalityPub) {
        this.adrNationalityPub = adrNationalityPub;
    }

    public String getMasCodePub() {
        return masCodePub;
    }

    public void setMasCodePub(String masCodePub) {
        this.masCodePub = masCodePub;
    }

    public String getTtlIdPub() {
        return ttlIdPub;
    }

    public void setTtlIdPub(String ttlIdPub) {
        this.ttlIdPub = ttlIdPub;
    }

    public String getAdrFname() {
        return adrFname;
    }

    public void setAdrFname(String adrFname) {
        this.adrFname = adrFname;
    }

    public String getAdrLname() {
        return adrLname;
    }

    public void setAdrLname(String adrLname) {
        this.adrLname = adrLname;
    }

    public String getAdrJbdes() {
        return adrJbdes;
    }

    public void setAdrJbdes(String adrJbdes) {
        this.adrJbdes = adrJbdes;
    }

    public String getAdrCity() {
        return adrCity;
    }

    public void setAdrCity(String adrCity) {
        this.adrCity = adrCity;
    }

    public String getAdrZip() {
        return adrZip;
    }

    public void setAdrZip(String adrZip) {
        this.adrZip = adrZip;
    }

    public String getAdrStreet() {
        return adrStreet;
    }

    public void setAdrStreet(String adrStreet) {
        this.adrStreet = adrStreet;
    }

    public String getAdrEmail() {
        return adrEmail;
    }

    public void setAdrEmail(String adrEmail) {
        this.adrEmail = adrEmail;
    }

    public Long getIdtypeCode() {
        return idtypeCode;
    }

    public void setIdtypeCode(Long idtypeCode) {
        this.idtypeCode = idtypeCode;
    }

    public String getAdrIdno() {
        return adrIdno;
    }

    public void setAdrIdno(String adrIdno) {
        this.adrIdno = adrIdno;
    }

    public String getCountryIdPub() {
        return countryIdPub;
    }

    public void setCountryIdPub(String countryIdPub) {
        this.countryIdPub = countryIdPub;
    }

    public Long getCountryId() {
        return countryId;
    }

    public void setCountryId(Long countryId) {
        this.countryId = countryId;
    }

    public String getAdrStreetno() {
        return adrStreetno;
    }

    public void setAdrStreetno(String adrStreetno) {
        this.adrStreetno = adrStreetno;
    }

    public Long getAdrNationality() {
        return adrNationality;
    }

    public void setAdrNationality(Long adrNationality) {
        this.adrNationality = adrNationality;
    }

    //new attribut for moncompte


    public String getAdrPhn1Area() {
        return adrPhn1Area;
    }

    public void setAdrPhn1Area(String adrPhn1Area) {
        this.adrPhn1Area = adrPhn1Area;
    }

    public String getAdrPhn1() {
        return adrPhn1;
    }

    public void setAdrPhn1(String adrPhn1) {
        this.adrPhn1 = adrPhn1;
    }

    public String getAdrPhn2Area() {
        return adrPhn2Area;
    }

    public void setAdrPhn2Area(String adrPhn2Area) {
        this.adrPhn2Area = adrPhn2Area;
    }

    public String getAdrPhn2() {
        return adrPhn2;
    }

    public void setAdrPhn2(String adrPhn2) {
        this.adrPhn2 = adrPhn2;
    }
}
