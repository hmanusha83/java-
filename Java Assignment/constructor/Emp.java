class Emp
{
char emp_grade;
int emp_id;
int emp_sal;
Emp(char a, int b, int c)
{
emp_grade=a;
emp_id=b;
emp_sal=c;
}
public static void main (String[] args)
{
Emp E1=new Emp('A', 2134, 20000);
System.out.println(E1.emp_grade);
System.out.println(E1.emp_id);
System.out.println(E1.emp_sal);
}
}