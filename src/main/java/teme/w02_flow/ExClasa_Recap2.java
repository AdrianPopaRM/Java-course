package teme.w02_flow;

public class ExClasa_Recap2 {

    static void semn(double n) {
        if (n < 0) {
            System.out.println("numarul " + n + " este negativ");
        } else if (n > 0) {
            System.out.println("numarul " + n + " este pozitiv");
        } else {
            System.out.println("numarul " + n + " este zero");
        }
    }

    static void semn2(double n) {
        String mesajNegativSauZero = (n < 0) ? "negativ" : "zero";
        String mesajFinal = (n > 0) ? "pozitiv" : mesajNegativSauZero;
        System.out.println(mesajFinal);
    }

    public static void main(String[] args) {
        semn(-6.5);
        semn(0);
        semn(3.7);
    }
}
