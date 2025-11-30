class Laptop
{
String Laptop_brand;
 int laptop_cost;
 String laptop_name;
 Laptop(String Laptop_brand, int laptop_cost, String laptop_name)
 {
this.Laptop_brand=Laptop_brand;
 this.laptop_cost=laptop_cost;
 this.laptop_name=laptop_name;
  }
  public static void main (String [] args)
{
Laptop M1 = new Laptop("HP", 50000, "MSI");
System.out.println(M1.Laptop_brand);
System.out.println(M1.laptop_cost);
System.out.println(M1.laptop_name);

}
}