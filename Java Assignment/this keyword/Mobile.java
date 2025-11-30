class Mobile
{
String mobile_model_name ;
 int mobile_cost;
 String mobile_colour;
 Mobile(String mobile_model_name, int mobile_cost, String mobile_colour)
 {
this.mobile_model_name=mobile_model_name;
  this.mobile_cost=mobile_cost;
  this.mobile_colour=mobile_colour;
  }
  public static void main (String [] args)
{
Mobile M1 = new Mobile("APPLE",100000, "white");
System.out.println(M1.mobile_model_name);
System.out.println(M1.mobile_cost);
System.out.println(M1.mobile_colour);

}
}