import java.util.Scanner;

class Stringorder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many strings: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // We store all strings in one big variable (with newline)
        String all = "";

        // taking n strings
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter string " + i + ": ");
            String s = sc.nextLine();
            all = all + s + "\n";   // store each string in new line
        }

        // Print in same order
        System.out.println("\nStrings in same order:");
        System.out.print(all);

        // Print in reverse order
        System.out.println("\nStrings in reverse order:");
        reversePrint(all, n);
    }

    // Function to print reverse order without array
    public static void reversePrint(String all, int count) {
        int end = all.length() - 1;

        for (int i = count; i > 0; i--) {
            // find last newline
            int lastNewLine = all.lastIndexOf("\n", end);

            // find second last newline
            int secondLast = all.lastIndexOf("\n", lastNewLine - 1);

            // print line
            System.out.println(all.substring(secondLast + 1, lastNewLine));

            // update end
            end = secondLast;
        }
    }
}
