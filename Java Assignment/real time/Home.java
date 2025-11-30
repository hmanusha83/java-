class Home
{
static String home_name="my home";
static int home_cost=10000000;
 String home_colour;
public static void main (String [] args)
{
System.out.println(home_name);
Home H1 = new Home();
H1.home_colour="white";
System.out.println(H1.home_colour);
System.out.println(home_cost);
Home H2 = new Home();
H2.home_colour="lavender";
System.out.println(H2.home_colour);
}
}