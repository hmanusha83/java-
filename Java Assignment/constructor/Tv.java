class Tv
{
String tv_brand ;
 int tv_cost;
 String tv_type;
 Tv(String a, int b, String c)
 {
  tv_brand=a;
  tv_cost=b;
  tv_type=c;
  }
  public static void main (String [] args)
{
Tv M1 = new Tv("LG", 50000, "LED");
System.out.println(M1.tv_brand);
System.out.println(M1. tv_cost);
System.out.println(M1.tv_type);

}
}