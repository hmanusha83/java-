class Facebook_V1
{
void post()
	{
	System.out.println("posting only photos");
	}
}
class Facebook_V2 extends Facebook_V1
{
	void post()
	{
	super.post();
	{
		System.out.println("posting photos with music");
}
}
}
class Facebook
{
public static void main (String[] args)
	{
	Facebook_V2 F1= new Facebook_V2();
	F1.post();
}
}
