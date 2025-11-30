class School
{
static String school_name="pps";
static char school_grade='A';
 int school_strength;
public static void main (String [] args)
{
System.out.println(school_name);
School S1 = new School();
S1.school_strength=500;
System.out.println(S1.school_strength);
System.out.println(school_grade);
School S2 = new School();
S2.school_strength=700;
System.out.println(S2.school_strength);
}
}