class Trapezoid
{
 void area(int a,int b,int h)
{
double res= 0.5*(a+b)*h;
System.out.println(res);
}
}
class Trap
{
public static void main (String[] args)
{
   Trapezoid T1 =new Trapezoid();
   T1.area(2,3,4);
}
}



