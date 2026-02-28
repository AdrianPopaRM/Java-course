package teme.w02_flow;

import teme.util.TimeUtil;

class Ex2_FirstPowerAbove {

    static double firstPowerAbove(double base, double limit) {
        //TODO
        //cu functia Math.pow
       /* double powerValue = 0;
        for (int i = 0; i < Integer.MAX_VALUE; i++) {
            powerValue = Math.pow(base, i);
            if (powerValue > limit) {
                return powerValue;
            }
        }
        return -1; */

        //fara functia Math.pow
        double powerValue = 1;
        while (true) {
            while (powerValue <= limit) {
                powerValue *= base;
            }
            return powerValue;
        }
    }

    public static void main(String[] args) {
        System.out.println(firstPowerAbove(2, 31.9)); //=> 32,   as: 2^5   = 32   > 30
        System.out.println(firstPowerAbove(2, 32));   //=> 64,   as: 2^6   = 64   > 32
        System.out.println(firstPowerAbove(2, 1000)); //=> 1024, as: 2^10  = 1024 > 1000
        System.out.println(firstPowerAbove(7, 0.1));  //=> 1,    as: 7^0   = 1    > 0.1
        System.out.println(firstPowerAbove(1.5, 2));  //=> 2.25, as: 1.5^2 = 2.25 > 2

        System.out.println(firstPowerAbove(1.0625, 1.5));  //=> 1.5286306776106358 = 1.0625^7
        System.out.println(firstPowerAbove(1.0625, 2));    //=> 2.0698899917795224 = 1.0625^12
        System.out.println(firstPowerAbove(1.0625, 1000)); //=> 1003.4575717500735 = 1.0625^114

        //also check time/efficiency (you may copy this code and test multiple versions of your function!)
        TimeUtil.timeIt("firstPowerAbove (1.000001, 1_000_000_000)", () ->
                System.out.printf("\nresult: %f (expected: 1000000799.717484)\n", firstPowerAbove(1.000001, 1_000_000_000)));

        System.out.println("\nGeneral time scale: <50ms -> Super fast!;  50-300ms -> Fast;  300-1000ms -> Kind of slow;  >1sec = Too slow...");
    }
}
