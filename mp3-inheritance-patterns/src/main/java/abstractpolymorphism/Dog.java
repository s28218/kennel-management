package abstractpolymorphism;

public abstract class Dog {
    protected String name;
    protected double weight;

    public Dog(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public abstract double calculateTreatmentCost();
}
