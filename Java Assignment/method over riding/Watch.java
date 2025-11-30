class Watch_V1
{
void update()
	{
	System.out.println("Searching items by typing");
	}
}
class Watch_V2 extends Watch_V1
{
	void update()
	{
		System.out.println("Searching items by adding photos");
}
}
class Watch
{
public static void main(String[] args)
	{
	Watch_V2 W1= new Watch_V2();
	W1.update();
}
}
