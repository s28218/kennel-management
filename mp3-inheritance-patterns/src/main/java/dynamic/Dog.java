package dynamic;

public abstract class Dog {

    protected String name;
    protected double weight;

    public Dog(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public abstract double calculateUtility();

    public GuardDog becomeGuardDog(int protectionLevel) {
        return new GuardDog(this, protectionLevel);
    }
}