import java.util.Scanner;
class Larger
{
public static void main(String[] arg)
{
Scanner Sc = new Scanner(System.in);
int a = Sc.nextInt();
int b = Sc.nextInt();
int c = Sc.nextInt();


if (a>b && a>c)
	{
System.out.println(a+  " is larger");
	}
else if (b>c)
	{

System.out.println(b +" is larger");
}
else 
	{

System.out.println(c+ " is larger");
}
}
}