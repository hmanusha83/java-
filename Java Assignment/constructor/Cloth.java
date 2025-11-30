class Cloth
{
int cloth_cost;
String cloth_color;
char cloth_size;
Cloth(int a, String b, char c)
{
cloth_cost=a;
cloth_color=b;
cloth_size=c;
}
public static void main (String[] args)
{
Cloth C1=new Cloth(5000, "beige", 'M');
System.out.println(C1.cloth_cost);
System.out.println(C1.cloth_color);
System.out.println(C1.cloth_size);
}
}