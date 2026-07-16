package org.example.model;

import jakarta.persistence.*;

@Entity
public class Kennel {

    private Long id;

    private String name;

    private String city;

    public Kennel() {
    }

    public Kennel(String name, String city) {

        setName(name);
        setCity(city);
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Kennel name cannot be empty"
            );
        }

        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {

        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException(
                    "City cannot be empty"
            );
        }

        this.city = city;
    }

    @Transient
    public String getKennelInfo() {
        return name + " located in " + city;
    }

    @Override
    public String toString() {
        return "Kennel{" +
                "id=" + id +
                ", info='" + getKennelInfo() + '\'' +
                '}';
    }
}