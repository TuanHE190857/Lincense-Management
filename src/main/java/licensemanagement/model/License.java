package licensemanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "License")
public class License {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer licenseId;

    private String licenseStatus;

    private LocalDateTime createdAt;

    private LocalDateTime updateAt;

    @ManyToOne
    @JoinColumn(name = "buyerId")
    private Account buyer;

    @ManyToOne
    @JoinColumn(name = "toolId")
    private ToolSeller toolSeller;

    @OneToOne(mappedBy = "license", cascade = CascadeType.ALL)
    private LicenseAccount licenseAccount;

    public License() {}

    public License(Integer licenseId, String licenseStatus, LocalDateTime createdAt, LocalDateTime updateAt, Account buyer, ToolSeller toolSeller, LicenseAccount licenseAccount) {
        this.licenseId = licenseId;
        this.licenseStatus = licenseStatus;
        this.createdAt = createdAt;
        this.updateAt = updateAt;
        this.buyer = buyer;
        this.toolSeller = toolSeller;
        this.licenseAccount = licenseAccount;
    }

    // getter & setter

    public Integer getLicenseId() {
        return licenseId;
    }

    public void setLicenseId(Integer licenseId) {
        this.licenseId = licenseId;
    }

    public String getLicenseStatus() {
        return licenseStatus;
    }

    public void setLicenseStatus(String licenseStatus) {
        this.licenseStatus = licenseStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }

    public Account getBuyer() {
        return buyer;
    }

    public void setBuyer(Account buyer) {
        this.buyer = buyer;
    }

    public ToolSeller getToolSeller() {
        return toolSeller;
    }

    public void setToolSeller(ToolSeller toolSeller) {
        this.toolSeller = toolSeller;
    }

    public LicenseAccount getLicenseAccount() {
        return licenseAccount;
    }

    public void setLicenseAccount(LicenseAccount licenseAccount) {
        this.licenseAccount = licenseAccount;
    }
}
