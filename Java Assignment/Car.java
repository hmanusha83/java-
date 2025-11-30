class Car
{
String car_name ="i20";

static void add(Car C2)
	{
System.out.println(C2.car_name);
}
public static void main(String[] args)
{
Car C1=new Car();
System.out.println(C1.car_name);
add(C1);
}
}

