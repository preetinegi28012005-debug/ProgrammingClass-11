public class ZeroOneSquare {
    public static void main(String[] args) {

        int n = 5;

        for(int i = 1; i <= n; i++) {        // rows
            for(int j = 1; j <= n; j++) {    // columns
                
                if(j % 2 == 1)
                    System.out.print("1 ");
                else
                    System.out.print("0 ");
            }
            System.out.println();
        }
    }
}
