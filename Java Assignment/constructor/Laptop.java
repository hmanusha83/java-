class Laptop
{
String Laptop_brand;
 int laptop_cost;
 String laptop_name;
 Laptop(String a, int b, String c)
 {
Laptop_brand=a;
 laptop_cost=b;
 laptop_name=c;
  }
  public static void main (String [] args)
{
Laptop M1 = new Laptop("HP", 50000, "MSI");
System.out.println(M1.Laptop_brand);
System.out.println(M1.laptop_cost);
System.out.println(M1.laptop_name);

}
}