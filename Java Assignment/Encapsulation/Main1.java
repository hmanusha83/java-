
class Instagram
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
 
public class Main1
 {
 public static void main (String[] args)
 {
 Instagram I = new Instagram();
 System.out.println(I.getpwd());
 I.setpwd("Anusha");
  System.out.println(I.getpwd());
}
}