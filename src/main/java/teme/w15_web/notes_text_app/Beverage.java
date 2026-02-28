package teme.w15_web.notes_text_app;

public class Beverage {

     int size = 250;
    static boolean carbonated = false;
    static String ex = "acadea";
    static String ex2 = " pe bat";


    public static void main(String[] args) {
        SodaPop soda = new SodaPop();
        System.out.println( soda ); //1
        System.out.println(ex.concat(ex2));
    }
}

class SodaPop extends Beverage { //2

    public int getSize() {

        return size;
    }

    public String toString() {   //3
        return size + " " + carbonated; //4
    }
}
