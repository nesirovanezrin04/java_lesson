package Models;

import Services.Benefits;
import Services.PerformanceEvaluation;

public class Manager extends Employee implements PerformanceEvaluation, Benefits {
    public Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    public void calculateBonus(int percentage) {
        double bonus = salary * percentage / 100;
        System.out.println("Manager Bonus: $" + bonus);
    }

    @Override
    public void evaluatePerformance() {
        System.out.println("Manager performance: Outstanding.");
    }

    @Override
    public void calculateBenefits() {
        System.out.println("Manager Benefits: Health, Travel.");
    }
}
