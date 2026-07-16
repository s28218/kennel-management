package org.example.model;

import jakarta.persistence.*;

@Entity
public class Dog {

    private Long id;

    private String name;

    private int age;

    private Owner owner;

    public Dog() {
    }

    public Dog(String name, int age) {

        setName(name);
        setAge(age);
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
                    "Dog name cannot be empty"
            );
        }

        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {

        if (age < 0) {
            throw new IllegalArgumentException(
                    "Dog age cannot be negative"
            );
        }

        this.age = age;
    }

    @ManyToOne
    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    @Transient
    public int getDogAgeInHumanYears() {
        return age * 7;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}