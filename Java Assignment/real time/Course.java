class Course
{
static String course_name="B E";
static String univ_name="vtu";
 int exam_cost;
public static void main (String [] args)
{
System.out.println(course_name);
Course C1 = new Course();
C1.exam_cost=500;
System.out.println(C1.exam_cost);
System.out.println(univ_name);
Course C2 = new Course();
C2.exam_cost=1000;
System.out.println(C2.exam_cost);
}
}