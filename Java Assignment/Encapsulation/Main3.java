
class Balance
{
private int balance;
public void setbalance(int balance)
{
this.balance=balance;

}
public int getbalance()
{
return balance;

}
}
 
public class Main3
 {
 public static void main (String[] args)
 {
 Balance A = new Balance();
 System.out.println(A.getbalance());
 A.setbalance(9071);
  System.out.println(A.getbalance());
}
}