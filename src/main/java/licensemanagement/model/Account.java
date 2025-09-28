package licensemanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Account")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer accountId;

    @Column(nullable = false, length = 255)
    private String userName;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(length = 50)
    private String accountRole;

    private LocalDateTime createdAt;

    private String createdBy;

    @Column(nullable = false)
    private String accountPass;

    // Quan hệ
    @OneToOne(mappedBy = "account", cascade = CascadeType.ALL)
    private Seller seller;

    @OneToMany(mappedBy = "buyer")
    private List<License> licenses;

    @OneToMany(mappedBy = "account")
    private List<Feedback> feedbacks;

    @OneToMany(mappedBy = "account")
    private List<Wallet> wallets;

    public Account() {}

    public Account(Integer accountId, String userName, String email, String accountRole, LocalDateTime createdAt, String createdBy, String accountPass, Seller seller, List<License> licenses, List<Feedback> feedbacks, List<Wallet> wallets) {
        this.accountId = accountId;
        this.userName = userName;
        this.email = email;
        this.accountRole = accountRole;
        this.createdAt = createdAt;
        this.createdBy = createdBy;
        this.accountPass = accountPass;
        this.seller = seller;
        this.licenses = licenses;
        this.feedbacks = feedbacks;
        this.wallets = wallets;
    }

    // getter & setter

    public Integer getAccountId() {
        return accountId;
    }

    public void setAccountId(Integer accountId) {
        this.accountId = accountId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAccountRole() {
        return accountRole;
    }

    public void setAccountRole(String accountRole) {
        this.accountRole = accountRole;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getAccountPass() {
        return accountPass;
    }

    public void setAccountPass(String accountPass) {
        this.accountPass = accountPass;
    }

    public Seller getSeller() {
        return seller;
    }

    public void setSeller(Seller seller) {
        this.seller = seller;
    }

    public List<License> getLicenses() {
        return licenses;
    }

    public void setLicenses(List<License> licenses) {
        this.licenses = licenses;
    }

    public List<Feedback> getFeedbacks() {
        return feedbacks;
    }

    public void setFeedbacks(List<Feedback> feedbacks) {
        this.feedbacks = feedbacks;
    }

    public List<Wallet> getWallets() {
        return wallets;
    }

    public void setWallets(List<Wallet> wallets) {
        this.wallets = wallets;
    }
}
