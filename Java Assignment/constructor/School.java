class School
{
String school_name ;
 char school_grade;
 int school_strength;
 School(String a, char b, int c)
 {
  school_name=a;
  school_grade=b;
  school_strength=c;
  }
  public static void main (String [] args)
{
School M1 = new School("PPS",'A', 500);
System.out.println(M1.school_name);
System.out.println(M1.school_grade);
System.out.println(M1.school_strength);

}
}