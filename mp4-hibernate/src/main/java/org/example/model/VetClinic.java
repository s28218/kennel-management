package org.example.model;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class VetClinic {

    private Long id;

    private String name;

    private String address;

    public VetClinic() {
    }

    public VetClinic(String name, String address) {

        setName(name);
        setAddress(address);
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
                    "Clinic name cannot be empty"
            );
        }

        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {

        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException(
                    "Address cannot be empty"
            );
        }

        this.address = address;
    }
    @Transient
    public String getClinicType() {
        return "Regular clinic";
    }

    @Override
    public String toString() {
        return "VetClinic{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", clinicType='" + getClinicType() + '\'' +
                '}';
    }
}