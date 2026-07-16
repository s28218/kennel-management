import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DogTest {

    @BeforeEach
    void clearExtent() {
        ObjectPlus.getExtent(Dog.class).clear();
        ObjectPlus.getExtent(Owner.class).clear();
        ObjectPlus.getExtent(VetClinic.class).clear();
    }

    @Test
    void extent_add() {
        Dog hubba = new Dog("Hubba", LocalDate.now());

        assertTrue(ObjectPlus.getExtent(Dog.class).contains(hubba));
    }

    @Test
    void qualifiedAssociation_add() {
        Owner bubba = new Owner("Owner Bubba");
        Dog hubba = new Dog("Hubba", LocalDate.now());

        bubba.addDog("Home", hubba);

        assertEquals(bubba, hubba.getOwner());
    }

    @Test
    void qualifiedAssociation_remove() {
        Owner bubba = new Owner("Owner Bubba");
        Dog hubba = new Dog("Hubba", LocalDate.now());

        bubba.addDog("Home", hubba);
        bubba.removeDog("Home");

        assertNull(hubba.getOwner());
    }

    @Test
    void qualifiedAssociation_duplicateQualifier() {
        Owner bubba = new Owner("Owner Bubba");
        Dog hubba1 = new Dog("Hubba", LocalDate.now());
        Dog hubba2 = new Dog("Bubba", LocalDate.now());

        bubba.addDog("Home", hubba1);

        assertThrows(IllegalArgumentException.class, () ->
                bubba.addDog("Home", hubba2)
        );
    }

    @Test
    void basicAssociation_add() {
        Dog hubba = new Dog("Hubba", LocalDate.now());
        VetClinic vetCenter = new VetClinic("VetMed Center");

        hubba.addClinic(vetCenter);

        assertTrue(ObjectPlus.getExtent(VetClinic.class).contains(vetCenter));
    }

    @Test
    void basicAssociation_remove() {
        Dog hubba = new Dog("Hubba", LocalDate.now());
        VetClinic vetCenter = new VetClinic("VetMed Center");

        hubba.addClinic(vetCenter);
        hubba.removeClinic(vetCenter);

        assertDoesNotThrow(() -> hubba.removeClinic(vetCenter));
    }

    @Test
    void basicAssociation_reverse() {
        Dog hubba = new Dog("Hubba", LocalDate.now());
        VetClinic vetCenter = new VetClinic("VetMed Center");

        hubba.addClinic(vetCenter);

        assertDoesNotThrow(() -> vetCenter.removeDog(hubba));
    }

    @Test
    void composition_create() {
        Dog hubba = new Dog("Hubba", LocalDate.now());

        Kennel home = Kennel.createKennel(hubba, "Home");

        assertNotNull(home);
    }

    @Test
    void composition_delete() {
        Dog hubba = new Dog("Hubba", LocalDate.now());

        Kennel.createKennel(hubba, "Home");
        hubba.delete();

        assertFalse(ObjectPlus.getExtent(Dog.class).contains(hubba));
    }

    @Test
    void composition_onlyOneKennel() {
        Dog hubba = new Dog("Hubba", LocalDate.now());

        Kennel.createKennel(hubba, "Home");

        assertThrows(IllegalStateException.class, () ->
                Kennel.createKennel(hubba, "SecondHome")
        );
    }

    @Test
    void composition_deleteFromKennelSide() {
        Dog hubba = new Dog("Hubba", LocalDate.now());
        Kennel kennel = Kennel.createKennel(hubba, "Home");

        kennel.delete();

        assertDoesNotThrow(() -> kennel.delete());
    }

    @Test
    void associationClass_create() {
        Dog hubba = new Dog("Hubba", LocalDate.now());
        VetClinic vetCenter = new VetClinic("VetMed Center");

        Visit visit = new Visit(hubba, vetCenter, LocalDate.now(), "Healthy");

        assertNotNull(visit);
    }

    @Test
    void associationClass_delete() {
        Dog hubba = new Dog("Hubba", LocalDate.now());
        VetClinic vetCenter = new VetClinic("VetMed Center");

        Visit visit = new Visit(hubba, vetCenter, LocalDate.now(), "Checkup");

        visit.delete();

        assertDoesNotThrow(() -> visit.delete());
    }

    @Test
    void associationClass_unlink() {
        Dog hubba = new Dog("Hubba", LocalDate.now());
        VetClinic vetCenter = new VetClinic("VetMed Center");

        Visit visit = new Visit(hubba, vetCenter, LocalDate.now(), "OK");

        visit.delete();

        assertDoesNotThrow(() -> visit.delete());
    }

    @Test
    void delete_cascade() {
        Owner bubba = new Owner("Owner Bubba");
        Dog hubba = new Dog("Hubba", LocalDate.now());
        VetClinic vetCenter = new VetClinic("VetMed Center");

        bubba.addDog("Home", hubba);
        hubba.addClinic(vetCenter);
        Kennel.createKennel(hubba, "Home");
        new Visit(hubba, vetCenter, LocalDate.now(), "Healthy");

        hubba.delete();

        assertFalse(ObjectPlus.getExtent(Dog.class).contains(hubba));
        assertNull(hubba.getOwner());
    }

    @Test
    void delete_vetClinicCascade() {
        Dog hubba = new Dog("Hubba", LocalDate.now());
        VetClinic vetCenter = new VetClinic("VetMed Center");

        hubba.addClinic(vetCenter);
        new Visit(hubba, vetCenter, LocalDate.now(), "OK");

        vetCenter.delete();

        assertDoesNotThrow(() -> vetCenter.delete());
    }

    @Test
    void validation_nameNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Dog(null, LocalDate.now())
        );
    }

    @Test
    void validation_dateNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Dog("Hubba", null)
        );
    }

    @Test
    void derived_age() {
        Dog hubba = new Dog("Hubba", LocalDate.now().minusYears(5));

        assertTrue(hubba.getAge() >= 5);
    }
}