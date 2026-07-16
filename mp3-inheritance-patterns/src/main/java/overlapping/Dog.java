package overlapping;

import java.util.EnumSet;

public class Dog {

    private String name;
    private EnumSet<Role> roles;

    private double baseCost;
    private boolean vaccinated;
    private int guardLevel;
    private int awards;

    public Dog(String name,
               EnumSet<Role> roles,
               double baseCost,
               boolean vaccinated,
               int guardLevel,
               int awards) {

        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }

        if (roles == null || roles.isEmpty()) {
            throw new IllegalArgumentException("Dog must have at least one role");
        }

        if (baseCost < 0) {
            throw new IllegalArgumentException("Base cost cannot be negative");
        }

        if (guardLevel < 0) {
            throw new IllegalArgumentException("Guard level cannot be negative");
        }

        if (awards < 0) {
            throw new IllegalArgumentException("Awards cannot be negative");
        }

        this.name = name;
        this.roles = roles;
        this.baseCost = baseCost;
        this.vaccinated = vaccinated;
        this.guardLevel = guardLevel;
        this.awards = awards;
    }

    public double calculateMonthlyCost() {
        double cost = 0;

        if (roles.contains(Role.PET)) {
            cost += baseCost;

            if (!vaccinated) {
                cost += 20;
            }
        }

        if (roles.contains(Role.GUARD)) {
            cost += guardLevel * 15;
        }

        if (roles.contains(Role.SHOW)) {
            cost += awards * 20;
        }

        return cost;
    }

    public boolean isVaccinated() {
        if (!roles.contains(Role.PET)) {
            throw new IllegalStateException("Dog is not a pet");
        }
        return vaccinated;
    }

    public int getGuardLevel() {
        if (!roles.contains(Role.GUARD)) {
            throw new IllegalStateException("Dog is not a guard dog");
        }
        return guardLevel;
    }

    public int getAwards() {
        if (!roles.contains(Role.SHOW)) {
            throw new IllegalStateException("Dog is not a show dog");
        }
        return awards;
    }
}