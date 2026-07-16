package abstractpolymorphism;

public class ServiceDog extends Dog {
    private int trainingLevel;

    public ServiceDog(String name, double weight, int trainingLevel) {
        super(name, weight);
        this.trainingLevel = trainingLevel;
    }

    @Override
    public double calculateTreatmentCost() {
        return 50 + weight * 0.9 + trainingLevel * 10;
    }
}
