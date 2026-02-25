public class Book {
    private static String title;
    private String author;
    public Book(String title, String author){
        this.title=title;
        this.author=author;

    }
    public static String getTitle() {
        return title;


    }
}
