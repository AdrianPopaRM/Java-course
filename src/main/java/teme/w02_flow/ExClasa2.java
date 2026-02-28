package teme.w02_flow;

public class ExClasa2 {
    public static void main(String[] args) {
        int start = 3;
        int stop = 15;
        int pas = 2;
        for (int i = start; i <= stop; i += pas) {
            System.out.println(i);
        }

        int j = start;
        while (true) {
            System.out.println(j);
            if (j > stop) {
                break;
            }
            j += pas;
        }
    }
}
