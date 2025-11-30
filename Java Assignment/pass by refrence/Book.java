class Book
{
 int Novel_book=10;
 public static void main (String[] args)
{
Book B1 = new Book();
 Amazon.seller(B1);
 Mesho.seller(B1);
 Flipkart.seller(B1);
  }
}
class Amazon
{
static void seller(Book B2)
{
System.out.println(B2.Novel_book);
}
}
class Mesho
{
static void seller(Book B3)
{
System.out.println(B3.Novel_book);
}
}
class Flipkart
{
static void seller(Book B4)
{
System.out.println(B4.Novel_book);
}
}