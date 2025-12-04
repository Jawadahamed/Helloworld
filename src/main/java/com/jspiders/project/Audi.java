package com.jspiders.project;


import jakarta.persistence.*;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "auditorium2")
public class Audi {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;

    @Column(name = "audi_name")
    private String name;
    @Column(name = "seat_rows",nullable = false)
    private Integer seat_rows;
    @Column(name = "seat_columns",nullable = false)
    private  Integer seat_columns;

    @OneToOne(cascade =CascadeType.ALL)
    @JoinColumn(name = "Address_id")
    private Audi_Adderss Address;

    @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
    @JoinColumn(name = "audi_id")
    private List<Shows> shows = new ArrayList<>();

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSeat_rows() {
        return seat_rows;
    }

    public void setSeat_rows(Integer seat_rows) {
        this.seat_rows = seat_rows;
    }

    public Integer getSeat_columns() {
        return seat_columns;
    }

    public Audi_Adderss getAddress() {
        return Address;
    }

    public void setAddress(Audi_Adderss address) {
        Address = address;
    }

    public void setSeat_columns(Integer seat_columns) {
        this.seat_columns = seat_columns;

    }

    public List<Shows> getShows() {
        return shows;
    }

    public void setShows(List<Shows> shows) {
        this.shows = shows;
    }

    @Override
    public String toString() {
        return "Audi{" +
                "Id=" + Id +
                ", name='" + name + '\'' +
                ", seat_rows=" + seat_rows +
                ", seat_columns=" + seat_columns +
                ", Address=" + Address +
                ", shows=" + shows +
                '}';
    }
}
