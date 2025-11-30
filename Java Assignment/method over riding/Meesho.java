class Meesho_V1
{
void add()
	{
	System.out.println("Searching items by typing");
	}
}
class Meesho_V2 extends Meesho_V1
{
	void add()
	{
		System.out.println("Searching items by adding photos");
}
}
class Meesho
{
public static void main(String[] args)
	{
	Meesho_V2 M1= new Meesho_V2();
	M1.add();
}
}
