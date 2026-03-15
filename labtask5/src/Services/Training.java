package Services;

public interface Training {
    void scheduleTraining();

    static void conductTraining() {
        System.out.println("Training is being conducted.");
    }
}
