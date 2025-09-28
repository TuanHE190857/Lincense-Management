package licensemanagement.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "LicenseAccount")
public class LicenseAccount {

    @Id
    private Integer appId;

    private String username;

    private String passwordHash;

    private String captchaCode;

    private LocalDate startDate;

    private LocalDate expiryDate;

    private String licenseStatus;

    @OneToOne
    @MapsId
    @JoinColumn(name = "appId")
    private License license;

    public LicenseAccount() {}

    public LicenseAccount(Integer appId, String username, String passwordHash, String captchaCode, LocalDate startDate, LocalDate expiryDate, String licenseStatus, License license) {
        this.appId = appId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.captchaCode = captchaCode;
        this.startDate = startDate;
        this.expiryDate = expiryDate;
        this.licenseStatus = licenseStatus;
        this.license = license;
    }

    // getter & setter

    public Integer getAppId() {
        return appId;
    }

    public void setAppId(Integer appId) {
        this.appId = appId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getCaptchaCode() {
        return captchaCode;
    }

    public void setCaptchaCode(String captchaCode) {
        this.captchaCode = captchaCode;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getLicenseStatus() {
        return licenseStatus;
    }

    public void setLicenseStatus(String licenseStatus) {
        this.licenseStatus = licenseStatus;
    }

    public License getLicense() {
        return license;
    }

    public void setLicense(License license) {
        this.license = license;
    }
}
