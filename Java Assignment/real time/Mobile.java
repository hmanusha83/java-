class Mobile
{
static String mobile_model_name="APPLE";
static int mobile_cost=50000;
 String mobile_colour;
public static void main (String [] args)
{
System.out.println("mobile_model_name"+ mobile_model_name);
Mobile M1 = new Mobile();
M1.mobile_colour= "red";
System.out.println(M1.mobile_colour);
System.out.println("mobile_cost"+ mobile_cost);
Mobile M2 = new Mobile();
M2.mobile_colour= "Yellow";
System.out.println(M2.mobile_colour);
}
}