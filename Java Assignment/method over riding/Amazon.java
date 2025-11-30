class Amazon_V1
{
void add()
	{
	System.out.println("Searching items by typing");
	}
}
class Amazon_V2 extends Amazon_V1
{
	void add()
	{
	super.add();
	{
		System.out.println("Searching items by adding photos");
}
}
}
class Amazon
{
public static void main(String[] args)
	{
	Amazon_V2 M1= new Amazon_V2();
	M1.add();
}
}
