import java.util.Scanner;
class Divisible
{
public static void main(String[] arg)
{
Scanner Sc = new Scanner(System.in);
int a = Sc.nextInt();
if (a%5==0 && a%11==0)
	{
System.out.println(a + "the number is divisible ");
	}
else
	{

System.out.println(a + "the number is not  divisible");
}
}
}