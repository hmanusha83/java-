class Bike
{
String bike_brand ;
 int bike_cost;
 String bike_color;
 Bike(String bike_brand, int bike_cost , String bike_color)
 {
 this.bike_brand=bike_brand;
 this.bike_cost=bike_cost;
 this.bike_color=bike_color;
  }
  public static void main (String [] args)
{
Bike M1 = new Bike("R15", 500000, "white");
System.out.println(M1.bike_brand);
System.out.println(M1.bike_cost);
System.out.println(M1.bike_color);

}
}