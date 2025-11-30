class BookmyShow
{
	private String MovieName="Kantara";
	public void setMovieName(String MovieName)
	{
		this.MovieName=MovieName;
	}
	public String getMovieName()
	{
		return MovieName;
	}
}
 
public class Movie
{
	public static void main (String[] args)
	{
		BookmyShow I = new  BookmyShow();
		System.out.println(I.getMovieName());
		I.setMovieName("KGF");
		System.out.println(I.getMovieName());
	}
}