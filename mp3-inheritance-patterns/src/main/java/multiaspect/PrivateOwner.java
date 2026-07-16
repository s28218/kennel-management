package multiaspect;

public class PrivateOwner extends Owner {

    public PrivateOwner(String name) {
        super(name);
    }

    @Override
    public double getDiscountFactor() {
        return 1.0;
    }
}
