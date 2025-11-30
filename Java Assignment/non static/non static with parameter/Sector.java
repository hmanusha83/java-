class Sector
{
 void area(double r, double theetha)
{

double res= 0.5 * r*r * theetha;
System.out.println(res);
}
public static void main (String[] args)
{
  new Sector().area(5, 30);
}
}



