package teme.w05_oop2.ex1_complex;
/**
 * Added just for running some manual tests for Complex class
 */
class ComplexManualTests {
    public static void main(String[] args) {

        //TODO: you may uncomment/run this once you fill in the contents of Complex class
//        Complex a1 = new Complex(1,2);
//        System.out.println(a1);
//        System.out.println(a1.getImaginaryNumber());
//        System.out.println(a1.getNormalNumber());
//        Complex a2 = new Complex(9,8);
//        System.out.println(a1.add(a2));
//        System.out.println();
//
//        System.out.println(a2.negate());
//        System.out.println(a1.add(a2.negate()));
//
//        System.out.println(new Complex(3,2).multiply(new Complex(1,4)));
//        System.out.println();


        Complex c1 = Complex.complex(1, 2);
        Complex c2 = Complex.complex(1, 2);


        //manual testing
        System.out.println("c1: " + c1 + ", c2: " + c2);
        System.out.println("!c1 = " + c1.negate());
        System.out.println("c1+c2 = " + c1.add(c2));
        System.out.println("c1*c2 = " + c1.multiply(c2));

        Complex c3 = Complex.complex(2, 4);
        Complex c4 = Complex.complex(2, 4);

        System.out.println("c3 = c4 ? " + c3.equals(c4));
        System.out.println("c2 = c4 ? " + c2.equals(c4));

    }
}
