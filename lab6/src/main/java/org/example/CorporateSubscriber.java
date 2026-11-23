package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

public interface CorporateSubscriber extends Subscriber {

    void addEmployeeNumber(String phoneNumber);

    void removeEmployeeNumber(String phoneNumber);

    void recordCorporateExpense(double amount);

    double getCorporateExpenses();
}

class CorporateClient extends MobileSubscriber
        implements CorporateSubscriber {

    private static final Logger logger =
            LogManager.getLogger(CorporateClient.class);

    private final List<String> employeeNumbers = new ArrayList<>();

    private double corporateExpenses;

    @Override
    public void addEmployeeNumber(String phoneNumber) {

        checkAccountOpen();

        if (phoneNumber == null ||
                !phoneNumber.matches("\\+?[0-9]{10,15}")) {
            throw new IllegalArgumentException(
                    "Invalid employee phone number");
        }

        if (employeeNumbers.contains(phoneNumber)) {
            throw new IllegalArgumentException(
                    "This number already exists");
        }

        employeeNumbers.add(phoneNumber);

        logger.info("Employee number added: {}", phoneNumber);
    }

    @Override
    public void removeEmployeeNumber(String phoneNumber) {

        checkAccountOpen();

        if (!employeeNumbers.remove(phoneNumber)) {
            throw new IllegalArgumentException(
                    "Employee number not found");
        }

        logger.info("Employee number removed: {}", phoneNumber);
    }

    @Override
    public void recordCorporateExpense(double amount) {

        checkAccountOpen();

        chargeBalance(amount);

        corporateExpenses += amount;

        logger.info("Corporate expense recorded: {}", amount);
    }

    @Override
    public double getCorporateExpenses() {

        checkAccountOpen();

        return corporateExpenses;
    }

    public List<String> getEmployeeNumbers() {

        checkAccountOpen();

        return List.copyOf(employeeNumbers);
    }
}