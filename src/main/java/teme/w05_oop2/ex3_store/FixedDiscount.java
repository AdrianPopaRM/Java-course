package teme.w05_oop2.ex3_store;

public class FixedDiscount implements Discount {
    private double fixedAmount;

    public FixedDiscount(double fixedAmount) {
        this.fixedAmount = fixedAmount;
    }

    @Override
    public double computePriceAfterDiscount() {

        return fixedAmount;
    }

    @Override
    public String toString() {
        return "FixedDiscount{" +
                "fixedAmount=" + fixedAmount +
                '}';
    }
}
