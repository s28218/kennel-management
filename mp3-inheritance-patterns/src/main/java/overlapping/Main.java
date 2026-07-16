package overlapping;

import java.util.EnumSet;

public class Main {
    public static void main(String[] args) {

        Dog dog = new Dog(
                "Hubba",
                EnumSet.of(Role.GUARD, Role.SHOW),
                50,
                false,
                2,
                2
        );

        System.out.println(dog.calculateMonthlyCost());
    }
}