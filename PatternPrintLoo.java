import java.util.regex.Pattern;

public class PatternPrintLoo {
    public static void main(String[] args) {

//        Pattern:01
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

//          Pattern:02

            int r = 5;
            for (int i = r; i >= 1; i--) {
                for (int j = 1; j <= i; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }

//            Pattern:03
        int m = 5;
        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= m - i; j++) {
                System.out.print(" ");
            }

            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }

//        Pattern:04
        int s = 5;
        for (int i = 1; i <= s; i++) {
            for (int j = 1; j <= s - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print(k);
            }
            System.out.println();
        }

//        Pattern:05
        int l = 5;

        // Upper half
        for (int i = 1; i <= l; i++) {
            for (int j = 1; j <= l - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = l - 1; i >= 1; i--) {
            for (int j = 1; j <= l - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }

//        Pattern:06
        int q = 5;
        for (int i = 1; i <= q; i++) {
            for (int j = 1; j <= q; j++) {
                if (i == 1 || i == q || j == 1 || j == q) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }


    }
}
