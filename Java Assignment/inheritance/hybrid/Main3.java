class Sample4
{ 
    int a = 10;
}

class Demo4 extends Sample4
{
    void test()
    {
        System.out.println("hii ");
    }
}

class Tester4 extends Sample4
{
    int x = 90;
    void po()
    {
        System.out.println("it is po...");
    }
}

class coolest extends Demo4
{
    void cool()
    {
        System.out.println("i am cool");
    }
}

class Main3
{
    public static void main(String[] args)
    {
        System.out.println("Demo4");
        Demo4 d1 = new Demo4();
        System.out.println(d1.a);
        d1.test();

        System.out.println("Tester4");
        Tester4 t1 = new Tester4();
        System.out.println(t1.a);
        t1.po();

        System.out.println("coolest");
        coolest c1 = new coolest();
        System.out.println(c1.a);  
        c1.test();                 
        c1.cool();                  
    }
}