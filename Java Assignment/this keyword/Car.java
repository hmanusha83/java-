class Car
{
String car_model_name ;
 int car_cost;
 String car_type;
 Car(String car_model_name, int car_cost , String car_type )
 {
 this.car_model_name=car_model_name;
  this.car_cost=car_cost;
  this.car_type= car_type;
  }
  public static void main (String [] args)
{
Car M1 = new Car("i20E",1000000, "petrol");
System.out.println(M1.car_model_name);
System.out.println(M1.car_cost);
System.out.println(M1.car_type);

}
}