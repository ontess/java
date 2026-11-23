package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MobileSubscriber implements Subscriber {

    private static final Logger logger =
            LogManager.getLogger(MobileSubscriber.class);

    private String contractNumber;
    private String phoneNumber;
    private String fullName;
    private String email;
    private String tariff;
    private String operator;

    private double balance;
    private long remainingTraffic;

    private boolean contractSigned;
    private boolean accountOpen;

    private final List<String> payments = new ArrayList<>();
    private final List<String> usageDetails = new ArrayList<>();

    @Override
    public void signContract(String contractNumber) {

        if (contractNumber == null || contractNumber.isBlank()) {
            throw new IllegalArgumentException(
                    "Contract number must not be empty");
        }

        if (contractSigned) {
            throw new IllegalStateException(
                    "Contract has already been signed");
        }

        this.contractNumber = contractNumber;
        contractSigned = true;

        logger.info("Contract signed: {}", contractNumber);
    }

    @Override
    public void openAccount(String phoneNumber, String tariff,
                            String operator, double initialBalance,
                            long trafficMb) {

        if (!contractSigned) {
            throw new IllegalStateException(
                    "Sign contract before opening an account");
        }

        if (accountOpen) {
            throw new IllegalStateException(
                    "Account is already open");
        }

        if (phoneNumber == null ||
                !phoneNumber.matches("\\+?[0-9]{10,15}")) {
            throw new IllegalArgumentException(
                    "Invalid phone number");
        }

        if (tariff == null || tariff.isBlank()) {
            throw new IllegalArgumentException("Invalid tariff");
        }

        if (operator == null || operator.isBlank()) {
            throw new IllegalArgumentException("Invalid operator");
        }

        if (!Double.isFinite(initialBalance) || initialBalance < 0) {
            throw new IllegalArgumentException("Invalid balance");
        }

        if (trafficMb < 0) {
            throw new IllegalArgumentException("Invalid traffic");
        }

        this.phoneNumber = phoneNumber;
        this.tariff = tariff;
        this.operator = operator;
        this.balance = initialBalance;
        this.remainingTraffic = trafficMb;

        accountOpen = true;

        logger.info("Account opened for number {}", phoneNumber);
    }

    @Override
    public void editProfile(String fullName, String email) {

        checkAccountOpen();

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Invalid email");
        }

        this.fullName = fullName;
        this.email = email;

        logger.info("Subscriber profile updated: {}", phoneNumber);
    }

    @Override
    public String getCurrentInfo() {

        checkAccountOpen();

        return "Contract: " + contractNumber +
                "\nPhone: " + phoneNumber +
                "\nName: " + fullName +
                "\nEmail: " + email +
                "\nOperator: " + operator +
                "\nTariff: " + tariff +
                "\nBalance: " + balance + " rub." +
                "\nRemaining traffic: " + remainingTraffic + " MB";
    }

    @Override
    public double getBalance() {
        checkAccountOpen();
        return balance;
    }

    @Override
    public long getRemainingTraffic() {
        checkAccountOpen();
        return remainingTraffic;
    }

    @Override
    public List<String> getUsageDetails() {
        checkAccountOpen();
        return List.copyOf(usageDetails);
    }

    @Override
    public List<String> getPayments() {
        checkAccountOpen();
        return List.copyOf(payments);
    }

    @Override
    public void changeTariff(String tariff) {

        checkAccountOpen();

        if (tariff == null || tariff.isBlank()) {
            throw new IllegalArgumentException("Invalid tariff");
        }

        this.tariff = tariff;

        logger.info("Tariff changed to {}", tariff);
    }

    @Override
    public void changeOperator(String operator) {

        checkAccountOpen();

        if (operator == null || operator.isBlank()) {
            throw new IllegalArgumentException("Invalid operator");
        }

        this.operator = operator;

        logger.info("Operator changed to {}", operator);
    }

    @Override
    public void topUp(double amount) {

        checkAccountOpen();

        if (!Double.isFinite(amount) || amount <= 0) {
            logger.warn("Invalid top-up amount: {}", amount);

            throw new IllegalArgumentException(
                    "Top-up amount must be positive and finite");
        }

        balance += amount;

        payments.add(
                LocalDateTime.now() +
                        " | Top-up: " + amount + " rub."
        );

        logger.info("Balance topped up by {} rub.", amount);
    }

    @Override
    public void closeAccount() {

        checkAccountOpen();

        accountOpen = false;

        logger.info("Account closed: {}", phoneNumber);
    }

    public void addUsageDetail(String detail) {

        checkAccountOpen();

        if (detail == null || detail.isBlank()) {
            throw new IllegalArgumentException("Invalid detail");
        }

        usageDetails.add(
                LocalDateTime.now() + " | " + detail
        );

        logger.info("Usage detail added for {}", phoneNumber);
    }

    protected void chargeBalance(double amount) {

        checkAccountOpen();

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Charge amount must be positive and finite");
        }

        if (balance < amount) {
            throw new IllegalStateException(
                    "Not enough money on balance");
        }

        balance -= amount;

        payments.add(
                LocalDateTime.now() +
                        " | Charge: " + amount + " rub."
        );

        logger.info("Charged {} rub.", amount);
    }

    protected void addTraffic(long trafficMb) {

        checkAccountOpen();

        if (trafficMb <= 0) {
            throw new IllegalArgumentException(
                    "Traffic must be positive");
        }

        remainingTraffic += trafficMb;

        logger.info("Added {} MB of traffic", trafficMb);
    }

    protected void checkAccountOpen() {

        if (!accountOpen) {
            throw new IllegalStateException(
                    "Account is closed or has not been opened");
        }
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getTariff() {
        return tariff;
    }

    public String getOperator() {
        return operator;
    }

    public boolean isAccountOpen() {
        return accountOpen;
    }
}