package BDIS_Server.Model;

import java.util.Date;

public class Donor {

    private Integer id;
    private String name;
    private String mobile;
    private String email;
    private String bloodGroup;
    private String city;
    private Date lastDonatedDate;
    private Boolean status;

    public Donor() {

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Date getLastDonatedDate() {
        return lastDonatedDate;
    }

    public void setLastDonatedDate(Date lastDonatedDate) {
        this.lastDonatedDate = lastDonatedDate;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }


    public Donor(Integer id, String name, String mobile, String email, String bloodGroup, String city, Date lastDonatedDate, Boolean status) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.bloodGroup = bloodGroup;
        this.city = city;
        this.lastDonatedDate = lastDonatedDate;
        this.status = status;
    }

    @Override
    public String toString() {
        return "Donor{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", mobile='" + mobile + '\'' +
                ", email='" + email + '\'' +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", city='" + city + '\'' +
                ", lastDonatedDate=" + lastDonatedDate +
                ", status=" + status +
                '}';
    }
}
