package casoDeUsoPatronObserver;

public class Book {
    private String title;
    private String author;
    private ESTADO state;

    // constructor de los libros
    public Book(String title, String author, ESTADO state) {
        this.title = title;
        this.author = author;
        this.state = state;
    }

    // getters y settrs.
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public ESTADO getState() {
        return this.state;
    }

    public void setState(ESTADO bookState) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "Book [titulo=" + title + ", autor=" + author + ", ESTADO=" + state + "]";
    }
}