package teme.w05_oop2.ex1_complex;

import java.util.Objects;

class Complex {

    private double normalNumber;
    private double imaginaryNumber;

    Complex(double normalNumber, double imaginaryNumber) {
        this.normalNumber = normalNumber;
        this.imaginaryNumber = imaginaryNumber;
    }

    public double getNormalNumber() {
        return normalNumber;
    }

    public double getImaginaryNumber() {
        return imaginaryNumber;
    }

    public Complex add(Complex other) {
        double real = normalNumber + other.getNormalNumber();
        double img = imaginaryNumber + other.getImaginaryNumber();
        return new Complex(real, img);
    }

    public Complex negate() {
        double real = -this.normalNumber;
        double img = -this.imaginaryNumber;
        return new Complex(real, img);
    }

    public Complex multiply(Complex other) {
        double real = normalNumber * other.getNormalNumber() - imaginaryNumber * other.getImaginaryNumber();
        double img = normalNumber * other.getImaginaryNumber() + imaginaryNumber * other.getNormalNumber();
        return new Complex(real, img);
    }

    static Complex complex(double real, double imaginary) {
        return new Complex(real, imaginary);
    }

    @Override
    public boolean equals(Object other) {
        if (getClass() != other.getClass()) {
            return false;
        }
        Complex o = (Complex) other;
        return o.normalNumber == this.normalNumber && o.imaginaryNumber == this.imaginaryNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(normalNumber, imaginaryNumber);
    }

    @Override
    public String toString() {
        if (imaginaryNumber < 0) {
            return normalNumber + " " + imaginaryNumber + "i";
        }
        return normalNumber + " + " + imaginaryNumber + "i";
    }
}
