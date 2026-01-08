public class Main {
    public static void main(String[] args) {
        int wysokosc = 7;

        for (int i = 1; i <= wysokosc; i++) {

            // spacje z lewej
            for (int j = 1; j <= wysokosc - i; j++) {
                System.out.print(" ");
            }

            // gwiazdki i wnętrze
            for (int k = 1; k <= 2 * i - 1; k++) {
                if (i == wysokosc || k == 1 || k == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
