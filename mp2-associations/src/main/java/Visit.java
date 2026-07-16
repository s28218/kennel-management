import java.time.LocalDate;

public class Visit {

    private Dog dog;
    private VetClinic clinic;
    private LocalDate date;
    private String diagnosis;

    public Visit(Dog dog, VetClinic clinic, LocalDate date, String diagnosis) {
        if (dog == null || clinic == null) throw new IllegalArgumentException();

        this.dog = dog;
        this.clinic = clinic;
        this.date = date;
        this.diagnosis = diagnosis;

        dog.addVisit(this);
        clinic.addVisit(this);
    }

    public void delete() {
        if (dog != null) {
            Dog tmp = dog;
            dog = null;
            tmp.removeVisit(this);
        }

        if (clinic != null) {
            VetClinic tmp = clinic;
            clinic = null;
            tmp.removeVisit(this);
        }
    }
}