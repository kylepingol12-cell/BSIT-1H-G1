import java.util.*;

public class HelloDOS {

    public static void main(String[] kyle) {

        int GLG[], a, b;
        int[] x, y;

        Scanner scanner = new Scanner(System.in);

        GLG = new int[5];
        GLG[0] = 5;
        GLG[1] = 10;
        GLG[2] = 15;
        GLG[3] = 20;
        GLG[4] = 25;

        for (a = 0; a < GLG.length; ++a) {
            System.out.println(GLG[a]);
        }

        System.out.println();

        x = new int[5];
        for (a = 0; a < x.length; ++a) {
            x[a] = a + 1;
        }

        for (a = 0; a < x.length; ++a) {
            System.out.println(x[a]);
        }

        System.out.println();

        y = new int[10];
        int count = 4;

        for (b = 0; b < y.length; ++b) {
            y[b] = count;
            count += 4;
        }

        for (b = 0; b < y.length; ++b) {
            System.out.println(y[b]);
        }
    }
}