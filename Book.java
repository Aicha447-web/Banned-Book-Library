public class Book {
    private String title;
    private String author;
    private String yearPublished;
    private String reasonBanned;

    public Book(String title, String author, String yearPublished, String reasonBanned) {
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
        this.reasonBanned = reasonBanned;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getYearPublished() {
        return yearPublished;
    }

    public String getReasonBanned() {
        return reasonBanned;
    }

    public void displayDetails() {
        System.out.println("-------------------------------");
        System.out.println("Title:         " + title);
        System.out.println("Author:        " + author);
        System.out.println("Year:          " + yearPublished);
        System.out.println("Reason Banned: " + reasonBanned);
        System.out.println("-------------------------------");
    }

    public String toString() {
        return title + " by " + author;
    }
}
