package teme.w05_oop2.ex3_store;

public class PercentageDiscount implements Discount {

    private double percentDisc;

    public PercentageDiscount(double percentDisc) {
        this.percentDisc = percentDisc;
    }

    @Override
    public double computePriceAfterDiscount() {
        return percentDisc / 100;
    }

    @Override
    public String toString() {
        return "PercentageDiscount{" +
                "percentDisc=" + percentDisc +
                '}';
    }
}
