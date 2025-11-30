class Home
{
String Home_name;
 int Home_cost;
 String Home_color;
 Home(String Home_name, int  Home_cost, String  Home_color)
 {
this.Home_name=Home_name;
 this.Home_cost= Home_cost;
 this.Home_color= Home_color;
  }
  public static void main (String [] args)
{
Home M1 = new Home("My home", 5000000, "lavender");
System.out.println(M1.Home_name);
System.out.println(M1.Home_cost);
System.out.println(M1.Home_color);

}
}