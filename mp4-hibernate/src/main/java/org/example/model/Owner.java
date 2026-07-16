package org.example.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Owner {

    private Long id;

    private String firstName;

    private String lastName;

    private List<Dog> dogs = new ArrayList<>();

    public Owner() {
    }

    public Owner(String firstName, String lastName) {

        setFirstName(firstName);
        setLastName(lastName);
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {

        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException(
                    "First name cannot be empty"
            );
        }

        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {

        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException(
                    "Last name cannot be empty"
            );
        }

        this.lastName = lastName;
    }

    @OneToMany(
            mappedBy = "owner",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    public List<Dog> getDogs() {
        return dogs;
    }

    public void setDogs(List<Dog> dogs) {
        this.dogs = dogs;
    }

    public void addDog(Dog dog) {

        if (dog == null) {
            throw new IllegalArgumentException(
                    "Dog cannot be null"
            );
        }

        if (!dogs.contains(dog)) {

            dogs.add(dog);

            if (dog.getOwner() != this) {
                dog.setOwner(this);
            }
        }
    }

    public void removeDog(Dog dog) {

        dogs.remove(dog);

        if (dog.getOwner() == this) {
            dog.setOwner(null);
        }
    }

    @Transient
    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Owner{" +
                "id=" + id +
                ", fullName='" + getFullName() + '\'' +
                '}';
    }
}