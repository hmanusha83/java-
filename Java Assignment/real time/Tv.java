class Tv
{
static String tv_brand="LG";
static int tv_cost=100000;
 String tv_type;
public static void main (String [] args)
{
System.out.println(tv_brand);
Tv T1 = new Tv();
T1.tv_type="CURVED";
System.out.println(T1.tv_type);
System.out.println(tv_cost);
Tv T2 = new Tv();
T2.tv_type="LED";
System.out.println(T2.tv_type);
}
}