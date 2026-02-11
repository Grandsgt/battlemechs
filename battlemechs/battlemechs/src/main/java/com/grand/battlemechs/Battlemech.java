package com.grand.battlemechs;

import jakarta.persistence.*;

@Entity
@Table(name = "mechs")
public class Battlemech {
    @Id
    private Long id;
    private String designation;
    private int cBills;

    public Battlemech() {
    }

    public Battlemech(long id, String designation, int cBills) {
        this.id = id;
        this.designation = designation;
        this.cBills = cBills;
    }
}
