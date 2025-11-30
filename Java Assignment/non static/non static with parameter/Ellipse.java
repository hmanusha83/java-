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
  new Ellipse().area(2, 3);
}
}



