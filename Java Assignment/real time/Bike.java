class Bike
{
static String bike_brand="R15";
static int bike_cost=300000;
 String bike_colour;
public static void main (String [] args)
{
System.out.println(bike_brand);
Bike B1 = new Bike();
B1.bike_colour="White";
System.out.println(B1.bike_colour);
System.out.println(bike_cost);
Bike B2 = new Bike();
B2.bike_colour="Black";
System.out.println(B2.bike_colour);
}
}