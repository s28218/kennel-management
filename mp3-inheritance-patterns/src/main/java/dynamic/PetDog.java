package dynamic;

public class PetDog extends Dog {

    public PetDog(String name, double weight) {
        super(name, weight);
    }

    @Override
    public double calculateUtility() {
        return 20 + weight * 0.1;
    }
}