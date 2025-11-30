class Triangle
{
double area()
{
int b=3;
int a=4;
double c= 0.5*(a*b);
return c;
}
}
class Tri
{

public static void main (String[] args)
{
Triangle T1 = new Triangle();	
  double x= T1.area();
  System.out.println(x);
}
}



