package dynamic;

public class Main {
    public static void main(String[] args) {

        Dog dog = new PetDog("Bubba", 12);
        System.out.println(dog.calculateUtility());

        dog = dog.becomeGuardDog(3);

        System.out.println(dog.calculateUtility());
    }
}