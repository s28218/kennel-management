package dynamic;

public class GuardDog extends Dog {

    private int protectionLevel;

    public GuardDog(Dog oldDog, int protectionLevel) {
        super(validate(oldDog).name, oldDog.weight);

        if (protectionLevel < 0) {
            throw new IllegalArgumentException("Protection level cannot be negative");
        }

        this.protectionLevel = protectionLevel;
    }

    private static Dog validate(Dog oldDog) {
        if (oldDog == null) {
            throw new IllegalArgumentException("Old dog cannot be null");
        }
        return oldDog;
    }

    @Override
    public double calculateUtility() {
        return 50 + weight * 0.4 + protectionLevel * 20;
    }
}