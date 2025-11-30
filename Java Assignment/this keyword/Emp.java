class Emp
{
char emp_grade;
int emp_id;
int emp_sal;
Emp(char emp_grade, int emp_id, int emp_sal)
{
this.emp_grade=emp_grade;
this.emp_id=emp_id;
this.emp_sal=emp_sal;
}
public static void main (String[] args)
{
Emp E1=new Emp('A', 2134, 20000);
System.out.println(E1.emp_grade);
System.out.println(E1.emp_id);
System.out.println(E1.emp_sal);
}
}