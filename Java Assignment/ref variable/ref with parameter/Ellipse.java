class Ellipse
{
 void area(int a,int b)
{
final double pi=3.142;
double res= pi * a*b;
System.out.println(res);
}
public static void main (String[] args)
{
Ellipse E1 = new Ellipse();
E1.area(5, 3);
}
}



