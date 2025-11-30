
class ATM
{
private int pin=2134;
public void setpin(int pin)
{
this.pin=pin;

}
public int getpin()
{
return pin;

}
}
 
public class Main2
 {
 public static void main (String[] args)
 {
 ATM A = new ATM();
 System.out.println(A.getpin());
 A.setpin(9071);
  System.out.println(A.getpin());
}
}