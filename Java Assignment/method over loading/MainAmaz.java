class Amazon
{
static void order(String cloth)
{
System.out.println("ordering cloths");
}
static void order(int cash)
{
System.out.println("ordering amount");
}
}

class MainAmaz
{
public static void main(String[] args)
{
Amazon.order(1233);
Amazon.order("T-shirt");

}
}