import java.util.Scanner;

class Name {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            // Print spaces
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            // Print stars with space
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println(); // New line
        }
    }
}
