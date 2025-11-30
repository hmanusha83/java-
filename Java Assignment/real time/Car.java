class Car
{
static String car_model_name="i20";
static int car_cost=500000;
 String car_type;
public static void main (String [] args)
{
System.out.println(car_model_name);
Car C1 = new Car();
C1.car_type= "petrol";
System.out.println(C1.car_type);
System.out.println(car_cost);
Car C2 = new Car();
C2.car_type= "diesel";
System.out.println(C2.car_type);
}
}