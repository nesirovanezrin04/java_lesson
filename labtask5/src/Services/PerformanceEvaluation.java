package Services;

public interface PerformanceEvaluation {
    void evaluatePerformance();

    default void notifyResult() {
        System.out.println("Performance evaluated. Result notified.");
    }
}