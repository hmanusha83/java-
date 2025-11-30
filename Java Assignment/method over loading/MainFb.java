class Facebook
{
static void scroll(String msg)
{
System.out.println("Scrolling message");
}
static void scroll(int numb)
{
System.out.println("Scrolling numbers");
}
}

class MainFb
{
public static void main(String[] args)
{
Facebook.scroll(123);
Facebook.scroll("HI");

}
}