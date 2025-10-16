package org.example.entities;

import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "salles")
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String code;

    @OneToMany(mappedBy = "salle", fetch = FetchType.EAGER)
    private List<Machine> machines;

    // Constructeurs, getters et setters
    public Salle() {
    }
    public Salle(String code) {
        this.code = code;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCode() {
        return code;
    }

    public Machine[] getMachines() {
        return machines.toArray(new Machine[0]);
    }

    public void setCode(String a101) {
        this.code = a101;
    }
}