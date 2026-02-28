package teme.w07_comparable.ex2_stock_market;

import java.time.LocalDate;
import java.util.*;

class StockMarket {
    private TreeSet<StockUpdate> stock = new TreeSet<>();

    void add(StockUpdate update) {
        stock.add(update);
    }

    List<StockUpdate> getUpdates(LocalDate from, LocalDate to) {
        List<StockUpdate> updates = new ArrayList<>();
        for (StockUpdate element : stock) {
            LocalDate lastUpdate = element.getLastUpdate();
            if (lastUpdate.compareTo(from) >= 0 && lastUpdate.compareTo(to) <= 0) {
                updates.add(element);
            }
        }
        return updates;
    }

    List<StockUpdate> getUpdates(LocalDate from, LocalDate to, String code) {
        List<StockUpdate> updates = getUpdates(from, to);
        Iterator<StockUpdate> iterator = updates.iterator();
        while (iterator.hasNext()) {
            StockUpdate stockUpdate = iterator.next();
            if (!stockUpdate.getCode().equals(code)) {
                iterator.remove();
            }
        }
        return updates;
    }

    Map<String, Double> getPrices(LocalDate date) {
        Map<String, Double> priceByCode = new HashMap<>();
        for (StockUpdate element : stock) {
            if (element.getLastUpdate().compareTo(date) <= 0) {
                priceByCode.put(element.getCode(), element.getPrice());
            }
        }
        return priceByCode;
    }

    double getPrice(LocalDate date, String code) {

        StockUpdate stockUpdate = null;
        for (StockUpdate element : stock) {
            if (element.getCode().equals(code) && element.getLastUpdate().compareTo(date) <= 0) {
                stockUpdate = element;
            }
        }
        return stockUpdate == null ? 0 : stockUpdate.getPrice();
    }
}
