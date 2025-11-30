class Home
{
String Home_name;
 int Home_cost;
 String Home_color;
 Home(String a, int b, String c)
 {
Home_name=a;
 Home_cost=b;
 Home_color=c;
  }
  public static void main (String [] args)
{
Home M1 = new Home("My home", 5000000, "lavender");
System.out.println(M1.Home_name);
System.out.println(M1.Home_cost);
System.out.println(M1.Home_color);

}
}