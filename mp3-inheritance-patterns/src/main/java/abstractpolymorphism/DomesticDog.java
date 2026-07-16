package abstractpolymorphism;

public class DomesticDog extends Dog {
    private boolean vaccinated;

    public DomesticDog(String name, double weight, boolean vaccinated) {
        super(name, weight);
        this.vaccinated = vaccinated;
    }

    @Override
    public double calculateTreatmentCost() {
        return 30 + weight * 0.8 + (vaccinated ? 0 : 20);
    }
}