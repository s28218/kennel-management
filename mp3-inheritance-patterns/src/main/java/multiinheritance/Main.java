package multiinheritance;

public class Main {
    public static void main(String[] args) {

        RescueDog dog = new RescueDog("Hubba", 50, 1, 1);

        dog.train();

        System.out.println("Skill level: " + dog.getSkillLevel());
        System.out.println("Performance: " + dog.getPerformanceScore());
    }
}