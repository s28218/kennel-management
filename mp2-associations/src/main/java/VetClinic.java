import java.util.*;

public class VetClinic extends ObjectPlus {

    private String name;
    private List<Dog> dogs = new ArrayList<>();
    private List<Visit> visits = new ArrayList<>();

    public VetClinic(String name) {
        this.name = name;
    }

    public void addDog(Dog d) {
        addDog(d, true);
    }

    void addDog(Dog d, boolean reverse) {
        if (!dogs.contains(d)) {
            dogs.add(d);
            if (reverse) d.addClinic(this, false);
        }
    }

    public void removeDog(Dog d) {
        removeDog(d, true);
    }

    void removeDog(Dog d, boolean reverse) {
        if (dogs.remove(d) && reverse) {
            d.removeClinic(this, false);
        }
    }

    void addVisit(Visit v) {
        if (!visits.contains(v)) visits.add(v);
    }

    void removeVisit(Visit v) {
        visits.remove(v);
    }

    public void delete() {
        for (Visit v : new ArrayList<>(visits)) v.delete();

        for (Dog d : new ArrayList<>(dogs)) {
            removeDog(d);
        }

        removeFromExtent();
    }
}