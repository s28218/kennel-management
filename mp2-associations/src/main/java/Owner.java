import java.util.*;

public class Owner extends ObjectPlus {

    private String name;
    private Map<String, Dog> dogs = new HashMap<>();

    public Owner(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException();
        this.name = name;
    }

    public void addDog(String qualifier, Dog dog) {
        addDog(qualifier, dog, true);
    }

    private void addDog(String qualifier, Dog dog, boolean reverse) {
        if (qualifier == null || dog == null) throw new IllegalArgumentException();
        if (dogs.containsKey(qualifier)) throw new IllegalArgumentException("Duplicate qualifier");
        if (dog.getOwner() != null) throw new IllegalStateException("Dog already has owner");

        dogs.put(qualifier, dog);

        if (reverse) dog.addOwnerLink(this, qualifier, false);
    }

    public void removeDog(String qualifier) {
        removeDog(qualifier, true);
    }

    private void removeDog(String qualifier, boolean reverse) {
        Dog dog = dogs.remove(qualifier);

        if (dog != null && reverse) {
            dog.removeOwnerLink(this, false);
        }
    }

    public void delete() {
        for (String key : new ArrayList<>(dogs.keySet())) {
            removeDog(key);
        }
        removeFromExtent();
    }

    @Override
    public String toString() {
        return name;
    }
}