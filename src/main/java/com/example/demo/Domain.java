package com.example.demo;

import jakarta.persistence.*;

@Entity
@Table(name = "Domain")
public class Domain {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "domain_id")
    private Integer id;

    private String address;

    public Domain(){

    }

    public Domain(String address){
        this.address = address;
    }

    public String getAddress() {
        return address;
    }


}
