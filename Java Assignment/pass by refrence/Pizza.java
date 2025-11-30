class Pizza
{
 int cheese_pizza=50;
 public static void main (String[] args)
{
Pizza P1 = new Pizza();
 Dominos.sell(P1);
 Pizzahut.sell(P1);

  }
}
class Dominos
{
static void sell(Pizza P2)
{
System.out.println(P2.cheese_pizza);
}
}
class Pizzahut
{
static void sell(Pizza P3)
{
System.out.println(P3.cheese_pizza);
}
}
