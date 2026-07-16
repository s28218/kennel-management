package multiaspect;

public class DomesticDog extends Dog {

    public DomesticDog(String name, double weight, Owner owner) {
        super(name, weight, owner);
    }

    @Override
    public double calculateServicePrice() {
        double base = 40 + weight * 0.4;
        return base * owner.getDiscountFactor();
    }
}