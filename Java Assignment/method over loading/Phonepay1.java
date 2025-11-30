class Phonepay
{
 void send(String text)
{
System.out.println("Sending text");
}
 void send(int cash)
{
System.out.println("Sending cash");
}
}

class Phonepay1
{
public static void main(String[] args)
{
Phonepay P1 = new Phonepay();
P1.send(1233);
P1.send("Hello");

}
}