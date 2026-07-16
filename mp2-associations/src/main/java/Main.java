import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Owner bubba = new Owner("Owner Bubba");
        Dog hubba = new Dog("Hubba", LocalDate.now().minusYears(3));

        bubba.addDog("Home", hubba);

        VetClinic vetCenter = new VetClinic("VetMed Center");
        hubba.addClinic(vetCenter);

        Kennel.createKennel(hubba, "Home");

        Visit visit = new Visit(hubba, vetCenter, LocalDate.now(), "Healthy");

        System.out.println("Dog owner: " + hubba.getOwner());
        System.out.println("Dog age: " + hubba.getAge());

        hubba.delete();

        System.out.println("Dogs in extent: " + ObjectPlus.getExtent(Dog.class).size());
    }
}