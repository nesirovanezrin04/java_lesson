package Services;

import Exception.InvalidValueException;

public class MoneyTransferService {

    public void transfer(double amount) throws InvalidValueException {
    	if (amount<0) {
    		 throw new InvalidValueException("Transfer cannot be negative number:" +amount);
         }
        if (amount < 1 || amount > 2000) {
            throw new InvalidValueException("Invalid transfer amount: " + amount +
                    ". Transfer must be between 1 and 2000 AZN.Amount is invalid");
        }

        System.out.println("Successfully transferred " + amount + " AZN to the target card.");
    }
}
