class Course
{
String Course_name;
 int exam_cost;
 String univ_name;
 Course(String Course_name, int exam_cost, String univ_name)
 {
this.Course_name=Course_name;
 this.exam_cost=exam_cost;
 this.univ_name=univ_name;
  }
  public static void main (String [] args)
{
Course M1 = new Course("BE", 5000, "VTU");
System.out.println(M1.Course_name);
System.out.println(M1.exam_cost);
System.out.println(M1.univ_name);

}
}