
class Whattsapp
{
private String pwd="Amu";
public void setpwd(String pwd)
{
this.pwd=pwd;

}
public String getpwd()
{
return pwd;

}
}
 
public class Wa1
 {
 public static void main (String[] args)
 {
 Whattsapp I = new  Whattsapp();
 System.out.println(I.getpwd());
 I.setpwd("Anusha");
  System.out.println(I.getpwd());
}
}