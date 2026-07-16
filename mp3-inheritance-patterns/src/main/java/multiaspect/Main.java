package multiaspect;

public class Main {
    public static void main(String[] args) {

        Owner owner = new CompanyOwner("Company");
        Dog dog = new DomesticDog("Bubba", 15, owner);

        System.out.println(dog.calculateServicePrice());
    }
}