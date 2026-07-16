package multiaspect;

public class CompanyOwner extends Owner {

    public CompanyOwner(String name) {
        super(name);
    }

    @Override
    public double getDiscountFactor() {
        return 1.2;
    }
}