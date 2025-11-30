class Course
{
String Course_name;
 int exam_cost;
 String univ_name;
 Course(String a, int b, String c)
 {
Course_name=a;
 exam_cost=b;
 univ_name=c;
  }
  public static void main (String [] args)
{
Course M1 = new Course("BE", 5000, "VTU");
System.out.println(M1.Course_name);
System.out.println(M1.exam_cost);
System.out.println(M1.univ_name);

}
}