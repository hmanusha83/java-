import java.util.Scanner;

class SimpleInterest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal amount (P): ");
        float principal = sc.nextFloat();

        System.out.print("Enter Rate of Interest (R): ");
        float rate = sc.nextFloat();

        System.out.print("Enter Time in years (T): ");
        float time = sc.nextFloat();

        float simpleInterest = (principal * rate * time) / 100;

        System.out.println("Simple Interest = " + simpleInterest);
    }
}
