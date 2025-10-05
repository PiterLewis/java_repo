package casoDeUsoPatronState;

public class Book {
    private String title;
    private String author;
    private BookState state;

    // constructores de los libros (sobrecarga)
    public Book(String title) {
        this(title, "Desconocido"); //asumimos que si solo ponemos titulo, aut es desconocido y llama al siguiente construct.
    }

    public Book(String title, String author) {
        this(title, author, BookState.NOESTAMAL); //por defecto, no esta mal, llama al siguiente construct.
    }

    public Book(String title, String author, BookState state) {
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

    public BookState getBookState() {
        return this.state;
    }

    public void setBookState(BookState bookState) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "Book [title=" + title + ", author=" + author + ", bookState=" + state + "]";
    }
    
}