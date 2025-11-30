class Mobile
{
String mobile_model_name ;
 int mobile_cost;
 String mobile_colour;
 Mobile(String a, int b, String c)
 {
mobile_model_name=a;
  mobile_cost=b;
  mobile_colour=c;
  }
  public static void main (String [] args)
{
Mobile M1 = new Mobile("APPLE",100000, "white");
System.out.println(M1.mobile_model_name);
System.out.println(M1.mobile_cost);
System.out.println(M1.mobile_colour);

}
}