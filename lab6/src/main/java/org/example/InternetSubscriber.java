package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// Интерфейс интернет-абонента
public interface InternetSubscriber extends Subscriber {

    void activateExtraTraffic(long trafficMb, double price);

    void disableInternetService();

    long getTotalInternetTraffic();
}

// Реализация интернет-абонента
class InternetClient extends MobileSubscriber
        implements InternetSubscriber {

    private static final Logger logger =
            LogManager.getLogger(InternetClient.class);

    private long totalInternetTraffic;
    private boolean internetEnabled = true;

    // Покупка дополнительного интернет-трафика
    @Override
    public void activateExtraTraffic(long trafficMb, double price) {

        checkAccountOpen();

        if (!internetEnabled) {
            throw new IllegalStateException(
                    "Internet service is disabled");
        }

        if (trafficMb <= 0) {
            throw new IllegalArgumentException(
                    "Traffic must be positive");
        }

        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException(
                    "Price must be positive and finite");
        }

        // Списание стоимости трафика
        chargeBalance(price);

        // Добавление трафика
        addTraffic(trafficMb);

        totalInternetTraffic += trafficMb;

        logger.info(
                "Activated extra traffic: {} MB for {} rub.",
                trafficMb, price
        );
    }

    // Отключение интернет-услуги
    @Override
    public void disableInternetService() {

        checkAccountOpen();

        internetEnabled = false;

        logger.info("Internet service disabled");
    }

    // Получение общего объёма купленного трафика
    @Override
    public long getTotalInternetTraffic() {

        checkAccountOpen();

        return totalInternetTraffic;
    }
}