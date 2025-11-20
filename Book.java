package TASK1;

public class Book {
    String bookTitle;
    String author;
    String isbn;
    public void addBookDetails(String title, String author, String isbn)
    {
        this.bookTitle=title;
        this.author=author;
        this.isbn=isbn;
    }
    public String displayDetails()
    {
        return "Book Title:" + bookTitle + ", Author: " + author + ", ISBN: " + isbn;
    }


    public static void main(String args[])
    { 
        Book book=new Book();
        book.addBookDetails("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565");
        System.out.println(book.displayDetails());
    }

}
