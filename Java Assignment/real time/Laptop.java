class Laptop
{
static String Laptop_brand="HP";
 int Laptop_cost;
 String Laptop_name;
public static void main (String [] args)
{
System.out.println(Laptop_brand);
Laptop L1 = new Laptop();
L1.Laptop_name= "mac";
System.out.println(L1.Laptop_name);
Laptop L2 = new Laptop();
L2.Laptop_cost= 50000;
System.out.println(L2.Laptop_cost);
}
}