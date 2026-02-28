package teme.w02_flow;

class Ex3_FinancialSimulation {

    static int simulate(double initial, double interestPct, double target) {

        System.out.printf("\nSimulation started, with parameters: initial: %.2f, interest: %.2f%%, target: %.2f\n",
                initial, interestPct, target);

        //TODO: compute and return right result (may also print details for each passing year if you want to)

        String formatInitial = String.format("%.2f", initial);
        String formatInterest = String.format("%.2f", interestPct);

        double calculatedValue = initial;
        double calculatedRate = interestPct / 100;
        int i = 0;


        if (initial >= target) {
            System.out.println("Your target is equal or lower than your initial deposit!");
            return 0;
        }

        while (calculatedValue < target) {
            i++;
            calculatedValue = calculatedValue + calculatedValue * calculatedRate;

            String formatValue = String.format("%.2f", calculatedValue);

            System.out.println("Year " + i + ": amount: " + formatInitial + ", interest: " +
                    formatInterest + "=> total amount: " + formatValue);
        }
        System.out.println("You can happily retire in: " + i + " years!");
        return i;
    }

    public static void main(String[] args) {
        simulate(1000, 10, 900);
        simulate(1000, 10, 1000);
        simulate(1000, 10, 1100);
        simulate(1000, 10, 1600);

        simulate(1000, 2.5, 1500);
        simulate(1000, 0.1, 1500);
    }
}
