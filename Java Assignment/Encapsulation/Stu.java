
class Student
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
 
public class Stu
 {
 public static void main (String[] args)
 {
Student I = new  Student();
 System.out.println(I.getName());
 I.setName("Anusha");
  System.out.println(I.getName());
}
}