package org.example;

import java.util.List;

public interface Subscriber {

    void signContract(String contractNumber);

    void openAccount(String phoneNumber, String tariff,
                     String operator, double initialBalance,
                     long trafficMb);

    void editProfile(String fullName, String email);

    String getCurrentInfo();

    double getBalance();

    long getRemainingTraffic();

    List<String> getUsageDetails();

    List<String> getPayments();

    void changeTariff(String tariff);

    void changeOperator(String operator);

    void topUp(double amount);

    void closeAccount();
}