package licensemanagement.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Seller")
public class Seller {

    @Id
    private Integer sellerId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "sellerId")
    private Account account;

    @OneToMany(mappedBy = "seller")
    private java.util.List<ToolSeller> tools;

    public Seller() {}

    public Seller(Integer sellerId, Account account, List<ToolSeller> tools) {
        this.sellerId = sellerId;
        this.account = account;
        this.tools = tools;
    }

    // getter & setter

    public Integer getSellerId() {
        return sellerId;
    }

    public void setSellerId(Integer sellerId) {
        this.sellerId = sellerId;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public List<ToolSeller> getTools() {
        return tools;
    }

    public void setTools(List<ToolSeller> tools) {
        this.tools = tools;
    }
}
