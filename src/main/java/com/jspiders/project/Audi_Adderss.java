package com.jspiders.project;

import jakarta.persistence.*;

@Entity
@Table(name = "audi_address")
public class Audi_Adderss {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "street",nullable = false)
        private String street;

        @Column(name = "area",nullable = false)
        private String area;

        @Column(name = "city",nullable = false)
        private String city;

        @Column(name = "pincode")
        private Integer pincode;

        @OneToOne(mappedBy = "Address")
        private Audi audi;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Integer getPincode() {
        return pincode;
    }

    public Audi getAudi() {
        return audi;
    }

    public void setAudi(Audi audi) {
        this.audi = audi;
    }

    public void setPincode(Integer pincode) {
        this.pincode = pincode;

    }
}
