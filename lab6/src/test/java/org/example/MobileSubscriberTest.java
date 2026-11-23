package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class MobileSubscriberTest {

    private MobileSubscriber createSubscriber() {

        MobileSubscriber subscriber = new MobileSubscriber();

        subscriber.signContract("TEST-001");

        subscriber.openAccount(
                "+31612345678",
                "Standard",
                "MobileOperator",
                1000,
                5000
        );

        return subscriber;
    }

    @Test
    public void testSignContractAndOpenAccount() {

        MobileSubscriber subscriber = createSubscriber();

        Assert.assertTrue(subscriber.isAccountOpen());

        Assert.assertEquals(
                subscriber.getPhoneNumber(),
                "+31612345678"
        );
    }

    @Test
    public void testTopUp() {

        MobileSubscriber subscriber = createSubscriber();

        subscriber.topUp(500);

        Assert.assertEquals(
                subscriber.getBalance(),
                1500.0,
                0.001
        );
    }

    @Test
    public void testChangeTariff() {

        MobileSubscriber subscriber = createSubscriber();

        subscriber.changeTariff("Premium");

        Assert.assertEquals(
                subscriber.getTariff(),
                "Premium"
        );
    }

    @Test
    public void testChangeOperator() {

        MobileSubscriber subscriber = createSubscriber();

        subscriber.changeOperator("NewOperator");

        Assert.assertEquals(
                subscriber.getOperator(),
                "NewOperator"
        );
    }

    @Test
    public void testPaymentHistory() {

        MobileSubscriber subscriber = createSubscriber();

        subscriber.topUp(500);

        Assert.assertEquals(
                subscriber.getPayments().size(),
                1
        );
    }

    @Test
    public void testUsageDetails() {

        MobileSubscriber subscriber = createSubscriber();

        subscriber.addUsageDetail("Call: 10 minutes");

        Assert.assertEquals(
                subscriber.getUsageDetails().size(),
                1
        );
    }

    @Test
    public void testInvalidTopUp() {

        MobileSubscriber subscriber = createSubscriber();

        Assert.expectThrows(
                IllegalArgumentException.class,
                () -> subscriber.topUp(-100)
        );
    }

    @Test
    public void testCloseAccount() {

        MobileSubscriber subscriber = createSubscriber();

        subscriber.closeAccount();

        Assert.assertFalse(subscriber.isAccountOpen());

        Assert.expectThrows(
                IllegalStateException.class,
                subscriber::getBalance
        );
    }

    @Test
    public void testInternetSubscriber() {

        InternetClient subscriber = new InternetClient();

        subscriber.signContract("INTERNET-001");

        subscriber.openAccount(
                "+31612345679",
                "Internet Premium",
                "MobileOperator",
                1000,
                5000
        );

        subscriber.activateExtraTraffic(2000, 300);

        Assert.assertEquals(
                subscriber.getBalance(),
                700.0,
                0.001
        );

        Assert.assertEquals(
                subscriber.getRemainingTraffic(),
                7000L
        );

        Assert.assertEquals(
                subscriber.getTotalInternetTraffic(),
                2000L
        );
    }

    @Test
    public void testInsufficientBalanceForInternetTraffic() {

        InternetClient subscriber = new InternetClient();

        subscriber.signContract("INTERNET-002");

        subscriber.openAccount(
                "+31612345679",
                "Internet",
                "MobileOperator",
                100,
                1000
        );

        Assert.expectThrows(
                IllegalStateException.class,
                () -> subscriber.activateExtraTraffic(500, 300)
        );
    }

    @Test
    public void testDisableInternetService() {

        InternetClient subscriber = new InternetClient();

        subscriber.signContract("INTERNET-003");

        subscriber.openAccount(
                "+31612345679",
                "Internet",
                "MobileOperator",
                1000,
                5000
        );

        subscriber.disableInternetService();

        Assert.expectThrows(
                IllegalStateException.class,
                () -> subscriber.activateExtraTraffic(1000, 100)
        );
    }


    @Test
    public void testCorporateSubscriber() {

        CorporateClient subscriber = new CorporateClient();

        subscriber.signContract("CORP-001");

        subscriber.openAccount(
                "+31612345670",
                "Business",
                "MobileOperator",
                5000,
                20000
        );

        subscriber.addEmployeeNumber("+31612345671");
        subscriber.addEmployeeNumber("+31612345672");

        subscriber.recordCorporateExpense(500);

        Assert.assertEquals(
                subscriber.getEmployeeNumbers().size(),
                2
        );

        Assert.assertEquals(
                subscriber.getCorporateExpenses(),
                500.0,
                0.001
        );

        Assert.assertEquals(
                subscriber.getBalance(),
                4500.0,
                0.001
        );
    }

    // Проверка удаления корпоративного номера
    @Test
    public void testRemoveEmployeeNumber() {

        CorporateClient subscriber = new CorporateClient();

        subscriber.signContract("CORP-002");

        subscriber.openAccount(
                "+31612345670",
                "Business",
                "MobileOperator",
                5000,
                20000
        );

        subscriber.addEmployeeNumber("+31612345671");

        subscriber.removeEmployeeNumber("+31612345671");

        Assert.assertEquals(
                subscriber.getEmployeeNumbers().size(),
                0
        );
    }

    @Test
    public void testDuplicateEmployeeNumber() {

        CorporateClient subscriber = new CorporateClient();

        subscriber.signContract("CORP-003");

        subscriber.openAccount(
                "+31612345670",
                "Business",
                "MobileOperator",
                5000,
                20000
        );

        subscriber.addEmployeeNumber("+31612345671");

        Assert.expectThrows(
                IllegalArgumentException.class,
                () -> subscriber.addEmployeeNumber("+31612345671")
        );
    }
}