
class Employee
{
private String Name="Amu";
public void setName(String Name)
{
this.Name=Name;

}
public String getName()
{
return Name;

}
}
 
public class Emp
 {
 public static void main (String[] args)
 {
Employee I = new  Employee();
 System.out.println(I.getName());
 I.setName("Anusha");
  System.out.println(I.getName());
}
}