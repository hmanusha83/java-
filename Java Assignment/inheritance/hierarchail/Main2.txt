class Sample3
{ 
  int a=10;
}
class Demo3 extends Sample3
{
 
  void test()
  
  {
   System.out.println("hii ");
}
}
class Tester3 extends Sample3
{
  int x=90;
  void po()
  {
    System.out.println("it is po");
    }
    
}


class Main2
{
  public static void main(String[] args)
  {
   System.out.println("Demo ");
    Demo3 d1=new Demo3();
    System.out.println(d1.a);
    d1.test();
    System.out.println("Tester ");
    Tester3 t1=new Tester3();
    System.out.println(t1.a);
    t1.po();
     
  }
}