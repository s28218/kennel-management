package multiaspect;

public abstract class Dog {

    protected String name;
    protected double weight;
    protected Owner owner;

    public Dog(String name, double weight, Owner owner) {

        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }

        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be positive");
        }

        if (owner == null) {
            throw new IllegalArgumentException("Owner cannot be null");
        }

        this.name = name;
        this.weight = weight;
        this.owner = owner;
    }

    public abstract double calculateServicePrice();
}