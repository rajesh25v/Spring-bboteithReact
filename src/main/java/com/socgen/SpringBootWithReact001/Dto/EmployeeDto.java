package com.socgen.SpringBootWithReact001.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.socgen.SpringBootWithReact001.enums.Role;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {

    private Integer id;

    @JsonProperty("fName")
    private String fName;

    @JsonProperty("lname")
    private String lname;

    @JsonProperty("email")
    private String email;

    @JsonProperty("role")
    private Role role;

    @JsonProperty("addresses")
    private List<AddressDto> addressList;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public List<AddressDto> getAddressList() {
        return addressList;
    }

    public void setAddressList(List<AddressDto> addressList) {
        this.addressList = addressList;
    }

    @Override
    public String toString() {
        return "EmployeeDto{" +
                "id=" + id +
                ", fName='" + fName + '\'' +
                ", lname='" + lname + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                ", addressList=" + addressList +
                '}';
    }
}
