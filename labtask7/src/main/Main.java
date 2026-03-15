package main;

import Exception.InvalidValueException;
import Services.MoneyTransferService;

public class Main {
    public static void main(String[] args) {
        MoneyTransferService service = new MoneyTransferService();

        try {
            service.transfer(2500);
        } catch (InvalidValueException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
        System.out.println("continue");
    }
}
