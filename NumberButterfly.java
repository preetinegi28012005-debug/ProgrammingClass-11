public class NumberButterfly {
    public static void main(String[] args) {

        int n = 5;

        // Upper Half
        for(int i = 1; i <= n; i++) {

            // Left increasing numbers
            for(int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            // Spaces
            for(int j = 1; j <= 2*(n - i); j++) {
                System.out.print("  ");
            }

            // Right increasing numbers
            for(int j = n - i + 1; j <= n; j++) {
                System.out.print(j + " ");
            }

            System.out.println();
        }

        // Lower Half
        for(int i = n-1; i >= 1; i--) {

            // Left increasing numbers
            for(int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            // Spaces
            for(int j = 1; j <= 2*(n - i); j++) {
                System.out.print("  ");
            }

            // Right increasing numbers
            for(int j = n - i + 1; j <= n; j++) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }
}