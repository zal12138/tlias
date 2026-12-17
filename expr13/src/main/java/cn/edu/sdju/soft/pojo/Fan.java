package cn.edu.sdju.soft.pojo;

import java.util.Date;

public class Fan {
    private Integer fanId;
    private String fanName;
    private String gender;
    private String email;
    private Date regDate;

    // Getter 和 Setter 方法
    public Integer getFanId() { return fanId; }
    public void setFanId(Integer fanId) { this.fanId = fanId; }
    public String getFanName() { return fanName; }
    public void setFanName(String fanName) { this.fanName = fanName; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Date getRegDate() { return regDate; }
    public void setRegDate(Date regDate) { this.regDate = regDate; }

    @Override
    public String toString() {
        return "Fan{fanId=" + fanId + ", fanName='" + fanName + "', gender='" + gender +
                "', email='" + email + "', regDate=" + regDate + "}";
    }
}