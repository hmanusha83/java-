class BookmyShow
{
 void book(String ticket)
{
System.out.println("booking ticket");
}
 void book(int cash)
{
System.out.println("ticket cost");
}
}

class Bookmyshow1
{
public static void main(String[] args)
{
BookmyShow B1 = new BookmyShow();
B1.book(1233);
B1.book("Kantara");

}
}