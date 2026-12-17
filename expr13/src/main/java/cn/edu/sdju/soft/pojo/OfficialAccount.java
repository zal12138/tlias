package cn.edu.sdju.soft.pojo;

public class OfficialAccount {
    private Integer accountId;
    private String name;
    private String type;
    private String category;
    private String description;

    // Getter 和 Setter 方法
    public Integer getAccountId() { return accountId; }
    public void setAccountId(Integer accountId) { this.accountId = accountId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "OfficialAccount{accountId=" + accountId + ", name='" + name + "', type='" + type +
                "', category='" + category + "', description='" + description + "'}";
    }
}