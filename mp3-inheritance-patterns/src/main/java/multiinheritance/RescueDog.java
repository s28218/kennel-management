package multiinheritance;

public class RescueDog extends Dog implements Trainable {

    private int skillLevel;
    private int missionsCompleted;

    public RescueDog(String name, double weight, int skillLevel, int missionsCompleted) {
        super(name, weight);

        if (skillLevel < 0) {
            throw new IllegalArgumentException("Skill level cannot be negative");
        }

        if (missionsCompleted < 0) {
            throw new IllegalArgumentException("Missions cannot be negative");
        }

        this.skillLevel = skillLevel;
        this.missionsCompleted = missionsCompleted;
    }

    @Override
    public void train() {
        skillLevel++;
    }

    @Override
    public int getSkillLevel() {
        return skillLevel;
    }

    @Override
    public double getPerformanceScore() {
        return skillLevel * 10 + missionsCompleted * 20 + weight * 0.3;
    }
}