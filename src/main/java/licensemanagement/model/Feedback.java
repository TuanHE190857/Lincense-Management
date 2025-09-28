package licensemanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Feedback")
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer feedbackId;

    private Integer rating;

    private String comment;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "accountId")
    private Account account;

    @ManyToOne
    @JoinColumn(name = "toolSellerId")
    private ToolSeller toolSeller;

    public Feedback() {}

    public Feedback(Integer feedbackId, Integer rating, String comment, LocalDateTime createdAt, Account account, ToolSeller toolSeller) {
        this.feedbackId = feedbackId;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt;
        this.account = account;
        this.toolSeller = toolSeller;
    }

    // getter & setter

    public Integer getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(Integer feedbackId) {
        this.feedbackId = feedbackId;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public ToolSeller getToolSeller() {
        return toolSeller;
    }

    public void setToolSeller(ToolSeller toolSeller) {
        this.toolSeller = toolSeller;
    }
}
