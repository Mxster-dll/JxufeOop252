import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        Integer i1 = 1, i2 = 1;
        System.out.println(i1 == i2);

        Integer i3 = 10000, i4 = 10000;
        System.out.println(i3 == i4);

        System.out.println(Arrays.toString(new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 }));
    }
}