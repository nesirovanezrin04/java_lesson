package main;

import Models.Engineer;
import Models.Manager;
import Services.Training;

class Main {
    public static void main(String[] args) {
        Manager m1 = new Manager("Alice", 90000);
        Manager m2 = new Manager("Bob", 95000);

        Engineer e1 = new Engineer("Charlie", 75000);
        Engineer e2 = new Engineer("David", 80000);

        m1.printDetails();
        m1.calculateBonus(20);
        m1.evaluatePerformance();
        m1.calculateBenefits();
        m1.confirmBenefits();

        System.out.println();

        e1.printDetails();
        e1.calculateBonus(15);
        e1.evaluatePerformance();
        e1.scheduleTraining();
        Training.conductTraining();
        
    }
}