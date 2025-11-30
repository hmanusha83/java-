import java.util.Scanner;

class Vowel1 {
    public static void main(String[] arg) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        String ch = Sc.next().toLowerCase(); 

        if (ch.equals("a") || ch.equals("e") || ch.equals("i") || ch.equals("o") || ch.equals("u")) {
            System.out.println(ch + " is a vowel");
        } else {
            System.out.println(ch + " is a consonant");
        }
    }
}
