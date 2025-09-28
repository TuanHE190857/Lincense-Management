package licensemanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "ToolSeller")
public class ToolSeller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer toolSellerId;

    private String toolDescrip;

    private Long price;

    private String config;

    private String toolStatus;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "sellerId")
    private Seller seller;

    @ManyToOne
    @JoinColumn(name = "policyId")
    private CommissionPolicy policy;

    @OneToMany(mappedBy = "toolSeller")
    private List<Moderation> moderations;

    @OneToMany(mappedBy = "toolSeller")
    private List<License> licenses;

    @OneToMany(mappedBy = "toolSeller")
    private List<Feedback> feedbacks;

    public ToolSeller() {}

    public ToolSeller(Integer toolSellerId, String toolDescrip, Long price, String config, String toolStatus, LocalDateTime createdAt, Seller seller, CommissionPolicy policy, List<Moderation> moderations, List<License> licenses, List<Feedback> feedbacks) {
        this.toolSellerId = toolSellerId;
        this.toolDescrip = toolDescrip;
        this.price = price;
        this.config = config;
        this.toolStatus = toolStatus;
        this.createdAt = createdAt;
        this.seller = seller;
        this.policy = policy;
        this.moderations = moderations;
        this.licenses = licenses;
        this.feedbacks = feedbacks;
    }

    // getter & setter

    public Integer getToolSellerId() {
        return toolSellerId;
    }

    public void setToolSellerId(Integer toolSellerId) {
        this.toolSellerId = toolSellerId;
    }

    public String getToolDescrip() {
        return toolDescrip;
    }

    public void setToolDescrip(String toolDescrip) {
        this.toolDescrip = toolDescrip;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public String getConfig() {
        return config;
    }

    public void setConfig(String config) {
        this.config = config;
    }

    public String getToolStatus() {
        return toolStatus;
    }

    public void setToolStatus(String toolStatus) {
        this.toolStatus = toolStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Seller getSeller() {
        return seller;
    }

    public void setSeller(Seller seller) {
        this.seller = seller;
    }

    public CommissionPolicy getPolicy() {
        return policy;
    }

    public void setPolicy(CommissionPolicy policy) {
        this.policy = policy;
    }

    public List<Moderation> getModerations() {
        return moderations;
    }

    public void setModerations(List<Moderation> moderations) {
        this.moderations = moderations;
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
}
