class Computer_V1
{
void update()
	{
	System.out.println("windows 1");
	}
}
class Computer_V2 extends Computer_V1
{
	void update()
	{
	super.update();
	{
		System.out.println("Windows 24");
}
}
}
class Computer
{
public static void main(String[] args)
	{
	Computer_V2 C1= new Computer_V2();
	C1.update();
}
}
