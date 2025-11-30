import java.util.Scanner;

class Senior {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age >= 60) {
            System.out.println("You are eligible for senior citizenship.");
        } else {
            System.out.println("You are NOT eligible for senior citizenship.");
        }
    }
}
