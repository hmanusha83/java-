class Car
{
String car_model_name ;
 int car_cost;
 String car_type;
 Car(String a, int b, String c)
 {
car_model_name=a;
  car_cost=b;
  car_type=c;
  }
  public static void main (String [] args)
{
Car M1 = new Car("i20E",1000000, "petrol");
System.out.println(M1.car_model_name);
System.out.println(M1.car_cost);
System.out.println(M1.car_type);

}
}