class Cloth
{
int cloth_cost;
String cloth_color;
char cloth_size;
Cloth(int cloth_cost, String cloth_color, char cloth_size)
{
this.cloth_cost=cloth_cost;
this.cloth_color=cloth_color;
this.cloth_size=cloth_size;
}
public static void main (String[] args)
{
Cloth C1=new Cloth(5000, "beige", 'M');
System.out.println(C1.cloth_cost);
System.out.println(C1.cloth_color);
System.out.println(C1.cloth_size);
}
}