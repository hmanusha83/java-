class Trapezoid
{
 double area()
{
int a=2;
int b=3;
int h=4;
double res= 0.5*(a+b)*h;
return res;
}
}
class Trap
{
public static void main (String[] args)
{
Trapezoid T1 = new Trapezoid();
  double X=T1.area();
 System.out.println(X);

}
}



