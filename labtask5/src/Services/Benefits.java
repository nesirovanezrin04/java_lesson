package Services;

public interface Benefits {
    void calculateBenefits();

    private void displayReport() {
        System.out.println("Benefits Report: Confidential");
    }

    default void confirmBenefits() {
    	displayReport();
        System.out.println("Benefits confirmed.");
    }
}