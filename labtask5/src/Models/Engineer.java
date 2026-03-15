package Models;

import Services.PerformanceEvaluation;
import Services.Training;

public class Engineer extends Employee implements PerformanceEvaluation, Training {
    public Engineer(String name, double salary) {
        super(name, salary);
    }

    @Override
    public void calculateBonus(int percentage) {
        double bonus = salary * percentage / 100;
        System.out.println("Engineer Bonus: $" + bonus);
    }

    @Override
    public void evaluatePerformance() {
        System.out.println("Engineer performance: Satisfactory.");
    }

    @Override
    public void scheduleTraining() {
        System.out.println("Training scheduled for Engineer.");
    }
}