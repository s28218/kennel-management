import java.util.*;

public class Kennel {

    private static Set<Kennel> all = new HashSet<>();
    private Dog dog;
    private String size;

    private Kennel(Dog dog, String size) {
        this.dog = dog;
        this.size = size;
    }

    public static Kennel createKennel(Dog dog, String size) {
        if (dog == null) throw new IllegalArgumentException();

        Kennel k = new Kennel(dog, size);
        dog.addKennel(k);
        all.add(k);

        return k;
    }

    public void delete() {
        if (dog != null) {
            Dog tmp = dog;
            dog = null;
            tmp.removeKennel();
        }
        all.remove(this);
    }
}