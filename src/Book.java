
public class Book
	{
		private String title;
		private String author;

		public Book(String title)
			{
				this.title = title;
				author = "Anonymous";
			}

		public Book(String title, String author)
			{
				this.title = title;
				this.author = author;
			}

		public String giveInfo()
			{
				return "Book: " + title + " | Author: " + author;

			}

		public static void runProblem1()
			{
				Book myBook = new Book("Harry Potter", "JK Rowling");
				System.out.println(myBook.giveInfo());
			}
	}
