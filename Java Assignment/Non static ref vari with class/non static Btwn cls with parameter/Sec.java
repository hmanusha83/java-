class Sector
{
 void area(double r, double theetha)
{

double res= 0.5 * r*r * theetha;
System.out.println(res);
}
}
class Sec
{
public static void main (String[] args)
{
  Sector S1=new Sector();
  S1.area(5, 30);
}
}



