import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DogTest {

    @BeforeEach
    void clear() {
        ObjectPlus.clearExtent(Dog.class);
        ObjectPlus.clearExtent(Owner.class);
    }

    @Test
    void AddToExtent() {
        Owner owner = new Owner("Bubba");
        Dog dog = new Dog("Dog", LocalDate.of(2002,2,4), List.of("sit"), owner);

        assertTrue(ObjectPlus.getExtent(Dog.class).contains(dog));
    }

    @Test
    void CalculateAge() {
        Owner owner = new Owner("Bubba");
        Dog dog = new Dog("Dog", LocalDate.of(2002,2,4), List.of("sit"), owner);

        assertTrue(dog.getAge() >= 5);
    }

    @Test
    void ThrowNoCommands() {
        Owner owner = new Owner("Bubba");

        assertThrows(IllegalArgumentException.class, () ->
                new Dog("Dog", LocalDate.now(), List.of(), owner)
        );
    }


    @Test
    void OptionalNickname() {
        Owner owner = new Owner("Bubba");
        Dog dog = new Dog("Dog", LocalDate.now(), List.of("sit"), owner);

        assertNull(dog.getNickname());

        dog.setNickname("Hubba");
        assertEquals("Hubba", dog.getNickname());
    }


    @Test
    void MultiValueCommands() {
        Owner owner = new Owner("Bubba");
        Dog dog = new Dog("Dog", LocalDate.now(), List.of("sit", "stay"), owner);

        assertEquals(2, dog.getCommands().size());
    }


    @Test
    void PersistenceTest() throws Exception {
        Owner owner = new Owner("Bubba");
        new Dog("Dog", LocalDate.of(2002,2,4), List.of("sit"), owner);

        Serializer.saveAll();

        ObjectPlus.clearExtent(Dog.class);
        ObjectPlus.clearExtent(Owner.class);

        assertTrue(ObjectPlus.getExtent(Dog.class).isEmpty());

        Serializer.loadAll();

        assertFalse(ObjectPlus.getExtent(Dog.class).isEmpty());
    }

    @Test
    void SerializerCreatesFile() throws Exception {
        Owner owner = new Owner("Bubba");
        new Dog("Dog", LocalDate.now(), List.of("sit"), owner);

        Serializer.saveAll();

        File file = new File("dogs.bin");
        assertTrue(file.exists());
    }

    @Test
    void OverloadingConstructor() {
        Owner owner = new Owner("Bubba", List.of());
        assertNotNull(owner);
    }

    @Test
    void ToStringOverride() {
        Owner owner = new Owner("Bubba");
        Dog dog = new Dog("Dog", LocalDate.now(), List.of("sit"), owner);

        assertTrue(dog.toString().contains("Dog"));
    }
}