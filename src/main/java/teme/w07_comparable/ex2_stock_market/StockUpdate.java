package teme.w07_comparable.ex2_stock_market;

import java.time.LocalDate;
import java.util.Objects;

class StockUpdate implements Comparable<StockUpdate> {

    private String code;
    private LocalDate lastUpdate;
    private double price;

    StockUpdate(String code, LocalDate lastUpdate, double price) {
        this.code = code;
        this.lastUpdate = lastUpdate;
        this.price = price;
    }

    public String getCode() {
        return code;
    }

    public LocalDate getLastUpdate() {
        return lastUpdate;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StockUpdate that = (StockUpdate) o;
        return Double.compare(that.price, price) == 0 &&
                Objects.equals(code, that.code) &&
                Objects.equals(lastUpdate, that.lastUpdate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, lastUpdate, price);
    }

    @Override
    public int compareTo(StockUpdate stockUpdate) {
        int result = this.lastUpdate.compareTo(stockUpdate.getLastUpdate());
        if (result != 0) {
            return result;
        }
        return this.code.compareTo(stockUpdate.getCode());
    }

    @Override
    public String toString() {
        return "StockUpdate{" +
                "code='" + code + '\'' +
                ", lastUpdate=" + lastUpdate +
                ", price=" + price +
                "}\n";
    }
}


