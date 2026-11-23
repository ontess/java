//2. Абонент мобильного оператора. Возможности: оформить договор;
// открыть счет и номер; редактировать учетную запись абонента;
// получить всю актуальную информацию по номеру абонента;
// проверить состояние баланса и остаток трафика;
// просмотреть детализацию и информацию о платежах; сменить тарифный план, оператора; пополнить счет;
// закрыть счет и номер.
// Добавить специализированные методы для Учетной записи интернет и корпоративного абонента.
package org.example;

public class Main {

    public static void main(String[] args) {


        MobileSubscriber subscriber = new MobileSubscriber();

        subscriber.signContract("CONTRACT-001");

        subscriber.openAccount(
                "+31612345678",
                "Standard",
                "MobileOperator",
                1000,
                5000
        );

        subscriber.editProfile(
                "Ivan Ivanov",
                "ivan@example.com"
        );

        subscriber.topUp(500);

        subscriber.changeTariff("Premium");

        subscriber.addUsageDetail("Call: 10 minutes");

        System.out.println("========== ORDINARY SUBSCRIBER ==========");
        System.out.println(subscriber.getCurrentInfo());

        System.out.println("\nPayments:");

        subscriber.getPayments().forEach(System.out::println);

        System.out.println("\nUsage details:");

        subscriber.getUsageDetails().forEach(System.out::println);


        // Интернет-абонент
        InternetClient internetClient = new InternetClient();

        internetClient.signContract("CONTRACT-002");

        internetClient.openAccount(
                "+31612345679",
                "Internet Premium",
                "MobileOperator",
                2000,
                10000
        );

        internetClient.editProfile(
                "Petr Petrov",
                "petr@example.com"
        );

        internetClient.activateExtraTraffic(5000, 300);

        System.out.println("\n========== INTERNET SUBSCRIBER ==========");
        System.out.println(internetClient.getCurrentInfo());

        System.out.println(
                "Purchased traffic: " +
                        internetClient.getTotalInternetTraffic() +
                        " MB"
        );


        // Корпоративный абонент
        CorporateClient corporateClient = new CorporateClient();

        corporateClient.signContract("CONTRACT-003");

        corporateClient.openAccount(
                "+31612345670",
                "Business",
                "MobileOperator",
                5000,
                20000
        );

        corporateClient.editProfile(
                "Company Account",
                "company@example.com"
        );

        corporateClient.addEmployeeNumber("+31612345671");
        corporateClient.addEmployeeNumber("+31612345672");

        corporateClient.recordCorporateExpense(500);

        System.out.println("\n========== CORPORATE SUBSCRIBER ==========");
        System.out.println(corporateClient.getCurrentInfo());

        System.out.println(
                "Employee numbers: " +
                        corporateClient.getEmployeeNumbers()
        );

        System.out.println(
                "Corporate expenses: " +
                        corporateClient.getCorporateExpenses() +
                        " rub."
        );
    }
}