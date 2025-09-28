package licensemanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Withdrawal")
public class Withdrawal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer withdrawId;

    private Double amount;

    private String status;

    private LocalDateTime requestedAt;

    @ManyToOne
    @JoinColumn(name = "fundId")
    private Wallet wallet;

    public Withdrawal(Integer withdrawId, Double amount, String status, LocalDateTime requestedAt, Wallet wallet) {
        this.withdrawId = withdrawId;
        this.amount = amount;
        this.status = status;
        this.requestedAt = requestedAt;
        this.wallet = wallet;
    }
    public Withdrawal() {

    }
    // getter & setter

    public Integer getWithdrawId() {
        return withdrawId;
    }

    public void setWithdrawId(Integer withdrawId) {
        this.withdrawId = withdrawId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }

    public void setRequestedAt(LocalDateTime requestedAt) {
        this.requestedAt = requestedAt;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public void setWallet(Wallet wallet) {
        this.wallet = wallet;
    }
}
