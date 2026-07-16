package multiaspect;

public abstract class Owner {
    protected String name;

    public Owner(String name) {
        this.name = name;
    }

    public abstract double getDiscountFactor();
}