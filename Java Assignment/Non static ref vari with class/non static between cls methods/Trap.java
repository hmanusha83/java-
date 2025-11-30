class Trapezoid
{
 void area()
{
int a=2;
int b=3;
int h=4;
double res= 0.5*(a+b)*h;
System.out.println(res);
}
}
class Trap
{
public static void main (String[] args)
{
  Trapezoid T1= new Trapezoid();
  T1.area();
}
}



