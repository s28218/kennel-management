import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class Dog extends ObjectPlus implements Serializable {

    private String name;
    private LocalDate birthDate;
    private List<String> commands = new ArrayList<>();
    private String nickname;

    private Owner owner;

    public Dog(String name, LocalDate birthDate, List<String> commands, Owner owner) {
        super();

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name can not be empty");
        }
        if (birthDate == null) {
            throw new IllegalArgumentException("Birth can not be empty");
        }
        if (commands == null || commands.isEmpty()) {
            throw new IllegalArgumentException("Dog must have at least 1 command");
        }
        if (owner == null) {
            throw new IllegalArgumentException("Dog must have at least 1 owner");
        }

        this.name = name;
        this.birthDate = birthDate;
        this.commands.addAll(commands);
        this.owner = owner;

        owner.addDog(this);
    }

    public int getAge() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getNickname() {
        return nickname;
    }

    public List<String> getCommands() {
        return List.copyOf(commands);
    }

    public Owner getOwner() {
        return owner;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Dog{name='%s', age=%d}".formatted(name, getAge());
    }
}