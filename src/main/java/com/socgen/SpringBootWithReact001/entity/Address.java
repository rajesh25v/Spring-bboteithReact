package com.socgen.SpringBootWithReact001.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String street;

    private String location;

    private String country;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false) // Foreign key in Address table
    private Employee employee;
}
