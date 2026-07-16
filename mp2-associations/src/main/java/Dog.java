import java.time.*;
import java.util.*;

public class Dog extends ObjectPlus {

    private String name;
    private LocalDate birthDate;
    private Owner owner;
    private String qualifier;
    private Kennel kennel;
    private List<Visit> visits = new ArrayList<>();
    private List<VetClinic> clinics = new ArrayList<>();

    public Dog(String name, LocalDate birthDate) {
        if (name == null || birthDate == null) throw new IllegalArgumentException();
        this.name = name;
        this.birthDate = birthDate;
    }

    void addOwnerLink(Owner owner, String qualifier, boolean reverse) {
        this.owner = owner;
        this.qualifier = qualifier;

        if (reverse) owner.addDog(qualifier, this);
    }

    void removeOwnerLink(Owner owner, boolean reverse) {
        if (this.owner == owner) {
            String q = qualifier;

            this.owner = null;
            this.qualifier = null;

            if (reverse && q != null) owner.removeDog(q);
        }
    }

    public Owner getOwner() {
        return owner;
    }

    public void addKennel(Kennel k) {
        if (kennel != null) throw new IllegalStateException("Already has kennel");
        this.kennel = k;
    }

    public void removeKennel() {
        if (kennel != null) {
            Kennel tmp = kennel;
            kennel = null;
            tmp.delete();
        }
    }

    void addVisit(Visit v) {
        if (!visits.contains(v)) visits.add(v);
    }

    void removeVisit(Visit v) {
        visits.remove(v);
    }

    public void addClinic(VetClinic c) {
        addClinic(c, true);
    }

    void addClinic(VetClinic c, boolean reverse) {
        if (!clinics.contains(c)) {
            clinics.add(c);
            if (reverse) c.addDog(this, false);
        }
    }

    public void removeClinic(VetClinic c) {
        removeClinic(c, true);
    }

    void removeClinic(VetClinic c, boolean reverse) {
        if (clinics.remove(c) && reverse) {
            c.removeDog(this, false);
        }
    }

    public void delete() {
        for (Visit v : new ArrayList<>(visits)) v.delete();

        removeKennel();

        if (owner != null) owner.removeDog(qualifier);

        for (VetClinic c : new ArrayList<>(clinics)) {
            removeClinic(c);
        }

        removeFromExtent();
    }

    public int getAge() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    @Override
    public String toString() {
        return name;
    }
}