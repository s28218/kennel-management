import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Owner extends ObjectPlus implements Serializable {


    private String name;
    private List<Dog> dogs = new ArrayList<>();

    public Owner(String name) {
        super();

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Owner should have a name");
        }
        this.name = name;
    }

    public Owner(String name, List<Dog> dogs) {
        this(name);
        if (dogs != null) {
            this.dogs.addAll(dogs);
        }
    }

    public void addDog(Dog dog) {
        if (dog == null) {
            throw new IllegalArgumentException("Dog cannot be null");
        }
        dogs.add(dog);
    }

    public List<Dog> getDogs() {
        return List.copyOf(dogs);
    }

    @Override
    public String toString() {
        return "Owner{name='%s', dogs=%d}".formatted(name, dogs.size());
    }
}