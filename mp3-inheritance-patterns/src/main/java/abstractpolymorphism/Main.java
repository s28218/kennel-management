package abstractpolymorphism;

public class Main {
    public static void main(String[] args) {
        Dog d1 = new DomesticDog("Funtic", 20, true);
        Dog d2 = new ServiceDog("Fantic", 40, 3);

        System.out.println(d1.calculateTreatmentCost());
        System.out.println(d2.calculateTreatmentCost());
    }
}