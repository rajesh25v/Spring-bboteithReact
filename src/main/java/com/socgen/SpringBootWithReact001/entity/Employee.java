package com.socgen.SpringBootWithReact001.entity;

import com.socgen.SpringBootWithReact001.enums.Role;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;
import java.util.Objects;


@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String fName;
    private String lname;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.ORDINAL) // Or EnumType.ORDINAL based on your requirement
    private Role role;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "employee")
/*    @JoinTable(name = "employee_address",
            joinColumns = {@JoinColumn(name = "employee_address_id")},
            inverseJoinColumns = {@JoinColumn(name = "id")})*/
    public List<Address> address;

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

    public List<Address> getAddress() {
        return address;
    }

    public void setAddress(List<Address> address) {
        this.address = address;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(id, employee.id) && Objects.equals(fName, employee.fName) && Objects.equals(lname, employee.lname) && Objects.equals(email, employee.email) && role == employee.role;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, fName, lname, email, role);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", fName='" + fName + '\'' +
                ", lname='" + lname + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                '}';
    }
}
