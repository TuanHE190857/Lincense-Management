package licensemanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Moderation")
public class Moderation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer moderationId;

    private String modAction;

    private String reason;

    private String wrappedFileUrl;

    private LocalDateTime reviewedAt;

    @ManyToOne
    @JoinColumn(name = "modId")
    private Account mod;

    @ManyToOne
    @JoinColumn(name = "toolSellerId")
    private ToolSeller toolSeller;

    public Moderation() {}

    public Moderation(Integer moderationId, String modAction, String reason, String wrappedFileUrl, LocalDateTime reviewedAt, Account mod, ToolSeller toolSeller) {
        this.moderationId = moderationId;
        this.modAction = modAction;
        this.reason = reason;
        this.wrappedFileUrl = wrappedFileUrl;
        this.reviewedAt = reviewedAt;
        this.mod = mod;
        this.toolSeller = toolSeller;
    }

    // getter & setter

    public Integer getModerationId() {
        return moderationId;
    }

    public void setModerationId(Integer moderationId) {
        this.moderationId = moderationId;
    }

    public String getModAction() {
        return modAction;
    }

    public void setModAction(String modAction) {
        this.modAction = modAction;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getWrappedFileUrl() {
        return wrappedFileUrl;
    }

    public void setWrappedFileUrl(String wrappedFileUrl) {
        this.wrappedFileUrl = wrappedFileUrl;
    }

    public LocalDateTime getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(LocalDateTime reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public Account getMod() {
        return mod;
    }

    public void setMod(Account mod) {
        this.mod = mod;
    }

    public ToolSeller getToolSeller() {
        return toolSeller;
    }

    public void setToolSeller(ToolSeller toolSeller) {
        this.toolSeller = toolSeller;
    }
}
