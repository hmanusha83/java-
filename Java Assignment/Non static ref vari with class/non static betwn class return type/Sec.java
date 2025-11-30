class Sector
{
 double area()
{
double r=2;
double theetha=30;
double res= 0.5 * r*r * theetha;
return res;
}
}
class Sec
{
public static void main (String[] args)
{
Sector S1 = new Sector();
  double V=S1.area();
  System.out.println(V);

}
}



