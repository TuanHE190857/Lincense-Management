package licensemanagement.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "CommissionPolicy")
public class CommissionPolicy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer policyId;

    private String policyName;

    private String description;

    private Double commissionRate;

    private LocalDate effectiveFrom;

    private LocalDate effectiveTo;

    @OneToMany(mappedBy = "policy")
    private List<ToolSeller> tools;

    public CommissionPolicy() {}

    public CommissionPolicy(Integer policyId, String policyName, String description, Double commissionRate, LocalDate effectiveFrom, LocalDate effectiveTo, List<ToolSeller> tools) {
        this.policyId = policyId;
        this.policyName = policyName;
        this.description = description;
        this.commissionRate = commissionRate;
        this.effectiveFrom = effectiveFrom;
        this.effectiveTo = effectiveTo;
        this.tools = tools;
    }

    // getter & setter

    public Integer getPolicyId() {
        return policyId;
    }

    public void setPolicyId(Integer policyId) {
        this.policyId = policyId;
    }

    public String getPolicyName() {
        return policyName;
    }

    public void setPolicyName(String policyName) {
        this.policyName = policyName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(Double commissionRate) {
        this.commissionRate = commissionRate;
    }

    public LocalDate getEffectiveFrom() {
        return effectiveFrom;
    }

    public void setEffectiveFrom(LocalDate effectiveFrom) {
        this.effectiveFrom = effectiveFrom;
    }

    public LocalDate getEffectiveTo() {
        return effectiveTo;
    }

    public void setEffectiveTo(LocalDate effectiveTo) {
        this.effectiveTo = effectiveTo;
    }

    public List<ToolSeller> getTools() {
        return tools;
    }

    public void setTools(List<ToolSeller> tools) {
        this.tools = tools;
    }
}
