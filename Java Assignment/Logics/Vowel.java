import java.util.Scanner;
class Vowel
{
public static void main(String[] arg)
{
Scanner Sc = new Scanner(System.in);
String ch = Sc.next();

if (ch.equals"a"|| ch=="e"|| ch=="i"|| ch=="o" || ch=="u")
	{
System.out.println( ch + "character is vowel");
	}
else
	{

System.out.println(   "character is consonants");
}
}
}