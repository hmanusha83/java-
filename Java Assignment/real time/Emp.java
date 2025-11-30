class Emp
{
static char emp_grade='A';
 int emp_id;
 int emp_sal;
public static void main (String [] args)
{
System.out.println( emp_grade);
Emp E1 = new Emp();
E1.emp_id=2134;
System.out.println(E1.emp_id);
Emp E2 = new Emp();
E2.emp_sal=20000;
System.out.println(E2.emp_sal);
}
}