class Instagram_V1
{
void post()
	{
	System.out.println("posting only photos");
	}
class Instagram_V2 extends Instagram_V1
{
	void post()
	{
		System.out.println("posting photos with music");
}
}
class MainInsta
{
public static void main (String[] args)
	{
	Instagram_V2 I1= new Instagram_V2();
	I1.post();
}
}
}