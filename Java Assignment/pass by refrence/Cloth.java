class Cloth
{
 int crop_top=50;
 public static void main (String[] args)
{
Cloth C1 = new Cloth();
 Ajio.sell(C1);
 Myntra.sell(C1);

  }
}
class Ajio
{
static void sell(Cloth  C2)
{
System.out.println(C2.crop_top);
}
}
class Myntra
{
static void sell(Cloth C3)
{
System.out.println(C3.crop_top);
}
}
