package h2;

public class H2_main {
    public static void main(String[] args) {

        int i = 6230;
        int j = 10;
        int k = 3;
        int min = 0;
        int max = 0;

        if (i < j) {
            min = i;
            max = j;
        } else {
            min = j;
            max = i;
        }
        if (k < min) {
            min = k;
        }
        if (k > max) {
            max = k;
        }
        System.out.println(max);
        System.out.println(min);

    }
}
