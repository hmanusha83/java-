class Bike
{
String bike_brand ;
 int bike_cost;
 String bike_color;
 Bike(String a, int b, String c)
 {
 bike_brand=a;
 bike_cost=b;
 bike_color=c;
  }
  public static void main (String [] args)
{
Bike M1 = new Bike("R15", 500000, "white");
System.out.println(M1.bike_brand);
System.out.println(M1.bike_cost);
System.out.println(M1.bike_color);

}
}