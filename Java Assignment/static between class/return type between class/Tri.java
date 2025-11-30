class Triangle2
{
static double area()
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
  double x= Triangle2.area();
  System.out.println(x);
}
}



